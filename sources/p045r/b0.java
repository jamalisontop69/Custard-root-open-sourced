package p045r;

import E1.e;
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
public final class b0 extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6198u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6199v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f6200w;

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        P pE = g2.e(c.a(this.f6198u != 1 ? 0 : a.j(j3), (this.f6198u == 1 || !this.f6199v) ? a.h(j3) : Integer.MAX_VALUE, this.f6198u == 2 ? a.i(j3) : 0, (this.f6198u == 2 || !this.f6199v) ? a.g(j3) : Integer.MAX_VALUE));
        int iT = j.t(pE.f6274h, a.j(j3), a.h(j3));
        int iT2 = j.t(pE.f6275i, a.i(j3), a.g(j3));
        return j2.x(iT, iT2, u.f6912h, new a0(this, iT, pE, iT2, j2));
    }
}
