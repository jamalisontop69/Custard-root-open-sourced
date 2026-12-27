#!/system/bin/sh
# bind-mounts the staged boot animation over the system default and the
# sound overlay over /product/overlay when its apk was staged too

ANIM_ASSET_SRC=/data/local/tmp/meta-horizonos.glb
SOUND_APK_SRC=/data/local/tmp/StartupSoundOverlay.apk
SOUND_OVERLAY_DIR=/data/adb/sound_overlay
PRODUCT_OVERLAY=/product/overlay

log() { echo "[bootanimation] $*"; }

if [ -f /system_ext/etc/bootanim/meta-horizonos.glb ]; then
    ANIM_TARGET=/system_ext/etc/bootanim/meta-horizonos.glb
elif [ -f /system/system_ext/etc/bootanim/meta-horizonos.glb ]; then
    ANIM_TARGET=/system/system_ext/etc/bootanim/meta-horizonos.glb
else
    ANIM_TARGET=""
fi

if [ ! -f "$ANIM_ASSET_SRC" ]; then
    log "animation asset missing - skipping"
elif [ -z "$ANIM_TARGET" ]; then
    log "no bootanim target on this firmware - skipping"
else
    umount "$ANIM_TARGET" 2>/dev/null
    if mount -o bind "$ANIM_ASSET_SRC" "$ANIM_TARGET" 2>/data/local/tmp/ba_mnt_err; then
        log "boot animation mounted"
        stop bootanimation 2>/dev/null
        killall bootanimation 2>/dev/null
        start bootanimation 2>/dev/null
    else
        log "mount failed: $(cat /data/local/tmp/ba_mnt_err 2>/dev/null)"
    fi
fi

if [ -f "$SOUND_APK_SRC" ] && [ -d "$PRODUCT_OVERLAY" ]; then
    mkdir -p "$SOUND_OVERLAY_DIR"
    if grep -qE "^[^ ]+ $PRODUCT_OVERLAY " /proc/mounts; then
        umount -l "$PRODUCT_OVERLAY"
    fi
    if [ -z "$(ls -A "$SOUND_OVERLAY_DIR" 2>/dev/null)" ]; then
        cp -a "$PRODUCT_OVERLAY/." "$SOUND_OVERLAY_DIR/"
    fi
    cp "$SOUND_APK_SRC" "$SOUND_OVERLAY_DIR/StartupSoundOverlay.apk"
    chmod 755 "$SOUND_OVERLAY_DIR" 2>/dev/null
    chmod 644 "$SOUND_OVERLAY_DIR"/*.apk 2>/dev/null
    # Zygote opens the overlay RRO APKs with its own SELinux access. Keep the
    # whole overlay directory system_file-labelled; inheriting adb_data_file
    # from /data/adb makes zygote abort on /product/overlay/PlatformRRO.apk.
    chcon -R u:object_r:system_file:s0 "$SOUND_OVERLAY_DIR" 2>/dev/null
    chcon u:object_r:system_file:s0 "$SOUND_OVERLAY_DIR/StartupSoundOverlay.apk" 2>/dev/null
    if mount -o bind "$SOUND_OVERLAY_DIR" "$PRODUCT_OVERLAY" 2>/data/local/tmp/ba_sound_mnt_err; then
        log "sound overlay mounted"
    else
        log "sound overlay mount failed: $(cat /data/local/tmp/ba_sound_mnt_err 2>/dev/null)"
    fi
fi

rm -f /data/local/tmp/ba_mnt_err /data/local/tmp/ba_sound_mnt_err "$SOUND_APK_SRC"
