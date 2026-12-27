package p006c0;

import C.C0034x;
import E1.c;
import V.n;
import p046r0.G;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: renamed from: c0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0312n extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f4442u;

    public C0312n(c cVar) {
        this.f4442u = cVar;
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        P pE = g2.e(j3);
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new C0034x(pE, 15, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f4442u + ')';
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
