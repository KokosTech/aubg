from pathlib import Path

import cv2
import numpy as np
import torch

from custom_cnn.custom_cnn import CustomCNNModel, SIZE
from functions.images import to_cnn_input
from models import get_device
from models.model_abc import ModelABC


class CustomCNN(ModelABC):
    threshold = 0.90

    def __init__(self, model_file):
        if not Path(model_file).exists():
            print("problem opening model file", model_file)
            exit(-1)

        self.device = get_device()
        self.model = CustomCNNModel()
        self.model.load_state_dict(torch.load(model_file, map_location=self.device))
        self.model.eval().to(self.device)

    def embed(self, images):
        batch = torch.from_numpy(np.stack([to_cnn_input(img, SIZE) for img in images]))
        with torch.no_grad():
            return self.model(batch.to(self.device)).cpu().numpy()
