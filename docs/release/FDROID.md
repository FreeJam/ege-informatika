# Рецепт для fdroiddata (F-Droid)

Этот файл — заготовка метаданных для репозитория [fdroiddata](https://gitlab.com/fdroid/fdroiddata).
Порядок подачи: форк → ветка → файл `metadata/ru.freejam.ege.yml` → merge request.

```yaml
Categories:
  - Science & Education
License: GPL-3.0-or-later
AuthorName: FreeJam
WebSite: https://github.com/FreeJam/ege-informatika
SourceCode: https://github.com/FreeJam/ege-informatika
IssueTracker: https://github.com/FreeJam/ege-informatika/issues
Changelog: https://github.com/FreeJam/ege-informatika/releases

AutoName: ЕГЭ Информатика 2027

RepoType: git
Repo: https://github.com/FreeJam/ege-informatika.git

Builds:
  - versionName: 1.0.0
    versionCode: 10000
    commit: v1.0.0
    subdir: app
    gradle:
      - yes

AutoUpdateMode: Version
UpdateCheckMode: Tags
CurrentVersion: 1.0.0
CurrentVersionCode: 10000
```

## Что важно проверить перед подачей

1. **Версия сборочного образа F-Droid.** Проект собирается на AGP 9.4.1, Gradle 9.6,
   Kotlin 2.4.21, `compileSdk`/`targetSdk` 37. Если образ F-Droid этих версий не знает,
   сборка упадёт на этапе скачивания зависимостей или SDK. Варианты: подождать обновления
   образа, либо для F-Droid понизить AGP/Gradle/compileSdk до поддерживаемых (содержимое
   приложения от этого не зависит).
2. **Разрешения и телеметрия.** В манифесте нет ни одного `uses-permission`, зависимостей
   Google Play Services и проприетарных библиотек нет — по этим пунктам замечаний быть не должно.
3. **AntiFeatures** не требуются: обновления встроенным апдейтером нет, рекламы нет,
   трекинга нет.
4. **Воспроизводимость.** Сборка F-Droid подписывается их ключом; APK с GitHub Releases и
   APK F-Droid будут иметь разные подписи — это нормально, конфликта не будет, потому что
   пользователи ставят приложение из одного магазина.
5. **Метаданные витрины** лежат в репозитории (`fastlane/metadata/android/`), F-Droid
   подхватывает их автоматически: название, краткое и полное описание, список изменений,
   иконка, скриншоты.

## Локальная проверка рецепта

Полноценно проверить рецепт можно только на Linux с Docker (в текущем окружении их нет):

```bash
git clone https://gitlab.com/fdroid/fdroiddata
cd fdroiddata
pip install fdroidserver
fdroid lint ru.freejam.ege
fdroid build ru.freejam.ege      # требует установленного Android SDK и настроенного образа
```

Проверку `fdroid lint` без сборки можно сделать и на Windows в WSL.
