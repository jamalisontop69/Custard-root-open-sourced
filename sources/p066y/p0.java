package p066y;

import A.z;
import C0.J;
import J.C0114d;
import J.C0127j0;
import J.C0135n0;
import J.Z;
import K1.j;
import p003b0.d;
import p039o.N;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z f7754f = j.L(o0.f7736i, C0634e.f7641t);
    public final C0127j0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0127j0 f7755b = C0114d.K(0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f7756c = d.f4365e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7757d = J.f523b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f7758e;

    public p0(N n2, float f2) {
        this.a = C0114d.K(f2);
        this.f7758e = C0114d.M(n2, Z.f1892m);
    }

    public final float a() {
        return this.a.g();
    }

    public final void b(N n2, d dVar, int i2, int i3) {
        float f2;
        float f3 = i3 - i2;
        this.f7755b.h(f3);
        d dVar2 = this.f7756c;
        float f4 = dVar2.a;
        float f5 = dVar.a;
        C0127j0 c0127j0 = this.a;
        float f6 = dVar.f4366b;
        if (f5 != f4 || f6 != dVar2.f4366b) {
            boolean z2 = n2 == N.f5872h;
            if (z2) {
                f5 = f6;
            }
            float f7 = z2 ? dVar.f4368d : dVar.f4367c;
            float fG = c0127j0.g();
            float f8 = i2;
            float f9 = fG + f8;
            if (f7 <= f9 && (f5 >= fG || f7 - f5 <= f8)) {
                f2 = (f5 >= fG || f7 - f5 > f8) ? 0.0f : f5 - fG;
            } else {
                f2 = f7 - f9;
            }
            c0127j0.h(c0127j0.g() + f2);
            this.f7756c = dVar;
        }
        c0127j0.h(j.s(c0127j0.g(), 0.0f, f3));
    }
}
