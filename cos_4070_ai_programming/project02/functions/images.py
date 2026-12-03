import cv2
import numpy as np

# https://stackoverflow.com/questions/58151507/why-pytorch-officially-use-mean-0-485-0-456-0-406-and-std-0-229-0-224-0-2
MEAN = np.array([0.485, 0.456, 0.406], dtype=np.float32)
STD = np.array([0.229, 0.224, 0.225], dtype=np.float32)


def load_image(path: str, short_side=256) -> cv2.Mat | None:
    img = cv2.imread(str(path), cv2.IMREAD_REDUCED_COLOR_4)

    # small image handle
    if img is None or min(img.shape[:2]) < short_side:
        img = cv2.imread(str(path))

    # not loaded even if small
    if img is None:
        return None

    # resize to short side if needed
    scale = short_side / min(img.shape[:2])
    if scale < 1:
        img = cv2.resize(img, None, fx=scale, fy=scale, interpolation=cv2.INTER_AREA)

    return img


def to_cnn_input(img: cv2.Mat, size: int):
    rgb = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
    h, w = rgb.shape[:2]

    scale = size / min(h, w)
    rgb = cv2.resize(rgb, (max(size, round(w * scale)), max(size, round(h * scale))),
                     interpolation=cv2.INTER_AREA)

    h, w = rgb.shape[:2]
    top, left = (h - size) // 2, (w - size) // 2

    rgb = rgb[top:top + size, left:left + size]
    x = rgb.astype(np.float32) / 255.0

    return ((x - MEAN) / STD).transpose(2, 0, 1)
