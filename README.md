# ЕГЭ Информатика

Офлайн-приложение для подготовки к ЕГЭ по информатике: шпаргалки и шаблоны решений по всем 27 заданиям.
Никаких разрешений, никакой сети — весь контент внутри APK.

- Пакет: `ru.freejam.ege`
- Платформа: Android 8.0+ (minSdk 26), цель — Android 16 (targetSdk 37)
- Стек: Kotlin, Jetpack Compose, Material 3
- Лицензия: GPL-3.0-or-later (см. `LICENSE`)

## Что внутри

Вкладка **Задания** — 27 плиток, у каждой краткая теория, шаблон решения на Python, примеры с
проверенным выводом и раздел «Важные моменты».

Вкладка **Шпаргалки** — справочные темы: чтение данных из файла, строки и срезы, основы Python,
условия, циклы `while` и `for`, списки, функции, рекурсия.

Вкладка **Профиль** — переключение темы: как в системе, светлая, тёмная.

Переключение вкладок — свайпом или тапом по нижней панели; на широких экранах вместо нижней панели
появляется боковая навигация.

## Сборка

```bash
export JAVA_HOME="C:/Program Files/Android/Android Studio/jbr"
export ANDROID_HOME="$LOCALAPPDATA/Android/Sdk"
./gradlew.bat assembleDebug     # debug APK
./gradlew.bat assembleRelease   # релиз (нужен keystore.properties)
```

Для релизной сборки создайте `keystore.properties` в корне проекта:

```
storeFile=C:/artik/keys/ege-app-release.jks
storePassword=...
keyAlias=ege
keyPassword=...
```

Файл `keystore.properties` и `*.jks` в репозиторий не попадают (см. `.gitignore`).

## Проверка контента

Примеры кода в приложении — не картинки, а настоящий исполняемый код. Скрипт вытаскивает пары
`code`/`result` из `app/src/main/java/ru/freejam/ege/data/*.kt`, выполняет их и сверяет вывод:

```bash
python tools/verify_snippets.py
```

Текущее состояние: 216 из 216 проверяемых примеров совпадают. Ещё 18 фрагментов читают файл данных
(`17.txt`, `24.txt`, `26.txt`, `27A.txt`) — для них в листе указан ответ из источника.

Скрипт нельзя запускать параллельно: он пишет временный файл рядом с собой. Для фоновых прогонов
скопируйте его в отдельный каталог.

## Структура

```
app/src/main/java/ru/freejam/ege/
  MainActivity.kt
  data/            Cheatsheets.kt (модель), Task<N>.kt (27 заданий), RefSheets.kt (справочники)
  ui/              Screens.kt (каркас и навигация), CheatsheetScreens.kt (рендер листов), theme/
tools/             make_icon.py, verify_snippets.py
fastlane/          метаданные для F-Droid и магазинов
docs/              CONTENT.md (покрытие заданий), research/ (исследование по публикации)
```

## Публикация

- **F-Droid** — сборка из исходников, метаданные в `fastlane/metadata/android/`.
- **RuStore** — тот же подписанный APK; иконка 512×512 в `docs/assets/icon-512.png`.

Подробности и требования магазинов — в `docs/research/`.
