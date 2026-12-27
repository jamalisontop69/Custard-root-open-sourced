package p038n1;

import H0.a;
import T0.g;
import T0.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f5775b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f5776c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? i.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static a b() {
        a aVar = new a(26, false);
        f5776c = aVar;
        h hVar = a;
        hVar.getClass();
        if (g.f2949f.o(hVar, null, aVar)) {
            g.b(hVar);
        }
        return f5776c;
    }

    public static void c(Context context, boolean z2) {
        j jVarA;
        int i2;
        if (z2 || f5776c == null) {
            synchronized (f5775b) {
                if (!z2) {
                    try {
                        if (f5776c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (Build.VERSION.SDK_INT == 30) {
                    b();
                    return;
                }
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                int i3 = 0;
                boolean z3 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z4 = file2.exists() && length2 > 0;
                try {
                    long jA = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            jVarA = j.a(file3);
                        } catch (IOException unused) {
                            b();
                            return;
                        }
                    } else {
                        jVarA = null;
                    }
                    if (jVarA != null && jVarA.f5773c == jA && (i2 = jVarA.f5772b) != 2) {
                        i3 = i2;
                    } else if (z3) {
                        i3 = 1;
                    } else if (z4) {
                        i3 = 2;
                    }
                    if (z2 && z4 && i3 != 1) {
                        i3 = 2;
                    }
                    j jVar = new j(1, (jVarA == null || jVarA.f5772b != 2 || i3 != 1 || length >= jVarA.f5774d) ? i3 : 3, jA, length2);
                    if (jVarA == null || !jVarA.equals(jVar)) {
                        try {
                            jVar.b(file3);
                        } catch (IOException unused2) {
                        }
                    }
                    b();
                } catch (PackageManager.NameNotFoundException unused3) {
                    b();
                }
            }
        }
    }
}
