"""Генерация иконки приложения «ЕГЭ Информатика» в бренде FreeJam.

Тёмно-синий фон #14154D, неоновый градиент синий→фиолетовый→розовый, надпись «ЕГЭ»,
под ней «{ }». Делает: adaptive icon (foreground/monochrome + background color),
legacy mipmap-иконки всех плотностей и иконку 512x512 для магазинов.
"""
import os
from PIL import Image, ImageDraw, ImageFont

APP = "C:/artik/projects/ege-app"
RES = os.path.join(APP, "app/src/main/res")
DOCS = os.path.join(APP, "docs/assets")
BG = (20, 21, 77)          # #14154D — фон адаптивной иконки
NBA = (59, 130, 246)       # #3B82F6
NPU = (139, 92, 246)       # #8B5CF6
NPK = (244, 114, 182)      # #F472B6
WHITE = (255, 255, 255)
FONT_BOLD = "C:/Windows/Fonts/arialbd.ttf"
FONT_REG = "C:/Windows/Fonts/arial.ttf"


def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(3))


def grad(t):
    """Неоновый градиент по кругу: синий → фиолетовый → розовый."""
    t = t % 1.0
    if t < 0.5:
        return lerp(NBA, NPU, t * 2)
    return lerp(NPU, NPK, (t - 0.5) * 2)


def gradient_square(size, radius_ratio=0.22, angle=1.0):
    img = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    g = Image.new("RGB", (size, size))
    px = g.load()
    for y in range(size):
        for x in range(size):
            px[x, y] = grad(((x / size) * angle + (y / size) * (2 - angle)) / 2)
    mask = Image.new("L", (size, size), 0)
    ImageDraw.Draw(mask).rounded_rectangle(
        [0, 0, size - 1, size - 1], radius=int(size * radius_ratio), fill=255)
    img.paste(g, (0, 0), mask)
    return img


