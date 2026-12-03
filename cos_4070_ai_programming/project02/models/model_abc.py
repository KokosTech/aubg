from abc import ABC, abstractmethod


class ModelABC(ABC):
    threshold = 0.90

    @abstractmethod
    def embed(self, images):
        raise NotImplementedError()
