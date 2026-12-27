package com.goingpara.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;

/* JADX INFO: loaded from: classes2.dex */
public final class GpBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? null : intent.getAction();
        if (action == null) {
            return;
        }
        if (action.equals("android.intent.action.BOOT_COMPLETED") || action.equals("android.intent.action.LOCKED_BOOT_COMPLETED") || action.equals("android.intent.action.QUICKBOOT_POWERON")) {
            Context applicationContext = context.getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("tiramisu_settings", 0);
            SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("goingpara", 0);
            if (sharedPreferences.getBoolean("root_on_boot", true) || sharedPreferences2.getBoolean("skip_boot_autoroot", false)) {
                try {
                    if (applicationContext.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                        Settings.Global.putInt(applicationContext.getContentResolver(), "adb_wifi_enabled", 1);
                        Settings.Global.putInt(applicationContext.getContentResolver(), "adb_enabled", 1);
                    }
                } catch (Throwable unused) {
                }
                try {
                    applicationContext.startForegroundService(new Intent(applicationContext, (Class<?>) GpBootService.class));
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
