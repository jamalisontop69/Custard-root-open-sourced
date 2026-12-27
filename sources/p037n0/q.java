package p037n0;

import p003b0.c;
import p003b0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final C0423a a = new C0423a(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f5715b;

    static {
        new C0423a(1007);
        new C0423a(1008);
        new C0423a(1002);
        f5715b = new StackTraceElement[0];
    }

    public static final boolean a(s sVar) {
        return !sVar.f5722h && sVar.f5718d;
    }

    public static final boolean b(s sVar) {
        return (sVar.b() || !sVar.f5722h || sVar.f5718d) ? false : true;
    }

    public static final boolean c(s sVar) {
        return sVar.f5722h && !sVar.f5718d;
    }

    public static final boolean d(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean e(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean f(s sVar, long j2) {
        long j3 = sVar.f5717c;
        float fD = c.d(j3);
        float fE = c.e(j3);
        return fD < 0.0f || fD > ((float) ((int) (j2 >> 32))) || fE < 0.0f || fE > ((float) ((int) (j2 & 4294967295L)));
    }

    public static final boolean g(s sVar, long j2, long j3) {
        if (!e(sVar.f5723i, 1)) {
            return f(sVar, j2);
        }
        long j4 = sVar.f5717c;
        float fD = c.d(j4);
        float fE = c.e(j4);
        return fD < (-f.d(j3)) || fD > f.d(j3) + ((float) ((int) (j2 >> 32))) || fE < (-f.b(j3)) || fE > f.b(j3) + ((float) ((int) (j2 & 4294967295L)));
    }

    public static final long h(s sVar, boolean z2) {
        long jG = c.g(sVar.f5717c, sVar.f5721g);
        if (z2 || !sVar.b()) {
            return jG;
        }
        return 0L;
    }
}
