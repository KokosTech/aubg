import torch
from torch import nn, T
from torch.nn import functional as F
from torch.utils.data import Dataset

from models import get_device
from owncnn import MEAN, STD
from scan import find_images, load_image


# helpers

def convert_block(c_in, c_out, stride=1):
    return nn.Sequential(nn.Conv2d(c_in, c_out, 3, stride, padding=1, bias=False),
                         nn.BatchNorm2d(c_out), nn.ReLU(inplace=True))


class CustomCNNModel(nn.Module):
    def __init__(self):
        super().__init__()

        self.features = nn.Sequential(
            *[convert_block(c_in, c_out, stride) for c_in, c_out, stride in [(3, 32, 2), (32, 64, 2), (64, 128, 2)]])
        self.head = nn.Linear(128, 128)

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
    def __init__(self, folder):
        self.device = get_device()
        self.data = TrainImages(folder)

