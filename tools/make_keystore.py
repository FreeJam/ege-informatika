"""Создаёт релизный ключ подписи для приложения ЕГЭ и файл keystore.properties.

Пароли генерируются случайно и НЕ печатаются в вывод: они сохраняются только в файлы
C:/artik/keys/ege-app-release.password.txt и keystore.properties (оба вне репозитория).
"""
import os
import secrets
import shutil
import subprocess
import sys

KEYS = "C:/artik/keys"
APP = "C:/artik/projects/ege-app"
JKS = os.path.join(KEYS, "ege-app-release.jks")
PWD_FILE = os.path.join(KEYS, "ege-app-release.password.txt")
ALIAS = "ege"
KEYTOOL = "C:/Program Files/Android/Android Studio/jbr/bin/keytool.exe"


def main():
    if os.path.exists(JKS):
        print("ключ уже есть:", JKS)
        return 0
    os.makedirs(KEYS, exist_ok=True)

    store_pwd = secrets.token_urlsafe(24)
    key_pwd = store_pwd  # PKCS12 не поддерживает разные пароли
    dname = "CN=FreeJam EGE Informatika, OU=FreeJam, O=FreeJam, L=Moscow, C=RU"

    cmd = [KEYTOOL, "-genkeypair", "-v",
           "-keystore", JKS, "-alias", ALIAS,
           "-keyalg", "RSA", "-keysize", "4096", "-validity", "10000",
           "-storetype", "PKCS12",
           "-storepass", store_pwd, "-keypass", key_pwd,
           "-dname", dname]
    r = subprocess.run(cmd, capture_output=True, text=True)
    if r.returncode != 0:
        print("keytool упал:", r.stderr[-800:])
        return 1

    with open(PWD_FILE, "w", encoding="utf-8") as f:
        f.write("alias=%s\nstorePassword=%s\nkeyPassword=%s\n" % (ALIAS, store_pwd, key_pwd))
    os.chmod(PWD_FILE, 0o600)

    props = os.path.join(APP, "keystore.properties")
    with open(props, "w", encoding="utf-8") as f:
        f.write("storeFile=%s\nstorePassword=%s\nkeyAlias=%s\nkeyPassword=%s\n"
                % (JKS.replace("\\", "/"), store_pwd, ALIAS, key_pwd))

    # отпечаток — публичная информация, его можно показывать
    fp = subprocess.run([KEYTOOL, "-list", "-v", "-keystore", JKS, "-alias", ALIAS,
                         "-storepass", store_pwd], capture_output=True, text=True).stdout
    for line in fp.splitlines():
        if "SHA256" in line or "SHA-256" in line or "Valid" in line:
            print(line.strip())
    print("создан ключ:", JKS)
    print("пароли сохранены в:", PWD_FILE, "и", props)
    return 0


if __name__ == "__main__":
    sys.exit(main())
