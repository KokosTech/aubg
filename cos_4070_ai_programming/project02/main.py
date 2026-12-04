"""

# Project: COS 4070 AI Programming Project 2
    - Kaloyan Doychinov
    - 200 275 606

"""

import argparse

from functions.scan_folder import find_images
from image_similarity import ImageSimilarity
from models import MODELS


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)

    parser.add_argument("folder")
    parser.add_argument("--model", choices=MODELS, default="pretrained_cnn", required=False)
    parser.add_argument("--threshold", type=float, help="similarity needed to count as a match", required=False)
    parser.add_argument("--train", action="store_true",
                        help="train the custom CNN model (requires a train_data folder)", required=False)
    parser.add_argument("--output_csv", type=str, help="output CSV file name", required=False, default="results.csv")
    parser.add_argument("--output_folder", type=str, help="grouped folder name", required=False, default="results")

    args = parser.parse_args()

    image_paths = find_images(args.folder)

    if not image_paths:
        print(f"No images found in {args.folder}")
        exit(-1)

    if args.train:
        from custom_cnn.custom_cnn import TrainCustomModel
        print("Training custom CNN model...")
        t = TrainCustomModel(args.folder, "custom_cnn.pt")
        t.train()
        exit(0)

    image_similarity = ImageSimilarity(
        model_name=args.model,
        threshold=args.threshold,
        image_paths=image_paths,
    )

    image_similarity.run()
    image_similarity.export_report(args.output_csv)
    image_similarity.export_grouped_folder(args.output_folder)

if __name__ == "__main__":
    main()
