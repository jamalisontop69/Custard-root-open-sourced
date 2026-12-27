package t1ramisu.app.root;

import F.t;
import F1.j;
import L1.i;
import S0.h;
import W1.b;
import W1.d;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import konata.app.R;
import p053t1.m;

/* JADX INFO: loaded from: classes.dex */
public final class BootRootService extends Service {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile boolean f6927l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f6928h = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PowerManager.WakeLock f6929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6931k;

    public final String a(d dVar) throws InterruptedException {
        b bVar;
        Object objT;
        Object objT2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            boolean z2 = f6927l;
            bVar = b.a;
            if (!z2 || SystemClock.elapsedRealtime() - jElapsedRealtime >= 180000) {
                break;
            }
            try {
                objT2 = bVar.f(this);
            } catch (Throwable th) {
                objT2 = h.t(th);
            }
            String str = (String) (objT2 instanceof p050s1.h ? null : objT2);
            if (str != null) {
                return str;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                if (jElapsedRealtime2 - this.f6930j > 4000 && !g()) {
                    c(true);
                    this.f6930j = jElapsedRealtime2;
                    dVar.k("wireless debugging re-enabled");
                }
                if (jElapsedRealtime2 - this.f6931k > 15000 && g()) {
                    c(false);
                    Thread.sleep(400L);
                    c(true);
                    this.f6931k = jElapsedRealtime2;
                    dVar.k("wireless debugging toggled");
                }
            }
            Thread.sleep(1500L);
        }
        try {
            objT = bVar.f(this);
        } catch (Throwable th2) {
            objT = h.t(th2);
        }
        return (String) (objT instanceof p050s1.h ? null : objT);
    }

    public final Notification b(String str, String str2) {
        Notification notificationBuild = new Notification.Builder(this, "boot-root").setSmallIcon(R.drawable.ic_notification).setContentTitle(str).setContentText(str2).setOngoing(true).build();
        j.d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void c(boolean z2) {
        try {
            Settings.Global.putInt(getContentResolver(), "adb_wifi_enabled", z2 ? 1 : 0);
        } catch (Throwable th) {
            h.t(th);
        }
    }

    public final String d(int i2, String str, String str2) {
        Object objT;
        try {
            objT = b.a.l(this, str, str2, i2).f3205b;
        } catch (Throwable th) {
            objT = h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = "";
        }
        return (String) objT;
    }

    public final boolean e(String str) {
        Iterator it = m.a0("su", "/data/adb/ksu/bin/su", "/data/local/tmp/su", "/system/bin/su").iterator();
        while (it.hasNext()) {
            if (i.a0(d(20, str, ((String) it.next()) + " -c id 2>/dev/null"), "uid=0", false)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str, String str2) {
        try {
            Object systemService = getSystemService("notification");
            j.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify(42, b(str, str2));
        } catch (Throwable th) {
            h.t(th);
        }
    }

    public final boolean g() {
        Object objT;
        try {
            objT = Boolean.valueOf(Settings.Global.getInt(getContentResolver(), "adb_wifi_enabled", 0) == 1);
        } catch (Throwable th) {
            objT = h.t(th);
        }
        Object obj = Boolean.FALSE;
        if (objT instanceof p050s1.h) {
            objT = obj;
        }
        return ((Boolean) objT).booleanValue();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("notification");
        j.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("boot-root", "root on boot", 2));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        PowerManager.WakeLock wakeLock = this.f6929i;
        if (wakeLock != null && wakeLock.isHeld()) {
            try {
                PowerManager.WakeLock wakeLock2 = this.f6929i;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                }
            } catch (Throwable th) {
                h.t(th);
            }
        }
        this.f6928h.shutdown();
        f6927l = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        if (intent == null || !j.a(intent.getAction(), "t1ramisu.app.root.action.BOOT_RUN")) {
            stopSelf();
            return 2;
        }
        if (!S1.b.M(this).a) {
            stopSelf();
            return 2;
        }
        if (f6927l) {
            stopSelf();
            return 2;
        }
        f6927l = true;
        startForeground(42, b("root on boot", "preparing this boot's run"));
        try {
            Object systemService = getSystemService("power");
            j.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "tiramisu:boot");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire(1800000L);
            this.f6929i = wakeLockNewWakeLock;
        } catch (Throwable unused) {
        }
        this.f6928h.execute(new t(this, 2));
        return 2;
    }
}
