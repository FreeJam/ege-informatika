"""Готовит скриншоты приложения для магазинов.

Из снимков экрана телефона (1080x2400) вырезает статус-бар и системную полосу снизу,
приводит к 16:9 (1080x1920), как рекомендуют магазины, и раскладывает в fastlane и docs.
"""
import os
from PIL import Image

APP = "C:/artik/projects/ege-app"
SRC = os.path.join(APP, "design")
STORES = [os.path.join(APP, "fastlane/metadata/android/ru-RU/images"),
          os.path.join(APP, "fastlane/metadata/android/en-US/images")]
DOCS = os.path.join(APP, "docs/assets/screenshots")

# (исходный файл, имя в магазине)
SHOTS = [
    ("all-sheets.png", "01-cheatsheets.png"),
    ("all-t1.png", "02-task-1.png"),
    ("fin-t3.png", "03-task-3.png"),
    ("fin-t18.png", "04-task-18.png"),
    ("fin-t26.png", "05-task-26.png"),
    ("fin-t4.png", "06-task-4.png"),
]

TOP = 96          # статус-бар
W, H = 1080, 1920  # 16:9


def main():
    for d in STORES + [DOCS]:
        os.makedirs(d, exist_ok=True)
    icon_src = os.path.join(APP, "docs/assets/icon-512.png")

    for src_name, out_name in SHOTS:
        src = os.path.join(SRC, src_name)
        if not os.path.exists(src):
            print("нет файла:", src)
            continue
        im = Image.open(src).convert("RGB")
        if im.width != 1080:
            im = im.resize((1080, int(im.height * 1080 / im.width)), Image.LANCZOS)
        box = (0, TOP, W, min(TOP + H, im.height))
        crop = im.crop(box)
        if crop.height < H:  # добить снизу фоном, если не хватило
            canvas = Image.new("RGB", (W, H), (15, 17, 21))
            canvas.paste(crop, (0, 0))
            crop = canvas
        for d in STORES:
            out_dir = os.path.join(d, "phoneScreenshots")
            os.makedirs(out_dir, exist_ok=True)
            crop.save(os.path.join(out_dir, out_name))
        crop.save(os.path.join(DOCS, out_name))
        print("готово:", out_name, crop.size)

    for d in STORES:
        im = Image.open(icon_src).convert("RGB")
        im.save(os.path.join(d, "icon.png"))
    print("иконка разложена в fastlane")


if __name__ == "__main__":
    main()
