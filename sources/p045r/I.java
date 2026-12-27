package p045r;

import R0.f;
import V.n;
import p031l0.c;
import p046r0.G;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class I extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f6148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f6149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f6150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f6151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6152y;

    @Override // p052t0.InterfaceC0550w
    public final p046r0.I d(J j2, G g2, long j3) {
        int iQ = j2.q(this.f6150w) + j2.q(this.f6148u);
        int iQ2 = j2.q(this.f6151x) + j2.q(this.f6149v);
        P pE = g2.e(c.K(-iQ, -iQ2, j3));
        return j2.x(c.n(j3, pE.f6274h + iQ), c.m(j3, pE.f6275i + iQ2), u.f6912h, new f(this, pE, j2, 10));
    }
}
