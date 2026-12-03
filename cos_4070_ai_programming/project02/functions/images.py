import cv2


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
