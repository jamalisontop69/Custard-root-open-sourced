#!/system/bin/sh
# No Meta: disables Meta telemetry/updater packages, bind-mounts blockers over
# the updater APKs and telemetry daemons, and enforces OTA-disabling settings
# until stopped with --stop.
RUNFILE=/dev/.nometa_running
PIDFILE=/dev/.nometa.pid
EMPTYRC=/dev/.nometa_empty.rc

PKGS="
com.oculus.updater
com.oculus.nux.ota
com.oculus.ovrmonitormetricsservice
com.oculus.devicecheckinservice
com.oculus.bugreportuploader
com.oculus.bugreportservice
com.meta.federatedcomputing.oculus
com.oculus.q4b.mdm
com.oculus.q4bservice
com.oculus.companion.server
com.oculus.panelapp.devicepairing
"

PROTECTED_APKS="
/system_ext/priv-app/OSUpdater/OSUpdater.apk
/product/priv-app/Q4BService/Q4BService.apk
/system_ext/priv-app/CompanionServer/CompanionServer.apk
"

TELEMETRY_BINS="
/system_ext/bin/telemetry
/system_ext/bin/crashtelemetry
/system_ext/bin/wifitelemetry
"

TELEMETRY_RCS="
/system_ext/etc/init/telemetry.rc
/system_ext/etc/init/crashtelemetry.rc
/system_ext/etc/init/wifitelemetry.rc
/system_ext/etc/init/vendor.oculus.hardware.telemetry@1.0-service.rc
"

BUSYBOX=""

pick_busybox() {
  if [ -x /data/adb/ksu/bin/busybox ]; then
    BUSYBOX=/data/adb/ksu/bin/busybox
  elif command -v busybox >/dev/null 2>&1; then
    BUSYBOX=busybox
  else
    BUSYBOX=""
  fi
}

mounted_path() {
  grep -qF " $1 " /proc/mounts 2>/dev/null
}

bind_true() {
  target="$1"
  [ -f "$target" ] || return 0
  mounted_path "$target" && return 0
  if [ -n "$BUSYBOX" ]; then
    "$BUSYBOX" mount -o bind /system/bin/true "$target" 2>/dev/null && return 0
  fi
  mount -o bind /system/bin/true "$target" 2>/dev/null
}

bind_empty() {
  target="$1"
  [ -f "$target" ] || return 0
  mounted_path "$target" && return 0
  if [ -n "$BUSYBOX" ]; then
    "$BUSYBOX" mount -o bind "$EMPTYRC" "$target" 2>/dev/null && return 0
  fi
  mount -o bind "$EMPTYRC" "$target" 2>/dev/null
}

unmount_path() {
  target="$1"
  [ -n "$target" ] || return 0
  umount "$target" 2>/dev/null && return 0
  if [ -n "$BUSYBOX" ]; then
    "$BUSYBOX" umount "$target" 2>/dev/null && return 0
  fi
  umount -l "$target" 2>/dev/null || true
}

read_pidfile() {
  [ -f "$PIDFILE" ] || return 1
  p=$(tr -cd '0-9' < "$PIDFILE" 2>/dev/null)
  [ -n "$p" ] || return 1
  echo "$p"
}

pid_is_loop() {
  p="$1"
  case "$p" in ''|*[!0-9]*) return 1 ;; esac
  kill -0 "$p" 2>/dev/null || return 1
  tr '\0' ' ' < "/proc/$p/cmdline" 2>/dev/null | grep -q 'nometa\.sh'
}

find_loops() {
  seen=""
  if [ -f "$PIDFILE" ]; then
    p=$(read_pidfile)
    if [ -n "$p" ] && pid_is_loop "$p"; then
      echo "$p"
      seen=" $p "
    fi
  fi
  if command -v pgrep >/dev/null 2>&1; then
    for p in $(pgrep -f '[n]ometa\.sh --loop' 2>/dev/null); do
      case "$seen" in *" $p "*) continue ;; esac
      pid_is_loop "$p" || continue
      echo "$p"
      seen="$seen$p "
    done
  fi
}

disable_all() {
  pick_busybox
  : > "$EMPTYRC" 2>/dev/null

  for apk in $PROTECTED_APKS; do
    bind_true "$apk"
  done
  for bin in $TELEMETRY_BINS; do
    bind_true "$bin"
  done
  for rc in $TELEMETRY_RCS; do
    bind_empty "$rc"
  done

  for pkg in $PKGS; do
    pkill -f "$pkg" 2>/dev/null
    am force-stop "$pkg" 2>/dev/null
  done
  for bin in $TELEMETRY_BINS; do
    pkill -f "$bin" 2>/dev/null
  done
  pkill -f "vendor.oculus.hardware.telemetry" 2>/dev/null
  setprop ctl.stop telemetry 2>/dev/null
  setprop ctl.stop crashtelemetry 2>/dev/null
  setprop ctl.stop wifitelemetry 2>/dev/null
  setprop ctl.stop oculus-hardware-telemetry-1-0 2>/dev/null

  for pkg in $PKGS; do
    if pm path "$pkg" >/dev/null 2>&1; then
      pm disable-user --user 0 "$pkg" >/dev/null 2>&1
    fi
  done

  settings put global ota_update_server_url http://127.0.0.1/ 2>/dev/null
  settings put global ota_download_url http://127.0.0.1/ 2>/dev/null
  oculuspreferences --setc auto_up_defer_time_ms 999999999999 2>/dev/null
  oculuspreferences --setc app_auto_updates_enabled 0 2>/dev/null
  oculuspreferences --setc update_before_shutdown_enabled 0 2>/dev/null
  update_engine_client --cancel 2>/dev/null
  update_engine_client --reset_status 2>/dev/null
}

