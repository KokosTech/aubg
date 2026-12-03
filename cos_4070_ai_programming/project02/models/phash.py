# not ai implementation - kinda "benchmark" for the other models

import cv2
import numpy as np

from models.model_abc import ModelABC


class PHash(ModelABC):
    threshold: float = 0.70
    hash_size: int = 8
    dct_size: int = 32

    def embed(self, images: list[np.ndarray]) -> list[np.ndarray]:
        hashes = []

        for img in images:
            gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
            small = cv2.resize(gray, (self.dct_size, self.dct_size), interpolation=cv2.INTER_AREA).astype(np.float32)
            low = cv2.dct(small)[:self.hash_size, :self.hash_size].flatten()
            bits = low > np.median(low[1:])

            # standardize to length 1 - like the rest of the models
            hashes.append(np.where(bits, 1.0, -1.0) / self.hash_size)

        return hashes
