"""

# Project: COS 4070 AI Programming Project 2
    - Kaloyan Doychinov
    - 200 275 606

"""

import argparse

from functions.scan_folder import find_images
from models import MODELS


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)

    parser.add_argument("folder")
    parser.add_argument("--model", choices=MODELS, default="pretrained_cnn", required=False)
    parser.add_argument("--threshold", type=float, help="similarity needed to count as a match", required=False)
    parser.add_argument("--train", action="store_true",
                        help="train the custom CNN model (requires a train_data folder)", required=False)
    parser.add_argument("--output_csv", type=str, help="output CSV file name", required=False, default="results.csv")
    parser.add_argument("--output_folder", type=str, help="grouped folder name", required=False, default="grouped")

    args = parser.parse_args()

    image_paths = find_images(args.folder)

    if not image_paths:
        print(f"No images found in {args.folder}")
        exit(-1)

    if args.train:
        # todo -> train custom CNN
        pass

    # todo -> model selection
    threshold = args.threshold if args.threshold is not None else 0.5
    # todo -> use model to compute photo embeddings
    # todo -> group similar photos based on results and their matix
    # todo -> create CSV report
    # todo -> make a grouped folder (optional)

    pass


if __name__ == "__main__":
    main()
