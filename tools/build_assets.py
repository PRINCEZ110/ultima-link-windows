from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter, ImageOps

ROOT = Path(__file__).resolve().parents[1]
DESIGN = ROOT / "assets" / "design"
OUT = ROOT / "assets"


def trim_alpha(image, pad=3):
    bbox = image.getchannel("A").getbbox()
    if not bbox:
        return image
    left, top, right, bottom = bbox
    return image.crop((max(0, left - pad), max(0, top - pad), min(image.width, right + pad), min(image.height, bottom + pad)))


def extract_light_logo(source, box, low=105, high=220, pad=4):
    crop = source.crop(box).convert("RGB")
    luminance = ImageOps.grayscale(crop)
    mask = luminance.point(lambda value: max(0, min(255, int((value - low) * 255 / (high - low)))))
    alpha = mask.filter(ImageFilter.GaussianBlur(0.35))
    image = Image.new("RGBA", crop.size, (255, 255, 255, 0))
    image.putalpha(alpha)
    return trim_alpha(image, pad)


def extract_dark_logo(source, box, pad=4):
    crop = source.crop(box).convert("RGB")
    luminance = ImageOps.grayscale(crop)
    mask = luminance.point(lambda value: max(0, min(255, int((238 - value) * 255 / (238 - 70)))))
    alpha = mask.filter(ImageFilter.GaussianBlur(0.3))
    image = Image.new("RGBA", crop.size, (18, 18, 20, 0))
    image.putalpha(alpha)
    return trim_alpha(image, pad)


def feather_rectangle(image, feather=34):
    mask = Image.new("L", image.size, 0)
    draw = ImageDraw.Draw(mask)
    draw.rectangle((feather, feather, image.width - feather, image.height - feather), fill=255)
    mask = mask.filter(ImageFilter.GaussianBlur(feather * 0.55))
    result = image.convert("RGBA")
    result.putalpha(mask)
    return result


def make_splash_background(width=1200, height=720):
    image = Image.new("RGB", (width, height), (11, 11, 13))
    pixels = image.load()
    cx, cy = width / 2, height * 0.43
    max_distance = (width * width + height * height) ** 0.5 * 0.68
    for y in range(height):
        for x in range(width):
            distance = ((x - cx) ** 2 + (y - cy) ** 2) ** 0.5
            t = min(1.0, distance / max_distance)
            base = int(27 - 17 * t)
            rings = 0.0
            for radius, strength in ((190, 3.0), (310, 2.2), (450, 1.6), (610, 1.0)):
                rings += strength * (1.0 / (1.0 + ((distance - radius) / 22.0) ** 2))
            value = max(6, base + int(rings))
            pixels[x, y] = (value, value, value + 1)
    image = image.filter(ImageFilter.GaussianBlur(0.6))
    return image


def make_chevron_icon(size=24, color=(107, 114, 128, 255)):
    scale = 8
    canvas = Image.new("RGBA", (size * scale, size * scale), (0, 0, 0, 0))
    draw = ImageDraw.Draw(canvas)
    points = [(5.5 * scale, 9.0 * scale), (12.0 * scale, 15.5 * scale), (18.5 * scale, 9.0 * scale)]
    width = int(2.3 * scale)
    draw.line(points, fill=color, width=width, joint="curve")
    radius = width / 2
    for x, y in points:
        draw.ellipse((x - radius, y - radius, x + radius, y + radius), fill=color)
    return canvas.resize((size, size), Image.Resampling.LANCZOS)


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    home = Image.open(DESIGN / "home_ref.jpeg").convert("RGB")
    device = Image.open(DESIGN / "device_ref.jpeg").convert("RGB")
    splash = Image.open(DESIGN / "splash_ref.jpeg").convert("RGB")

    header_logo = extract_dark_logo(home, (22, 51, 198, 99))
    header_logo.save(OUT / "logo_header.png")

    splash_mark = extract_light_logo(splash, (510, 196, 778, 482))
    splash_mark.save(OUT / "logo_mark_white.png")

    splash_word = extract_light_logo(splash, (432, 496, 846, 574))
    splash_word.save(OUT / "logo_word_white.png")

    banner = home.crop((24, 147, 743, 375))
    banner.save(OUT / "banner.jpg", quality=94, subsampling=0)

    small_earbuds = home.crop((38, 440, 200, 582))
    small_earbuds.save(OUT / "earbuds_small.png")

    hero_crop = device.crop((52, 194, 486, 645))
    hero_crop.save(OUT / "earbuds_hero_raw.png")
    feather_rectangle(hero_crop, 42).save(OUT / "earbuds_hero.png")

    splash_bg = make_splash_background(1200, 720)
    splash_bg.save(OUT / "splash_bg.png")

    chevron = make_chevron_icon()
    chevron.save(OUT / "chevron_down.png")

    icon = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
    draw = ImageDraw.Draw(icon)
    draw.rounded_rectangle((16, 16, 496, 496), radius=112, fill=(16, 17, 20, 255))
    mark = Image.open(OUT / "logo_mark_white.png").convert("RGBA")
    mark.thumbnail((372, 372), Image.Resampling.LANCZOS)
    icon.alpha_composite(mark, ((512 - mark.width) // 2, (512 - mark.height) // 2))
    icon.save(OUT / "icon.png")
    icon.save(OUT / "icon.ico", format="ICO", sizes=[(16, 16), (24, 24), (32, 32), (48, 48), (64, 64), (128, 128), (256, 256)])

    print("header_logo", header_logo.size)
    print("splash_mark", splash_mark.size)
    print("splash_word", splash_word.size)
    print("banner", banner.size)
    print("earbuds_small", small_earbuds.size)
    print("earbuds_hero", hero_crop.size)
    print("chevron_down", chevron.size)


if __name__ == "__main__":
    main()
