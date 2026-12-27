package p045r;

import B.h;
import O0.a;
import V.n;
import p031l0.c;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6145v;

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.V(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, p046r0.G g2, long j3) {
        int iS = this.f6144u == 1 ? g2.s(a.g(j3)) : g2.R(a.g(j3));
        if (iS < 0) {
            iS = 0;
        }
        if (iS >= 0) {
            long jP = c.p(iS, iS, 0, Integer.MAX_VALUE);
            if (this.f6145v) {
                jP = c.l(j3, jP);
            }
            P pE = g2.e(jP);
            return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new h(pE, 7));
        }
        c.R("width(" + iS + ") must be >= 0");
        throw null;
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.f(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return this.f6144u == 1 ? g2.s(i2) : g2.R(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return this.f6144u == 1 ? g2.s(i2) : g2.R(i2);
    }
}
