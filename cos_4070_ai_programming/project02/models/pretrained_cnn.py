import cv2
import numpy as np
import torch
from torch.nn import functional as F
import torchvision

from functions.images import to_cnn_input
from models import get_device
from models.model_abc import ModelABC


class PretrainedCNN(ModelABC):
    threshold = 0.95

    def __init__(self):
        self.device = get_device()
        model = torchvision.models.resnet18(weights=torchvision.models.ResNet18_Weights.IMAGENET1K_V1)
        model.fc = torch.nn.Identity()  # remove the classification layer - since there's no need for it
        self.model = model.eval().to(self.device)

    def embed(self, images: list[cv2.Mat]) -> list[np.ndarray]:
        batch = torch.from_numpy(np.stack([to_cnn_input(img, 224) for img in images]))
        with torch.no_grad():
            embeddings = self.model(batch.to(self.device))
        return F.normalize(embeddings, dim=1).cpu().numpy()  # length 1
