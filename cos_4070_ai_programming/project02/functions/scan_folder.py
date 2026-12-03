import os

IMG_EXTENSIONS = [".jpg", ".jpeg", ".png"]


def find_images(folder_path: str) -> list[str]:
    images: list[str] = []

    for f in os.listdir(folder_path):
        if f.lower().endswith(tuple(IMG_EXTENSIONS)) and os.path.isfile(os.path.join(folder_path, f)):
            images.append(os.path.join(folder_path, f))

    return sorted(images)
