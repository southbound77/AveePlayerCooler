"""Test songs. A steady chord (so the visualizers look the same whenever the picture is taken), a
song with a beat, and 41 short tagged songs so the Library, Albums, Artists, Genres and Folders have rows."""
import os, random, subprocess, sys
import numpy as np
import imageio_ffmpeg
from PIL import Image, ImageDraw

OUT = sys.argv[1]
SR = 44100
FF = imageio_ffmpeg.get_ffmpeg_exe()
os.makedirs(OUT, exist_ok=True)
rng = np.random.default_rng(1)


def write(path, x, tags=None, art=None):
    cmd = [FF, "-v", "error", "-y", "-f", "s16le", "-ar", str(SR), "-ac", "1", "-i", "-"]
    if art: cmd += ["-i", art, "-map", "0:a", "-map", "1:v", "-c:v", "copy", "-disposition:v", "attached_pic"]
    for k, v in (tags or {}).items(): cmd += ["-metadata", f"{k}={v}"]
    if path.endswith(".mp3"): cmd += ["-c:a", "libmp3lame", "-b:a", "192k", "-id3v2_version", "3"]
    os.makedirs(os.path.dirname(path), exist_ok=True)
    subprocess.run(cmd + [path], input=(np.clip(x, -1, 1) * 30000).astype("<i2").tobytes(), check=True)


def steady(sec):
    # whole numbers of cycles per second, so every second is the same as the last
    t = np.arange(SR) / SR
    s = sum(a * np.sin(2 * np.pi * f * t) for f, a in
            ((55, .30), (110, .22), (220, .16), (330, .12), (660, .09), (1320, .06), (2640, .04), (5280, .03), (9000, .02)))
    return np.tile(s, sec)


def beat(sec, root):
    t = np.arange(SR * sec) / SR
    b = t % 0.5
    kick = np.sin(2 * np.pi * (50 + 120 * np.exp(-b * 30)) * b) * np.exp(-b * 9)
    bass = 0.45 * np.sin(2 * np.pi * root * t) * (0.6 + 0.4 * np.exp(-b * 4))
    chord = sum(np.sin(2 * np.pi * root * 4 * r * t) for r in (1, 1.26, 1.5)) * 0.12
    hat = (rng.random(t.size) * 2 - 1) * 0.25 * np.exp(-((t + 0.25) % 0.25) * 40)
    return 0.8 * (0.55 * kick + bass + chord + hat)


def cover(name, col):
    im = Image.new("RGB", (600, 600), col); d = ImageDraw.Draw(im)
    d.ellipse((150, 150, 450, 450), fill="white"); d.rectangle((0, 0, 120, 120), fill="black")
    p = f"/tmp/{name}.jpg"; im.save(p, quality=92); return p


red, green = cover("red", (200, 40, 60)), cover("green", (30, 150, 90))
write(f"{OUT}/1 Beat.wav", beat(240, 55.0))     # no tags: shows the letter art
write(f"{OUT}/2 Short.wav", beat(20, 65.4))
write(f"{OUT}/0 Steady Tone.mp3", steady(600), dict(title="0 Steady Tone", artist="Alpha Band", album="First Album", genre="Rock", track="1", date="2020"), red)
random.seed(4)
short = steady(5)
for i in range(41):
    letter = chr(65 + i % 26)
    write(f"{OUT}/{'Folder A' if i % 2 else 'Folder B'}/{letter} song {i:02d}.mp3", short,
          dict(title=f"{letter} song {i:02d}", artist=("Alpha Band", "Bravo", "Charlie")[i % 3],
               album=("First Album", "Second Album", "Third Album", "Fourth Album")[i % 4],
               genre=("Rock", "Electronic")[i % 2], track=str(i + 1), date=str(2000 + i % 20)),
          (red, green, None)[i % 3])
with open(f"{OUT}/Test list.m3u", "w") as f: f.write("#EXTM3U\n1 Beat.wav\n2 Short.wav\n0 Steady Tone.mp3\n")
print(len([1 for _, _, fs in os.walk(OUT) for _ in fs]), "files")
