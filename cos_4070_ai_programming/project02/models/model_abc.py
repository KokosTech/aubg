from abc import ABC, abstractmethod

import cv2
import numpy as np


class ModelABC(ABC):
    threshold: float = 0.90

    @staticmethod
    def load_model(name: str):
        match name:
            case "phash":
                from models.phash import PHash
                return PHash()
            case "openai_clip":
                from models.openai_clip import OpenAIClip
                return OpenAIClip()
            case "custom_cnn":
                from models.custom_cnn import CustomCNN
                return CustomCNN("custom_cnn.pt")
            case _:
                from models.pretrained_cnn import PretrainedCNN
                return PretrainedCNN()

    @abstractmethod
    def embed(self, images: list[cv2.Mat]) -> list[np.ndarray]:
        raise NotImplementedError()
