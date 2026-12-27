package com.goingpara.app;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.os.IBinder;
import android.provider.Settings;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public final class GpBootService extends Service {
    private static final String CHANNEL = "gp_boot_auto";
    private static final long MAX_WAIT_MS = 480000;
    private static final int NOTIF_ID = 43;
    private WifiManager.MulticastLock multicast;
    private NotificationManager nm;
    private volatile boolean running;
    private Thread worker;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.nm = (NotificationManager) getSystemService("notification");
        try {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, "Custard auto-root", 2);
            notificationChannel.setShowBadge(false);
            this.nm.createNotificationChannel(notificationChannel);
        } catch (Throwable unused) {
        }
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("goingpara-boot-mdns");
                this.multicast = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
                this.multicast.acquire();
            }
        } catch (Throwable unused2) {
        }
    }

    private Notification notif(String str, String str2) {
        return new Notification.Builder(this, CHANNEL).setSmallIcon(R.drawable.ic_lock_lock).setContentTitle(str).setContentText(str2).setOngoing(true).build();
    }

    private void update(String str, String str2) {
        try {
            this.nm.notify(NOTIF_ID, notif(str, str2));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        startForeground(NOTIF_ID, notif("Custard auto-root", "Waiting for headset ADB..."));
        if (this.running) {
            return 1;
        }
        this.running = true;
        Thread thread = new Thread(new Runnable() { // from class: com.goingpara.app.GpBootService.1
            @Override // java.lang.Runnable
            public void run() {
                GpBootService.this.loop();
            }
        }, "gp-boot-root");
        this.worker = thread;
        thread.start();
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.running = false;
        Thread thread = this.worker;
        if (thread != null) {
            thread.interrupt();
        }
        WifiManager.MulticastLock multicastLock = this.multicast;
        if (multicastLock != null) {
            try {
                if (multicastLock.isHeld()) {
                    this.multicast.release();
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    private boolean canWriteSecure() {
        try {
            return checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
        } catch (Throwable unused) {
        }
    }

    private void assertAdbOn() {
        if (canWriteSecure()) {
            try {
                Settings.Global.putInt(getContentResolver(), "adb_wifi_enabled", 1);
                Settings.Global.putInt(getContentResolver(), "adb_enabled", 1);
            } catch (Throwable unused) {
            }
        }
    }

    private static String stateName(Object obj) {
        try {
            Object objInvoke = obj.getClass().getMethod("r", null).invoke(obj, null);
            if (objInvoke == null) {
                return "IDLE";
            }
            return objInvoke.toString();
        } catch (Throwable unused) {
            return "IDLE";
        }
    }

    private static String stateMessage(Object obj) {
        try {
            Object objInvoke = obj.getClass().getMethod("q", null).invoke(obj, null);
            if (objInvoke == null) {
                return "";
            }
            return String.valueOf(objInvoke);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String adbSerial(Object obj, Context context) {
        try {
            Object objInvoke = obj.getClass().getMethod("f", Context.class).invoke(obj, context);
            if (objInvoke == null) {
                return null;
            }
            return String.valueOf(objInvoke);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean suWorks() {
        Process processStart;
        if (!new File("/system/bin/su").exists()) {
            return false;
        }
        try {
            processStart = new ProcessBuilder("/system/bin/su", "-c", "id").redirectErrorStream(true).start();
            try {
                String line = new BufferedReader(new InputStreamReader(processStart.getInputStream())).readLine();
                processStart.waitFor();
                return line != null && line.contains("uid=0");
            } catch (Throwable unused) {
                if (processStart != null) {
                    try {
                        processStart.destroy();
                    } catch (Throwable unused2) {
                    }
                }
                return false;
            }
        } catch (Throwable unused3) {
            processStart = null;
        }
    }

    private String bootAutoConnect(Object obj, SharedPreferences sharedPreferences) {
        String[] strArr = {sharedPreferences.getString("connect_host", ""), sharedPreferences.getString("last_serial", ""), "127.0.0.1:5555", "localhost:5555"};
        for (int i2 = 0; i2 < 4; i2++) {
            String str = strArr[i2];
            if (str != null && str.contains(":")) {
                try {
                    obj.getClass().getMethod("b", Context.class, String.class, Integer.TYPE).invoke(obj, getApplicationContext(), str, 4);
                    String strAdbSerial = adbSerial(obj, getApplicationContext());
                    if (strAdbSerial != null && strAdbSerial.length() > 0) {
                        sharedPreferences.edit().putString("connect_host", str).putString("last_serial", strAdbSerial).apply();
                        return strAdbSerial;
                    }
                } catch (Throwable unused) {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loop() {
        long j2;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis() + MAX_WAIT_MS;
        try {
            SharedPreferences sharedPreferences = getSharedPreferences("goingpara", 0);
            if (sharedPreferences.getBoolean("skip_boot_autoroot", false)) {
                sharedPreferences.edit().putBoolean("skip_boot_autoroot", false).commit();
                update("Custard", "Headset rebooted. Open Custard and tap ROOT to finish.");
                sleep(1500L);
                finish();
                return;
            }
            Object obj = Class.forName("W1.b").getField("a").get(null);
            Object obj2 = Class.forName("W1.r").getField("o").get(null);
            long j3 = 0;
            boolean z3 = false;
            while (this.running && System.currentTimeMillis() < jCurrentTimeMillis) {
                assertAdbOn();
                String strStateName = stateName(obj2);
                if (!strStateName.equals("DONE") && !suWorks()) {
                    if (z3) {
                        break;
                    }
                    if (strStateName.equals("RUNNING")) {
                        update("Custard auto-root", "Rooting this boot...");
                        sleep(2000L);
                    } else {
                        String strAdbSerial = adbSerial(obj, getApplicationContext());
                        if ((strAdbSerial == null || strAdbSerial.length() == 0) && System.currentTimeMillis() - j3 > 12000) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            strAdbSerial = bootAutoConnect(obj, sharedPreferences);
                            j3 = jCurrentTimeMillis2;
                        }
                        if (strAdbSerial == null || strAdbSerial.length() == 0) {
                            j2 = jCurrentTimeMillis;
                            z2 = false;
                            update("Custard auto-root", "Waiting for headset ADB (pairing/Wi-Fi debugging)...");
                            sleep(4000L);
                        } else {
                            update("Custard auto-root", "Headset ADB up (" + strAdbSerial + ") · rooting this boot");
                            try {
                                obj2.getClass().getMethod("I", Context.class, Boolean.TYPE).invoke(obj2, getApplicationContext(), Boolean.TRUE);
                            } catch (Throwable th) {
                                update("Custard auto-root", "Root start error: " + th);
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis() + 360000;
                            while (this.running && System.currentTimeMillis() < jCurrentTimeMillis3) {
                                long j4 = jCurrentTimeMillis;
                                sleep(2000L);
                                String strStateName2 = stateName(obj2);
                                if (!strStateName2.equals("DONE") && !suWorks()) {
                                    if (strStateName2.equals("FAILED")) {
                                        String strStateMessage = stateMessage(obj2);
                                        StringBuilder sb = new StringBuilder("Needs a reboot before another root run: ");
                                        if (strStateMessage.length() > 70) {
                                            strStateMessage = strStateMessage.substring(0, 70);
                                        }
                                        sb.append(strStateMessage);
                                        update("Custard auto-root", sb.toString());
                                        sleep(2200L);
                                        finish();
                                        return;
                                    }
                                    jCurrentTimeMillis = j4;
                                }
                                update("Custard root active", "SukiSU superuser ready · wireless debugging kept on");
                                sleep(1500L);
                                finish();
                                return;
                            }
                            j2 = jCurrentTimeMillis;
                            z2 = false;
                            z3 = true;
                        }
                        jCurrentTimeMillis = j2;
                    }
                }
                update("Custard root active", "SukiSU superuser ready · wireless debugging kept on");
                sleep(1500L);
                finish();
                return;
            }
            update("Custard auto-root", "Gave up on this boot. Open Custard and tap ROOT.");
            sleep(2000L);
            finish();
        } catch (Throwable th2) {
            update("Custard auto-root", "Stopped: " + th2);
            sleep(2000L);
            finish();
        }
    }

    private void sleep(long j2) {
        try {
            Thread.sleep(j2);
        } catch (InterruptedException unused) {
        }
    }

    private void finish() {
        this.running = false;
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
