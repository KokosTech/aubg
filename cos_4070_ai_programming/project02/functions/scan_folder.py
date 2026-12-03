import os

IMG_EXTENSIONS = [".jpg", ".jpeg", ".png"]


def find_images(folder_path):
    return sorted([os.path.join(folder_path, f) for f in os.listdir(folder_path) if f.lower().endswith(tuple(IMG_EXTENSIONS))])
