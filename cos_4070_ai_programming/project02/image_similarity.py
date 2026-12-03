import cv2
import numpy as np

from functions.images import load_image
from models.model_abc import ModelABC


class ImageSimilarity:
    def __init__(self, model_name: str, threshold: float, image_paths: list[str]):
        self.model: ModelABC = ModelABC.load_model(model_name)
        self.threshold: float = threshold
        self.image_paths: list[str] = image_paths

        # used later in the program
        self.batch_size: int = 32
        self.images: list[cv2.Mat] = []
        self.proven_paths: list[str] = []
        self.embeddings: list[np.ndarray] = []

    def __load_batch(self, start: int) -> None:
        for path in self.image_paths[start:start + self.batch_size]:
            img = load_image(path)

            if img is None:
                print(f"error reading {path}, skipping...")
                continue

            self.images.append(img)
            self.proven_paths.append(path)

    def _compute(self):
        for start in range(0, len(self.image_paths), self.batch_size):
            self.__load_batch(start)
            if self.images:
                self.embeddings.append(self.model.embed(self.images))
            print(f"loaded {min(start + self.batch_size, len(self.image_paths))}/{len(self.image_paths)} photos",
                  end="\r", flush=True)
        print()

        self.image_paths = self.proven_paths
        self.proven_paths = []

    def _group(self):
        ...
        # todo -> group similar photos based on results and their matix

    def run(self):
        self._compute()

    def export_report(self, output_csv: str):
        ...
        # todo -> export report to CSV file

    def export_grouped_folder(self, output_folder: str):
        ...
        # todo -> export grouped photos to folder
