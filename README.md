# Fast VPN Settings

Плитка для шторки быстрых настроек Android, которая одним нажатием открывает **«Настройки VPN»** — ту самую страницу со списком VPN-профилей (КП БС, ByeByeDPI, Nova, Psiphon и любых других).

Надоело каждый раз лезть в Настройки → Сеть → VPN? Тапнул плитку в шторке — и ты уже там.

![Плитка VPN в шторке](docs/preview.png)

## Что делает

- Добавляет в шторку плитку **VPN** с белым щитом.
- Нажатие сразу открывает страницу «Настройки VPN» (`Settings.ACTION_VPN_SETTINGS`).
- Если экран заблокирован, плитка сначала попросит разблокировать телефон и затем откроет настройки.
- Никаких разрешений, никакого интернета, никакой рекламы и аналитики: приложение вообще ничего не делает, кроме открытия системного экрана.
- Не трогает VPN-профили и не меняет настройки — только открывает нужную страницу.

## Установка

1. Скачайте APK из раздела **[Releases](https://github.com/Papirus47/fast-vpn-settings/releases/latest)** (например, `FastVPN-Settings-1.2.apk`).
2. Откройте файл на телефоне и разрешите установку из этого источника.
3. Запустите приложение **Fast VPN Settings** один раз.
4. Потяните шторку вниз → нажмите карандаш (изменить плитки) → найдите **VPN** и перетащите её в первый ряд.

Готово: тап по плитке открывает настройки VPN.

## Требования

- Android 8.0 (API 26) и новее.
- Любая оболочка с плитками быстрых настроек (AOSP, MIUI/HyperOS, One UI, Pixel и т.д.).

## Сборка из исходников

Приложение крошечное: чистый Java, без Gradle, AndroidX и сторонних библиотек.

Нужны: OpenJDK 17, `aapt2`, `d8`, `apksigner` и `android.jar` (Android 36).
Скрипты из папки `scripts/` ставят инструменты и собирают APK прямо на телефоне (Alpine Linux / Termux):

```bash
bash scripts/setup-toolchain.sh     # один раз: скачает инструменты
bash scripts/build-apk.sh .         # соберёт build/app.apk
```

Либо соберите как обычный проект в Android Studio (minSdk 26).

Структура:

```
AndroidManifest.xml                 манифест: активити + TileService
java/com/buddyapps/vpntile/         MainActivity и VpnTileService
res/drawable/                       иконки (вектор)
tools/TilePreview.java              генератор картинки-превью (не часть APK)
```

## Как это работает

`VpnTileService` — обычный `TileService` из Android framework:

```java
Intent intent = new Intent(Settings.ACTION_VPN_SETTINGS);
intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
startActivityAndCollapse(intent);   // на API 34+ — через PendingIntent
```

## Лицензия

MIT — см. [LICENSE](LICENSE).

---

# Fast VPN Settings (English)

A tiny Android Quick Settings tile that opens the system **VPN settings** screen in one tap. No permissions, no network, no ads, no tracking — it only launches `Settings.ACTION_VPN_SETTINGS`. Requires Android 8.0+. Install the APK from Releases, open the app once, then add the **VPN** tile from the Quick Settings edit screen. MIT licensed.
