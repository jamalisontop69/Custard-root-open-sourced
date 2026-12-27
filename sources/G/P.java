package G;

import p052t0.AbstractC0534f;
import p052t0.InterfaceC0539k;
import p052t0.InterfaceC0550w;

/* JADX INFO: loaded from: classes.dex */
public final class P extends V.n implements InterfaceC0539k, InterfaceC0550w {
    @Override // p052t0.InterfaceC0550w
    public final p046r0.I d(p046r0.J j2, p046r0.G g2, long j3) {
        float f2 = 0;
        float fP = K1.j.p(((O0.e) AbstractC0534f.i(this, M.a)).f2383h, f2);
        p046r0.P pE = g2.e(j3);
        boolean z2 = this.f3055t && (Float.isNaN(fP) ^ true) && Float.compare(fP, f2) > 0;
        int iQ = true ^ Float.isNaN(fP) ? j2.q(fP) : 0;
        int iMax = z2 ? Math.max(pE.f6274h, iQ) : pE.f6274h;
        int iMax2 = z2 ? Math.max(pE.f6275i, iQ) : pE.f6275i;
        return j2.x(iMax, iMax2, p053t1.u.f6912h, new O(iMax, pE, iMax2));
    }
}
