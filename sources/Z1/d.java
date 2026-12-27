package Z1;

import F1.j;
import J.C0114d;
import J.C0127j0;
import J.C0135n0;
import J.Z;
import L1.i;
import L1.p;
import S0.h;
import V1.M;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import p053t1.n;
import t1ramisu.app.update.UpdateReceiver;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final C0135n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0127j0 f3931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0135n0 f3932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0135n0 f3933d;

    static {
        c cVar = c.f3923h;
        Z z2 = Z.f1892m;
        a = C0114d.M(cVar, z2);
        f3931b = C0114d.K(0.0f);
        f3932c = C0114d.M("", z2);
        f3933d = C0114d.M(null, z2);
    }

    public static void a(Context context, E1.c cVar) {
        j.e(context, "context");
        j.e(cVar, "onDone");
        a.setValue(c.f3924i);
        f("Checking GitHub releases");
        new Thread(new M(cVar, 4, context)).start();
    }

    public static String b(Context context) {
        Object objT;
        j.e(context, "context");
        try {
            objT = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (objT == null) {
                objT = "0";
            }
        } catch (Throwable th) {
            objT = h.t(th);
        }
        return (String) (objT instanceof p050s1.h ? "0" : objT);
    }

    public static void c(Context context) {
        j.e(context, "context");
        b bVar = (b) f3933d.getValue();
        if (bVar == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        a.setValue(c.f3927l);
        f3931b.h(0.0f);
        f("Downloading " + bVar.f3920b);
        new Thread(new a(applicationContext, bVar, 1)).start();
    }

    public static void d(Context context, File file) {
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        j.d(packageInstaller, "getPackageInstaller(...)");
        int iCreateSession = packageInstaller.createSession(new PackageInstaller.SessionParams(1));
        PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
        j.d(sessionOpenSession, "openSession(...)");
        try {
            OutputStream outputStreamOpenWrite = sessionOpenSession.openWrite("tiramisu", 0L, file.length());
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    j.b(outputStreamOpenWrite);
                    p031l0.c.o(fileInputStream, outputStreamOpenWrite);
                    H1.a.n(fileInputStream, null);
                    sessionOpenSession.fsync(outputStreamOpenWrite);
                    H1.a.n(outputStreamOpenWrite, null);
                    Intent action = new Intent(context, (Class<?>) UpdateReceiver.class).setAction("t1ramisu.app.UPDATE_STATUS");
                    j.d(action, "setAction(...)");
                    sessionOpenSession.commit(PendingIntent.getBroadcast(context, iCreateSession, action, 167772160).getIntentSender());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        H1.a.n(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    H1.a.n(outputStreamOpenWrite, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            sessionOpenSession.abandon();
            a.setValue(c.f3929n);
            String message = e2.getMessage();
            if (message == null) {
                message = "Install failed";
            }
            f(message);
        }
    }

    public static final ArrayList e(String str) {
        List<String> listN0 = i.n0(0, str, String.valueOf(new char[]{'.'}[0]), false);
        ArrayList arrayList = new ArrayList(n.d0(listN0));
        for (String str2 : listN0) {
            StringBuilder sb = new StringBuilder();
            int length = str2.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str2.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            j.d(string, "toString(...)");
            Integer numY = p.Y(string);
            arrayList.add(Integer.valueOf(numY != null ? numY.intValue() : 0));
        }
        return arrayList;
    }

    public static void f(String str) {
        j.e(str, "<set-?>");
        f3932c.setValue(str);
    }
}
