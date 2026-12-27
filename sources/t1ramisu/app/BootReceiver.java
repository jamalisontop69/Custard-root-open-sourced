package t1ramisu.app;

import F1.j;
import L1.i;
import L1.p;
import S0.h;
import S1.b;
import V1.H;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import t1ramisu.app.root.BootRootService;

/* JADX INFO: loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        j.e(context, "context");
        j.e(intent, "intent");
        if (j.a(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            H hM = b.M(context);
            if (hM.a) {
                File file = new File(context.getFilesDir(), "run-pending");
                File file2 = new File(context.getFilesDir(), "run-start");
                long jLongValue = 0;
                if (file2.exists()) {
                    String string = i.r0(K1.j.P(file2)).toString();
                    j.e(string, "<this>");
                    Long lZ = p.Z(string, 10);
                    if (lZ != null) {
                        jLongValue = lZ.longValue();
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zExists = file.exists();
                int i2 = hM.f3079e;
                if (zExists || (1 <= jLongValue && jLongValue <= jCurrentTimeMillis - 90000)) {
                    file.delete();
                    file2.delete();
                    H hA = H.a(hM, false, false, false, false, i2 + 1, null, false, 239);
                    if (hA.f3079e >= 3) {
                        hA = H.a(hA, false, false, false, false, 0, null, false, 238);
                    }
                    hA.b(context);
                    if (hA.f3079e >= 2 && !hA.a) {
                        return;
                    }
                } else if (i2 != 0) {
                    H.a(hM, false, false, false, false, 0, null, false, 239).b(context);
                }
                try {
                    try {
                        Intent action = new Intent(context, (Class<?>) BootRootService.class).setAction("t1ramisu.app.root.action.BOOT_RUN");
                        j.d(action, "setAction(...)");
                        context.startForegroundService(action);
                    } catch (Throwable unused) {
                        context.startService(new Intent(context, (Class<?>) BootRootService.class).setAction("t1ramisu.app.root.action.BOOT_RUN"));
                    }
                } catch (Throwable th) {
                    h.t(th);
                }
            }
        }
    }
}
