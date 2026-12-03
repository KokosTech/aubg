import cv2

from models.model_abc import ModelABC


class PretrainedCNN(ModelABC):
    def embed(self, images: list[cv2.Mat]) -> list[np.ndarray]:
        pass