import torch


# mps is for Apple Silicon (my laptop, and the only reason why I can run this)

def get_device() -> str:
    if torch.backends.mps.is_available():
        return "mps"
    if torch.cuda.is_available():
        return "cuda"
    return "cpu"


MODELS = ["pretrained_cnn", "custom_cnn", "phash", "openai_clip"]
