#!/system/bin/sh
# goingpara / Tiramisu Quest 2 post-root setup. Run as: /system/bin/su -c "sh post_setup.sh"
# Runs as uid 0. Applies the SukiSU SELinux policy patch, installs and authorizes
# the manager, then creates the full ksu domain (domain + mlstrustedsubject +
# netdomain + bluetoothdomain) so root works under enforcing SELinux without
# losing networking or the browser zygote.
STAGE=/data/local/tmp/.tiramisu
export PATH="/system/bin:/system/xbin:/vendor/bin:$PATH"
export TIRAMISU_STAGE_DIR="$STAGE"

OUT="$STAGE/post-result.out"
LOCK="$STAGE/post.lock"
DONE="$STAGE/post.done"
TE="$STAGE/ksu-live.te"
TE_FULL="$STAGE/ksu-full.te"
PHASE="$STAGE/post.phase"
BOOT_FILE="$STAGE/post.boot"
BOOT_ID="$(cat /proc/sys/kernel/random/boot_id 2>/dev/null)"
[ -z "$BOOT_ID" ] && BOOT_ID="unknown"

# A stale lock/done from the previous boot must never block this boot.
PREV_BOOT="$(cat "$BOOT_FILE" 2>/dev/null)"
if [ "$PREV_BOOT" != "$BOOT_ID" ]; then
  rm -rf "$LOCK" "$DONE" "$PHASE" 2>/dev/null
  echo "$BOOT_ID" > "$BOOT_FILE" 2>/dev/null
fi

if [ -f "$DONE" ] && [ -s "$OUT" ] && [ "$(cat "$DONE" 2>/dev/null)" = "$BOOT_ID" ]; then
  cat "$OUT"
  exit 0
fi

i=0
while ! mkdir "$LOCK" 2>/dev/null; do
  if [ -f "$DONE" ] && [ -s "$OUT" ] && [ "$(cat "$DONE" 2>/dev/null)" = "$BOOT_ID" ]; then
    cat "$OUT"
    exit 0
  fi
  sleep 1
  i=$((i + 1))
  if [ "$i" -ge 90 ]; then
    # Break a lock left by a dead worker in the same boot.
    rm -rf "$LOCK" 2>/dev/null
    i=0
    mkdir "$LOCK" 2>/dev/null || { sleep 1; continue; }
    break
  fi
done

if [ -f "$DONE" ] && [ -s "$OUT" ] && [ "$(cat "$DONE" 2>/dev/null)" = "$BOOT_ID" ]; then
  rmdir "$LOCK" 2>/dev/null
  cat "$OUT"
  exit 0
fi

rm -f "$PHASE" "$DONE" 2>/dev/null

