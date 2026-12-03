import numpy as np

from models.model_abc import ModelABC


class ImageSimilarity:
    def __init__(self, model_name: str, threshold: float, image_paths: list[str]):
        self.model: ModelABC = ModelABC.load_model(model_name)
        self.threshold: float = threshold
        self.images: list[np.ndarray] = None # todo

    def compute(self):
        ...
        # todo -> use model to compute photo embeddings
        # todo -> group similar photos based on results and their matix

    def export_report(self, output_csv: str):
        ...
        # todo -> export report to CSV file

    def export_grouped_folder(self, output_folder: str):
        ...
        # todo -> export grouped photos to folder