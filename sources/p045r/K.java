package p045r;

import R0.f;
import V.n;
import p031l0.c;
import p046r0.G;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class K extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public J f6156u;

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        float f2 = 0;
        if (Float.compare(this.f6156u.a(j2.getLayoutDirection()), f2) < 0 || Float.compare(this.f6156u.f6153b, f2) < 0 || Float.compare(this.f6156u.b(j2.getLayoutDirection()), f2) < 0 || Float.compare(this.f6156u.f6155d, f2) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int iQ = j2.q(this.f6156u.b(j2.getLayoutDirection())) + j2.q(this.f6156u.a(j2.getLayoutDirection()));
        int iQ2 = j2.q(this.f6156u.f6155d) + j2.q(this.f6156u.f6153b);
        P pE = g2.e(c.K(-iQ, -iQ2, j3));
        return j2.x(c.n(j3, pE.f6274h + iQ), c.m(j3, pE.f6275i + iQ2), u.f6912h, new f(pE, j2, this, 11));
    }
}
