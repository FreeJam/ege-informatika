#!/usr/bin/env python3
"""Проверка примеров кода в контенте приложения ЕГЭ.

Вытаскивает пары code/result из Kotlin-файлов данных и запускает код,
сравнивая вывод с ожидаемым результатом.

Запуск: python verify_snippets.py [каталог_с_Task*.kt]
"""
import glob
import os
import re
import subprocess
import sys
import textwrap

DEFAULT_DIR = "C:/artik/projects/ege-app/app/src/main/java/ru/freejam/ege/data"

code_re = re.compile(r'code = """\n(.*?)"""\.trimIndent\(\)', re.S)
res_re = re.compile(r'result = "((?:[^"\\]|\\.)*)"')


def pairs_from(path):
    src = open(path, encoding="utf-8").read()
    events = [(m.start(), "code", m.group(1)) for m in code_re.finditer(src)]
    events += [(m.start(), "res", m.group(1)) for m in res_re.finditer(src)]
    events.sort()
    pairs, pending = [], None
    for _, kind, val in events:
        if kind == "code":
            pending = val
        elif pending is not None:
            pairs.append((pending, val))
            pending = None
    return pairs


def main():
    directory = sys.argv[1] if len(sys.argv) > 1 else DEFAULT_DIR
    here = os.path.dirname(os.path.abspath(__file__))
    tmp = os.path.join(here, "_snippet.py")
    total = ok = 0

    for path in sorted(glob.glob(os.path.join(directory, "*.kt"))):
        pairs = pairs_from(path)
        print("--- %s: %d примеров" % (os.path.basename(path), len(pairs)))
        for i, (code, result) in enumerate(pairs, 1):
            code = textwrap.dedent(code).strip("\n") + "\n"
            expected = result.replace(chr(92) + "n", chr(10))
            if "..." in code:
                print("   SKIP #%d (заглушка)" % i)
                continue
            if "open(" in code:
                print("   SKIP #%d (нужен файл с данными)" % i)
                continue
            with open(tmp, "w", encoding="utf-8") as fh:
                fh.write(code)
            r = subprocess.run([sys.executable, tmp], capture_output=True, text=True,
                               encoding="utf-8", cwd=here)
            got = r.stdout.replace("\r\n", "\n").rstrip("\n")
            good = r.returncode == 0 and got == expected
            total += 1
            ok += good
            print("   %s #%d: got=%r expected=%r err=%r"
                  % ("OK  " if good else "FAIL", i, got, expected, r.stderr.strip()[-120:]))

    print("\nИТОГО: %d/%d прошли" % (ok, total))
    return 0 if ok == total and total else 1


if __name__ == "__main__":
    sys.exit(main())
