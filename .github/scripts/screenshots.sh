#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

adb shell pm grant "$PKG" android.permission.POST_NOTIFICATIONS
launch
shot google "Google Maps"