def gradient_ring(size, stroke_ratio=0.075):
    """Кольцо неонового градиента на прозрачном фоне."""
    ss = size * 3
    img = Image.new("RGBA", (ss, ss), (0, 0, 0, 0))
    g = Image.new("RGB", (ss, ss))
    px = g.load()
    for y in range(ss):
        for x in range(ss):
            px[x, y] = grad((x / ss + y / ss) / 2)
    mask = Image.new("L", (ss, ss), 0)
    d = ImageDraw.Draw(mask)
    w = int(ss * stroke_ratio)
    d.ellipse([w // 2, w // 2, ss - w // 2, ss - w // 2], outline=255, width=w)
    img.paste(g, (0, 0), mask)
    return img.resize((size, size), Image.LANCZOS)


def fit_text(draw, text, font_path, max_w, start=400):
    size = start
    while size > 8:
        f = ImageFont.truetype(font_path, size)
        box = draw.textbbox((0, 0), text, font=f)
        if box[2] - box[0] <= max_w:
            return f, box
        size -= 4
    return ImageFont.truetype(font_path, size), draw.textbbox((0, 0), text, font=f)


def centered(draw, text, font, cx, cy, fill):
    box = draw.textbbox((0, 0), text, font=font)
    draw.text((cx - (box[2] - box[0]) / 2 - box[0], cy - (box[3] - box[1]) / 2 - box[1]),
              text, font=font, fill=fill)


def legacy_icon(size):
    """Полная иконка: тёмный фон, неоновое кольцо, «ЕГЭ» и «{ }»."""
    ss = size * 4
    img = Image.new("RGBA", (ss, ss), BG + (255,))
    d = ImageDraw.Draw(img)
    ring = gradient_ring(int(ss * 0.86))
    img.paste(ring, ((ss - ring.width) // 2, (ss - ring.height) // 2), ring)

    f_big, _ = fit_text(d, "ЕГЭ", FONT_BOLD, int(ss * 0.52), start=int(ss * 0.3))
    centered(d, "ЕГЭ", f_big, ss / 2, ss * 0.46, WHITE)

    f_small = ImageFont.truetype(FONT_BOLD, int(ss * 0.085))
    centered(d, "{  }", f_small, ss / 2, ss * 0.665, NPK)

    return img.resize((size, size), Image.LANCZOS)


def adaptive_foreground(size):
    """Foreground адаптивной иконки: безопасная зона ~66 % от canvas."""
    ss = size * 4
    img = Image.new("RGBA", (ss, ss), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    inner = int(ss * 0.56)
    ring = gradient_ring(inner, stroke_ratio=0.09)
    img.paste(ring, ((ss - inner) // 2, (ss - inner) // 2 - int(ss * 0.02)), ring)

    f_big, _ = fit_text(d, "ЕГЭ", FONT_BOLD, int(ss * 0.40), start=int(ss * 0.20))
    centered(d, "ЕГЭ", f_big, ss / 2, ss * 0.455, WHITE)
    f_small = ImageFont.truetype(FONT_BOLD, int(ss * 0.062))
    centered(d, "{  }", f_small, ss / 2, ss * 0.585, NPK)
    return img.resize((size, size), Image.LANCZOS)


def monochrome(size):
    ss = size * 4
    img = Image.new("RGBA", (ss, ss), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    inner = int(ss * 0.56)
    w = int(inner * 0.09)
    d.ellipse([(ss - inner) // 2, (ss - inner) // 2 - int(ss * 0.02),
               (ss + inner) // 2, (ss + inner) // 2 - int(ss * 0.02)],
              outline=WHITE + (255,), width=w)
    f_big, _ = fit_text(d, "ЕГЭ", FONT_BOLD, int(ss * 0.40), start=int(ss * 0.20))
    centered(d, "ЕГЭ", f_big, ss / 2, ss * 0.455, WHITE + (255,))
    f_small = ImageFont.truetype(FONT_BOLD, int(ss * 0.062))
    centered(d, "{  }", f_small, ss / 2, ss * 0.585, WHITE + (255,))
    return img.resize((size, size), Image.LANCZOS)


def store_icon(size=512):
    """Иконка для магазинов: тот же вид, но без прозрачности."""
    ss = size * 4
    img = Image.new("RGBA", (ss, ss), BG + (255,))
    d = ImageDraw.Draw(img)
    ring = gradient_ring(int(ss * 0.86))
    img.paste(ring, ((ss - ring.width) // 2, (ss - ring.height) // 2), ring)
    f_big, _ = fit_text(d, "ЕГЭ", FONT_BOLD, int(ss * 0.52), start=int(ss * 0.3))
    centered(d, "ЕГЭ", f_big, ss / 2, ss * 0.46, WHITE)
    f_small = ImageFont.truetype(FONT_BOLD, int(ss * 0.085))
    centered(d, "{  }", f_small, ss / 2, ss * 0.665, NPK)
    return img.resize((size, size), Image.LANCZOS)


def main():
    densities = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
    for name, px in densities.items():
        d = os.path.join(RES, "mipmap-" + name)
        os.makedirs(d, exist_ok=True)
        ic = legacy_icon(px)
        ic.save(os.path.join(d, "ic_launcher.png"))
        # круглая версия: тот же рисунок, маску даёт система
        ic.save(os.path.join(d, "ic_launcher_round.png"))
        # foreground для адаптивной иконки — 108dp при данной плотности
        fg_px = int(px * 2.25)
        adaptive_foreground(fg_px).save(os.path.join(d, "ic_launcher_foreground.png"))
        monochrome(fg_px).save(os.path.join(d, "ic_launcher_monochrome.png"))
        print("mipmap-%s: %dpx icon + %dpx foreground" % (name, px, fg_px))

    os.makedirs(DOCS, exist_ok=True)
    store_icon(512).convert("RGB").save(os.path.join(DOCS, "icon-512.png"))
    print("store icon:", os.path.join(DOCS, "icon-512.png"))


if __name__ == "__main__":
    main()
