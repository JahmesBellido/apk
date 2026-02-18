# QR History App (Android)

Aplicación Android que:
- lee el texto de un código QR,
- guarda cada lectura en base de datos local (Room),
- muestra el historial con fecha y hora.

## Cómo obtener el `.apk` listo para descargar

> Nota: entiendo que pediste un archivo `.pal`, normalmente en Android el instalable es `.apk`.

Este repositorio ya incluye un workflow de GitHub Actions que compila el APK y lo deja como artefacto descargable.

### Opción 1 (recomendada): GitHub Actions
1. Sube este repositorio a GitHub.
2. Ve a la pestaña **Actions**.
3. Ejecuta el workflow **Build Android APK**.
4. Al terminar, descarga el artefacto **`qr-history-debug-apk`**.
5. Dentro estará el archivo `app-debug.apk` listo para instalar.

### Opción 2: compilar localmente
Requisitos:
- Android SDK instalado
- JDK 17
- Gradle

Comando:

```bash
./scripts/build-apk.sh
```

APK generado en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Funcionalidad principal
- Escaneo QR en tiempo real con CameraX + ML Kit.
- Persistencia local con Room (`ScanRecord`).
- Historial ordenado por fecha más reciente primero.
