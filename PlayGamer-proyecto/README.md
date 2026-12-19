# Play Gamer (proyecto Android)

Proyecto de ejemplo de una tienda independiente para descargar APK desde enlaces HTTPS directos.

## Generar el APK en Windows
1. Descomprime este ZIP en una PC con Windows.
2. Instala Android Studio y Android SDK 35: https://developer.android.com/studio
3. Instala Gradle y asegúrate de que el comando `gradle` funcione en CMD/PowerShell (PATH).
4. Haz doble clic en `GENERAR_APK.bat`.
5. El APK debug quedará en `app/build/outputs/apk/debug/app-debug.apk`.

También puedes abrir la carpeta del proyecto en Android Studio y elegir **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

**Importante:** este ZIP no es un APK. El BAT compila el proyecto en una PC Windows; no se ejecuta en Android. La primera compilación necesita Internet para descargar dependencias y el SDK.

## Detalles
- Nombre: Play Gamer
- Identificador propio: `com.playgamer.store`
- No modifica ni reemplaza Google Play Store.
- No accede al saldo, compras ni cuenta de Google Play.
- Solo acepta enlaces HTTPS directos que terminen en `.apk`.
- Android solicita confirmación antes de instalar cada APK.
