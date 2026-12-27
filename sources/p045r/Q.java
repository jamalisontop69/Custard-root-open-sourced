package p045r;

import B.h;
import O0.a;
import O0.b;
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
public final class Q extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f6160u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f6161v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f6162w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f6163x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6164y;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long I0(b bVar) {
        int iQ;
        int iQ2;
        int iQ3;
        int i2 = 0;
        if (e.a(this.f6162w, Float.NaN)) {
            iQ = Integer.MAX_VALUE;
        } else {
            iQ = bVar.q(this.f6162w);
            if (iQ < 0) {
                iQ = 0;
            }
        }
        if (e.a(this.f6163x, Float.NaN)) {
            iQ2 = Integer.MAX_VALUE;
        } else {
            iQ2 = bVar.q(this.f6163x);
            if (iQ2 < 0) {
                iQ2 = 0;
            }
        }
        if (e.a(this.f6160u, Float.NaN)) {
            iQ3 = 0;
        } else {
            iQ3 = bVar.q(this.f6160u);
            if (iQ3 > iQ) {
                iQ3 = iQ;
            }
            if (iQ3 < 0) {
                iQ3 = 0;
            }
            if (iQ3 == Integer.MAX_VALUE) {
                iQ3 = 0;
            }
        }
        if (!e.a(this.f6161v, Float.NaN)) {
            int iQ4 = bVar.q(this.f6161v);
            if (iQ4 > iQ2) {
                iQ4 = iQ2;
            }
            if (iQ4 < 0) {
                iQ4 = 0;
            }
            if (iQ4 != Integer.MAX_VALUE) {
                i2 = iQ4;
            }
        }
        return c.a(iQ3, iQ, i2, iQ2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        long jI0 = I0(interfaceC0517o);
        return a.e(jI0) ? a.g(jI0) : c.m(jI0, g2.V(i2));
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        int iJ;
        int iH;
        int i2;
        int iG;
        long jA;
        long jI0 = I0(j2);
        if (this.f6164y) {
            jA = c.l(j3, jI0);
        } else {
            if (e.a(this.f6160u, Float.NaN)) {
                iJ = a.j(j3);
                int iH2 = a.h(jI0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = a.j(jI0);
            }
            if (e.a(this.f6162w, Float.NaN)) {
                iH = a.h(j3);
                int iJ2 = a.j(jI0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = a.h(jI0);
            }
            if (e.a(this.f6161v, Float.NaN)) {
                i2 = a.i(j3);
                int iG2 = a.g(jI0);
                if (i2 > iG2) {
                    i2 = iG2;
                }
            } else {
                i2 = a.i(jI0);
            }
            if (e.a(this.f6163x, Float.NaN)) {
                iG = a.g(j3);
                int i3 = a.i(jI0);
                if (iG < i3) {
                    iG = i3;
                }
            } else {
                iG = a.g(jI0);
            }
            jA = c.a(iJ, iH, i2, iG);
        }
        P pE = g2.e(jA);
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new h(pE, 8));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        long jI0 = I0(interfaceC0517o);
        return a.e(jI0) ? a.g(jI0) : c.m(jI0, g2.f(i2));
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        long jI0 = I0(interfaceC0517o);
        return a.f(jI0) ? a.h(jI0) : c.n(jI0, g2.s(i2));
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        long jI0 = I0(interfaceC0517o);
        return a.f(jI0) ? a.h(jI0) : c.n(jI0, g2.R(i2));
    }
}
