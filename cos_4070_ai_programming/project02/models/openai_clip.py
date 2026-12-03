import cv2
import numpy as np
import torch
from torch.nn import functional as F
from transformers import CLIPImageProcessor, CLIPVisionModelWithProjection

from models import get_device
from models.model_abc import ModelABC

OPENAI_CLIP_MODEL_NAME = "openai/clip-vit-base-patch32"


class OpenAIClip(ModelABC):
    threshold = 0.97  # this is genuinely surprisingly good at .97, i think it may be the best model

    def __init__(self):
        self.device = get_device()
        self.processor = CLIPImageProcessor.from_pretrained(OPENAI_CLIP_MODEL_NAME)
        self.model = CLIPVisionModelWithProjection.from_pretrained(OPENAI_CLIP_MODEL_NAME).to(self.device)

    def embed(self, images: list[cv2.Mat]) -> list[np.ndarray]:
        rgb = [cv2.cvtColor(img, cv2.COLOR_BGR2RGB) for img in images]
        inputs = self.processor(images=rgb, return_tensors="pt").to(self.device)
        with torch.no_grad():
            embeddings = self.model(**inputs).image_embeds
        return F.normalize(embeddings, dim=1).cpu().numpy()  # length 1
