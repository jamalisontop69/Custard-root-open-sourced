package G;

import p006c0.C0316s;

/* JADX INFO: renamed from: G.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0090p {
    public static final p045r.J a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p045r.J f1216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f1218d;

    static {
        float f2 = 24;
        float f3 = 8;
        a = new p045r.J(f2, f3, f2, f3);
        float f4 = 16;
        androidx.compose.foundation.layout.c.b(f4, f3, f2, f3);
        float f5 = 12;
        f1216b = new p045r.J(f5, f3, f5, f3);
        androidx.compose.foundation.layout.c.b(f5, f3, f4, f3);
        f1217c = 58;
        f1218d = 40;
        float f6 = I.f.a;
    }

    public static C0089o a(long j2, long j3, long j4, long j5, J.r rVar, int i2) {
        long j6 = (i2 & 4) != 0 ? C0316s.f4449g : j4;
        long j7 = (i2 & 8) != 0 ? C0316s.f4449g : j5;
        C0089o c0089oB = b((C0096w) rVar.l(AbstractC0098y.a));
        long j8 = j2 != 16 ? j2 : c0089oB.a;
        long j9 = j3 != 16 ? j3 : c0089oB.f1212b;
        if (j6 == 16) {
            j6 = c0089oB.f1213c;
        }
        if (j7 == 16) {
            j7 = c0089oB.f1214d;
        }
        return new C0089o(j8, j9, j6, j7);
    }

    public static C0089o b(C0096w c0096w) {
        C0089o c0089o = c0096w.f1273K;
        if (c0089o != null) {
            return c0089o;
        }
        float f2 = I.f.a;
        C0089o c0089o2 = new C0089o(AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, I.f.f1509h), C0316s.b(0.12f, AbstractC0098y.b(c0096w, I.f.f1504c)), C0316s.b(0.38f, AbstractC0098y.b(c0096w, I.f.f1506e)));
        c0096w.f1273K = c0089o2;
        return c0089o2;
    }
}
