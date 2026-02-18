#!/usr/bin/env bash
set -euo pipefail

# Build APK using system Gradle because wrapper can't be generated in the restricted environment.
gradle --no-daemon clean :app:assembleDebug
