import csv
import os
import shutil
from pathlib import Path

import cv2
import numpy as np

from functions.images import load_image
from models.model_abc import ModelABC


class ImageSimilarity:
    def __init__(self, model_name: str, threshold: float, image_paths: list[str]):
        self.model: ModelABC = ModelABC.load_model(model_name)
        self.threshold: float = threshold if threshold is not None else self.model.threshold
        self.image_paths: list[str] = image_paths

        # used later in the program
        self.batch_size: int = 32
        self.images: list[cv2.Mat] = []
        self.proven_paths: list[str] = []
        self.embeddings = []
        self.groups = {}

    def __load_batch(self, start: int) -> None:
        self.images = []
        for path in self.image_paths[start:start + self.batch_size]:
            img = load_image(path)

            if img is None:
                print(f"error reading {path}, skipping...")
                continue

            self.images.append(img)
            self.proven_paths.append(path)

    # union-find helper function to find the root of a group
    def __root(self, parent: list[int], i: int) -> int:
        if parent[i] != i:
            parent[i] = self.__root(parent, parent[i])
        return parent[i]

    def _compute(self):
        for start in range(0, len(self.image_paths), self.batch_size):
            self.__load_batch(start)
            if self.images:
                self.embeddings.append(self.model.embed(self.images))
            print(f"loaded {min(start + self.batch_size, len(self.image_paths))}/{len(self.image_paths)} photos",
                  end="\r", flush=True)
        print()

        self.embeddings = np.concatenate(self.embeddings)

    def _group(self):
        n = len(self.embeddings)
        parent = list(range(n))  # union-find: each photo starts in its own group
        best = np.zeros(n)

        sims = self.embeddings @ self.embeddings.T
        for row, col in zip(*np.nonzero(sims >= self.threshold)):
            if row < col:
                best[row] = max(best[row], sims[row, col])
                best[col] = max(best[col], sims[row, col])
                parent[self.__root(parent, col)] = self.__root(parent, row)  # join the two groups

        for i in range(n):
            root = self.__root(parent, i)
            self.groups.setdefault(root, []).append((i, float(best[i])))

        self.groups = sorted((g for g in self.groups.values() if len(g) > 1), key=len, reverse=True)

    def run(self):
        self._compute()
        self._group()

    def export_report(self, output_csv: str):
        with open(output_csv, "w", newline="") as csvfile:
            writer = csv.writer(csvfile)
            writer.writerow(["group", "path", "similarity"])

            for num, group in enumerate(self.groups):
                for i, score in group:
                    writer.writerow([num + 1, self.proven_paths[i], score])

            print(f"reported {len(self.groups)} groups to {Path(output_csv).resolve()}")

    def export_grouped_folder(self, output_folder: str):
        shutil.rmtree(output_folder, ignore_errors=True)

        for num, group in enumerate(self.groups):
            group_folder = f"{output_folder}/group_{num + 1}"
            os.makedirs(group_folder, exist_ok=True)

            print(f"exporting {num + 1}/{len(self.groups)} groups", end="\r", flush=True)

            for i, score in group:
                file_name = f"{score:.3f}_{os.path.basename(self.proven_paths[i])}"
                shutil.copy2(self.proven_paths[i], f"{group_folder}/{file_name}")

        print(f"exported {len(self.groups)} groups to {Path(output_folder).resolve()}")
