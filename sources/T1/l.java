package T1;

import R1.u;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f2988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f2989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f2990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f2991h;

    static {
        String property;
        int i2 = u.a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        a = property;
        f2985b = R1.a.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = u.a;
        if (i3 < 2) {
            i3 = 2;
        }
        f2986c = R1.a.j("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
        f2987d = R1.a.j("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f2988e = TimeUnit.SECONDS.toNanos(R1.a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f2989f = g.a;
        f2990g = new j(0);
        f2991h = new j(1);
    }
}