restore_all() {
  pick_busybox
  for apk in $PROTECTED_APKS; do
    unmount_path "$apk"
  done
  for bin in $TELEMETRY_BINS; do
    unmount_path "$bin"
  done
  for rc in $TELEMETRY_RCS; do
    unmount_path "$rc"
  done
  rm -f "$EMPTYRC" 2>/dev/null

  settings delete global ota_update_server_url 2>/dev/null
  settings delete global ota_download_url 2>/dev/null
  oculuspreferences --setc auto_up_defer_time_ms 0 2>/dev/null
  oculuspreferences --setc app_auto_updates_enabled 1 2>/dev/null
  oculuspreferences --setc update_before_shutdown_enabled 1 2>/dev/null

  for pkg in $PKGS; do
    pm enable --user 0 "$pkg" >/dev/null 2>&1 || pm enable "$pkg" >/dev/null 2>&1
  done

  setprop ctl.start telemetry 2>/dev/null
  setprop ctl.start crashtelemetry 2>/dev/null
  setprop ctl.start wifitelemetry 2>/dev/null
  setprop ctl.start oculus-hardware-telemetry-1-0 2>/dev/null
  update_engine_client --reset_status 2>/dev/null
}

start_loop() {
  for p in $(find_loops); do
    echo "nometa already running (pid $p)"
    return 0
  done
  if [ "$(id -u 2>/dev/null)" != "0" ]; then
    echo "nometa needs root" >&2
    return 1
  fi
  rm -f "$RUNFILE" "$PIDFILE"
  if command -v setsid >/dev/null 2>&1; then
    setsid sh "$0" --loop < /dev/null > /dev/null 2>&1 &
  elif command -v nohup >/dev/null 2>&1; then
    nohup sh "$0" --loop < /dev/null > /dev/null 2>&1 &
  else
    sh "$0" --loop < /dev/null > /dev/null 2>&1 &
  fi
  i=0
  while [ "$i" -lt 20 ]; do
    p=$(read_pidfile)
    if [ -n "$p" ] && pid_is_loop "$p"; then
      echo "nometa started (pid $p)"
      return 0
    fi
    sleep 0.1 2>/dev/null || sleep 1
    i=$((i + 1))
  done
  echo "nometa loop did not start" >&2
  return 1
}

stop_loop() {
  for p in $(find_loops); do
    kill -TERM "$p" 2>/dev/null
  done
  sleep 0.2 2>/dev/null || true
  pids=$(find_loops)
  for p in $pids; do
    pkill -9 -P "$p" 2>/dev/null
    kill -9 "$p" 2>/dev/null
  done
  if command -v pkill >/dev/null 2>&1; then
    pkill -9 -f '[n]ometa\.sh --loop' 2>/dev/null
  fi
  rm -f "$RUNFILE" "$PIDFILE"
  restore_all
  echo "nometa stopped"
  return 0
}

loop_main() {
  existing=$(read_pidfile)
  if [ -n "$existing" ] && [ "$existing" != "$$" ] && pid_is_loop "$existing"; then
    exit 0
  fi
  echo $$ > "$PIDFILE"
  touch "$RUNFILE"
  trap 'rm -f "$RUNFILE" "$PIDFILE"; exit 0' TERM INT HUP

  i=0
  while [ "$i" -lt 13 ]; do
    disable_all
    if ! pm path com.oculus.updater >/dev/null 2>&1 \
       || [ "$(pm list packages -d 2>/dev/null | grep -c com.oculus.updater)" -ge 1 ] \
       || mounted_path /system_ext/priv-app/OSUpdater/OSUpdater.apk; then
      break
    fi
    i=$((i + 1))
    sleep 10
  done

  while true; do
    sleep 300
    disable_all
  done
}

case "$1" in
  --loop)
    loop_main
    exit 0
    ;;
  --stop)
    stop_loop
    exit $?
    ;;
  --status)
    p=""
    for x in $(find_loops); do
      p="$x"
      break
    done
    if [ -n "$p" ]; then
      echo "running (pid $p)"
      exit 0
    fi
    echo "stopped"
    exit 1
    ;;
  ""|--start)
    start_loop
    exit $?
    ;;
  *)
    echo "usage: $0 [--start|--stop|--status]" >&2
    exit 2
    ;;
esac
