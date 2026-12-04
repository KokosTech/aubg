import torch
import torchvision.transforms.v2 as T

from torch import nn
from torch.nn import functional as F
from torch.utils.data import Dataset

from models import get_device
from functions.images import load_image, MEAN, STD
from functions.scan_folder import find_images

SIZE = 160
EPOCHS = 30
BATCH = 64
LEARNING_RATE = 1e-3
MARGIN = 0.3


# helpers

def convert_block(c_in, c_out, stride=1):
    return nn.Sequential(nn.Conv2d(c_in, c_out, 3, stride, padding=1, bias=False),
                         nn.BatchNorm2d(c_out), nn.ReLU(inplace=True))


class CustomCNNModel(nn.Module):
    def __init__(self):
        super().__init__()

        layers, channels = [convert_block(3, 32, stride=2)], 32
        for width in (32, 64, 128, 256):
            layers += [convert_block(channels, width), convert_block(width, width), nn.MaxPool2d(2)]
            channels = width

        self.features = nn.Sequential(*layers)
        self.head = nn.Sequential(nn.Linear(channels, 128), nn.BatchNorm1d(128))

    def forward(self, x):
        x = self.features(x).mean(dim=(2, 3))
        return F.normalize(self.head(x), dim=1)


class TrainImages(Dataset):
    def __init__(self, folder):
        self.paths = find_images(folder)
        self.edit = T.Compose([
            T.ToImage(),
            T.RandomResizedCrop(SIZE, scale=(0.35, 1.0)),
            T.RandomApply([T.RandomRotation(10)], p=0.3),
            T.RandomApply([T.ColorJitter(0.4, 0.4, 0.3, 0.05)], p=0.8),
            T.RandomGrayscale(p=0.1),
            T.RandomApply([T.GaussianBlur(9, sigma=(0.1, 2.5))], p=0.3),
            T.ToDtype(torch.float32, scale=True),
            T.Normalize(MEAN.tolist(), STD.tolist()),
        ])

    def __len__(self):
        return len(self.paths)

    def __getitem__(self, idx):
        img = load_image(self.paths[idx], 256)[:, :, ::-1].copy()  # BGR -> RGB
        return self.edit(img), self.edit(img)  # two random edits of the same photo


class TrainCustomModel():
    def __init__(self, folder, model_file):
        self.device = get_device()
        self.data = TrainImages(folder)
        self.model_file = model_file

    def _triplet_loss(self, anchors, positives):
        dist = (2 - 2 * anchors @ positives.T).clamp(min=1e-8).sqrt()
        same_photo = dist.diagonal()
        others = dist + 10 * torch.eye(len(dist), device=dist.device)  # hide the diagonal
        hardest_positive = same_photo
        hardest_negative = others.min(dim=1).values
        return F.relu(hardest_positive - hardest_negative + MARGIN).mean()

    def train(self):
        model = CustomCNNModel().to(self.device)
        optimizer = torch.optim.Adam(model.parameters(), lr=LEARNING_RATE)
        loader = torch.utils.data.DataLoader(self.data, batch_size=BATCH, shuffle=True, num_workers=4)

        for epoch in range(EPOCHS):
            model.train()
            total_loss = 0
            for anchors, positives in loader:
                anchors, positives = anchors.to(self.device), positives.to(self.device)
                optimizer.zero_grad()
                anchor_embeddings = model(anchors)
                positive_embeddings = model(positives)
                loss = self._triplet_loss(anchor_embeddings, positive_embeddings)
                loss.backward()
                optimizer.step()
                total_loss += loss.item() * anchors.size(0)

            avg_loss = total_loss / len(loader.dataset)
            print(f"Epoch {epoch + 1}/{EPOCHS}, Loss: {avg_loss:.4f}")

        torch.save(model.state_dict(), self.model_file)
