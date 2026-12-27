package p045r;

import B.h;
import O0.a;
import O0.e;
import V.n;
import p031l0.c;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class T extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f6166u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f6167v;

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        int iV = g2.V(i2);
        int iQ = !e.a(this.f6167v, Float.NaN) ? interfaceC0517o.q(this.f6167v) : 0;
        return iV < iQ ? iQ : iV;
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        int iJ;
        int i2 = 0;
        if (e.a(this.f6166u, Float.NaN) || a.j(j3) != 0) {
            iJ = a.j(j3);
        } else {
            iJ = j2.q(this.f6166u);
            int iH = a.h(j3);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = a.h(j3);
        if (e.a(this.f6167v, Float.NaN) || a.i(j3) != 0) {
            i2 = a.i(j3);
        } else {
            int iQ = j2.q(this.f6167v);
            int iG = a.g(j3);
            if (iQ > iG) {
                iQ = iG;
            }
            if (iQ >= 0) {
                i2 = iQ;
            }
        }
        P pE = g2.e(c.a(iJ, iH2, i2, a.g(j3)));
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new h(pE, 9));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        int iF = g2.f(i2);
        int iQ = !e.a(this.f6167v, Float.NaN) ? interfaceC0517o.q(this.f6167v) : 0;
        return iF < iQ ? iQ : iF;
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        int iS = g2.s(i2);
        int iQ = !e.a(this.f6166u, Float.NaN) ? interfaceC0517o.q(this.f6166u) : 0;
        return iS < iQ ? iQ : iS;
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        int iR = g2.R(i2);
        int iQ = !e.a(this.f6166u, Float.NaN) ? interfaceC0517o.q(this.f6166u) : 0;
        return iR < iQ ? iQ : iR;
    }
}
