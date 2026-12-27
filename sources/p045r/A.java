package p045r;

import B.h;
import K1.j;
import O0.a;
import V.n;
import p031l0.c;
import p046r0.G;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class A extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6126u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f6127v;

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        int iJ;
        int iH;
        int i2;
        int iG;
        if (!a.d(j3) || this.f6126u == 1) {
            iJ = a.j(j3);
            iH = a.h(j3);
        } else {
            iJ = j.t(Math.round(a.h(j3) * this.f6127v), a.j(j3), a.h(j3));
            iH = iJ;
        }
        if (!a.c(j3) || this.f6126u == 2) {
            i2 = a.i(j3);
            iG = a.g(j3);
        } else {
            i2 = j.t(Math.round(a.g(j3) * this.f6127v), a.i(j3), a.g(j3));
            iG = i2;
        }
        P pE = g2.e(c.a(iJ, iH, i2, iG));
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new h(pE, 6));
    }
}