(
  export TIRAMISU_STAGE_DIR="$STAGE"
  export TIRAMISU_STAGE_PHASE=post

  # Minimal early policy so su is usable while the post core runs.
  printf 'type ksu domain\npermissive ksu\n' > "$TE"
  applied=0
  n=0
  while [ "$n" -lt 20 ]; do
    if /system/bin/sh "$STAGE/ksud" sepolicy apply "$TE" >/dev/null 2>&1; then
      applied=1
      break
    fi
    n=$((n + 1))
    sleep 1
  done
  echo "[ksu-live] early sepolicy apply=$applied"

  "$STAGE/tiramisu-root"
  core_rc=$?
  echo "[tiramisu] post core rc=$core_rc"

  # Full domain setup matching kernel/selinux/rules.c. Attribute membership is
  # what keeps ksu allowed to use binder/net/bluetooth after permissive drops.
  cat > "$TE_FULL" <<'EOF'
type ksu domain
permissive ksu
typeattribute ksu mlstrustedsubject
typeattribute ksu netdomain
typeattribute ksu bluetoothdomain
type ksu_file file_type
typeattribute ksu_file mlstrustedobject
allow domain ksu binder *
allow domain ksu fd use
allow domain ksu unix_stream_socket { read write }
allow ksu ksu binder *
EOF
  full=0
  n=0
  while [ "$n" -lt 10 ]; do
    if /system/bin/sh "$STAGE/ksud" sepolicy apply "$TE_FULL" >/dev/null 2>&1; then
      full=1
      break
    fi
    n=$((n + 1))
    sleep 1
  done
  echo "[ksu-live] full sepolicy apply=$full"

  su_ctx=""
  n=0
  while [ "$n" -lt 10 ]; do
    su_ctx=$(/system/bin/su -c "cat /proc/self/attr/current" 2>/dev/null)
    [ "$su_ctx" = "u:r:ksu:s0" ] && break
    n=$((n + 1))
    sleep 1
  done
  echo "[ksu-live] su_ctx=$su_ctx"
  if [ "$su_ctx" = "u:r:ksu:s0" ]; then
    echo "[ksu-live] KSU_DOMAIN_OK"
  else
    echo "[ksu-live] KSU_DOMAIN_MISSING"
  fi

  # ---- restore stock Meta / Horizon state (v2's no_meta tweak persisted) ----
  pkill -f 'nometa\.sh' >/dev/null 2>&1
  for pkg in com.oculus.updater com.oculus.nux.ota com.oculus.ovrmonitormetricsservice \
      com.oculus.devicecheckinservice com.oculus.bugreportuploader com.oculus.bugreportservice \
      com.meta.federatedcomputing.oculus com.oculus.q4b.mdm com.oculus.q4bservice \
      com.oculus.companion.server com.oculus.panelapp.devicepairing com.meta.credentialsmanager; do
    pm enable --user 0 "$pkg" >/dev/null 2>&1 || pm enable "$pkg" >/dev/null 2>&1
  done
  for apk in /system_ext/priv-app/OSUpdater/OSUpdater.apk \
      /product/priv-app/Q4BService/Q4BService.apk \
      /system_ext/priv-app/CompanionServer/CompanionServer.apk; do
    if grep -qF " $apk " /proc/mounts 2>/dev/null; then umount "$apk" 2>/dev/null || umount -l "$apk" 2>/dev/null; fi
  done
  for bin in /system_ext/bin/telemetry /system_ext/bin/crashtelemetry /system_ext/bin/wifitelemetry; do
    if grep -qF " $bin " /proc/mounts 2>/dev/null; then umount "$bin" 2>/dev/null || umount -l "$bin" 2>/dev/null; fi
  done
  settings delete global ota_update_server_url >/dev/null 2>&1
  settings delete global ota_download_url >/dev/null 2>&1
  settings put global captive_portal_detection_enabled 1 >/dev/null 2>&1
  settings put global captive_portal_mode 1 >/dev/null 2>&1
  oculuspreferences --setc auto_up_defer_time_ms 0 >/dev/null 2>&1
  oculuspreferences --setc app_auto_updates_enabled 1 >/dev/null 2>&1
  oculuspreferences --setc update_before_shutdown_enabled 1 >/dev/null 2>&1

  # ---- restore stock boot animation / SystemUX (gray screen after reboot) ----
  for t in /system_ext/etc/bootanim/meta-horizonos.glb /system/system_ext/etc/bootanim/meta-horizonos.glb; do
    if grep -qF " $t " /proc/mounts 2>/dev/null; then umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null; fi
  done
  if grep -q '^/data/adb/sound_overlay /product/overlay ' /proc/mounts 2>/dev/null; then
    umount -l /product/overlay 2>/dev/null
  fi
  for t in /system_ext/priv-app/SystemUX/SystemUX.apk /system/system_ext/priv-app/SystemUX/SystemUX.apk; do
    if grep -qF " $t " /proc/mounts 2>/dev/null; then umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null; fi
  done
  rm -f /data/local/tmp/meta-horizonos.glb /data/local/tmp/StartupSoundOverlay.apk >/dev/null 2>&1
  echo "[ksu-live] stock_ui_meta_restored=1"

  # ---- persist wireless debugging across reboots ----
  pm grant konata.app android.permission.WRITE_SECURE_SETTINGS >/dev/null 2>&1
  appops set konata.app android:write_secure_settings allow >/dev/null 2>&1
  settings put global adb_wifi_enabled 1 >/dev/null 2>&1
  settings put global adb_enabled 1 >/dev/null 2>&1
  setprop persist.adb.tcp.port 5555 >/dev/null 2>&1
  echo "[ksu-live] keep_adb=1 wds=$(settings get global adb_wifi_enabled 2>/dev/null)"

  # Authorize the goingpara app's own ADB key so its built-in libadb link
  # reconnects to 127.0.0.1:5555 after every reboot without re-pairing.
  APPKEY=/data/data/konata.app/files/adbhome/.android/adbkey.pub
  ADBKEYS=/data/misc/adb/adb_keys
  if [ -r "$APPKEY" ]; then
    key="$(cat "$APPKEY" 2>/dev/null)"
    if [ -n "$key" ]; then
      mkdir -p /data/misc/adb 2>/dev/null
      touch "$ADBKEYS" 2>/dev/null
      if ! grep -qF "$key" "$ADBKEYS" 2>/dev/null; then
        printf '%s\n' "$key" >> "$ADBKEYS" 2>/dev/null
      fi
      chown system:shell "$ADBKEYS" 2>/dev/null
      chmod 640 "$ADBKEYS" 2>/dev/null
      echo "[ksu-live] app_adbkey_authorized=1"
    fi
  fi

  # SukiSU Nova stays installed as the manager app. Custard only drops stale manager entries.
  KSUD_BIN="$STAGE/ksud"
  [ -x /data/adb/ksud ] && KSUD_BIN=/data/adb/ksud
  "$KSUD_BIN" manager remove t1ramisu.app >/dev/null 2>&1
  NOVA_PKG=$(pm path com.sukisu.nova 2>/dev/null | head -1 | sed 's/package://')
  if [ -n "$NOVA_PKG" ] && [ -r "$NOVA_PKG" ]; then
    NOVA_CERT_SIZE=744
    NOVA_CERT_SHA=947ae944f3de4ed4c21a7e4f7953ecf351bfa2b36239da37a34111ad29993eef
    "$KSUD_BIN" manager add com.sukisu.nova "$NOVA_CERT_SIZE" "$NOVA_CERT_SHA" >/dev/null 2>&1
    echo "[ksu-live] nova_manager=present authorized=1"
  else
    echo "[ksu-live] nova_manager=missing (install SukiSU_Nova.apk)"
  fi
  exit 0
) > "$OUT" 2>&1

cat "$OUT"
if grep -q 'KSU_DOMAIN_OK' "$OUT" 2>/dev/null && grep -q 'tiramisu stage complete' "$OUT" 2>/dev/null; then
  echo "$BOOT_ID" > "$DONE" 2>/dev/null
fi
rmdir "$LOCK" 2>/dev/null
exit 0
