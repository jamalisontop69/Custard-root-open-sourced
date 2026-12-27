package p033m;

import E1.c;
import J.C0129k0;
import J.C0150v0;
import O0.a;
import S0.h;
import T.g;
import T.r;
import V.n;
import p039o.N;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public n0 f5535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5537w;

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return this.f5537w ? g2.V(i2) : g2.V(Integer.MAX_VALUE);
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        h.r(j3, this.f5537w ? N.f5872h : N.f5873i);
        P pE = g2.e(a.a(j3, 0, this.f5537w ? a.h(j3) : Integer.MAX_VALUE, 0, this.f5537w ? Integer.MAX_VALUE : a.g(j3), 5));
        int i2 = pE.f6274h;
        int iH = a.h(j3);
        if (i2 > iH) {
            i2 = iH;
        }
        int i3 = pE.f6275i;
        int iG = a.g(j3);
        if (i3 > iG) {
            i3 = iG;
        }
        int i4 = pE.f6275i - i3;
        int i5 = pE.f6274h - i2;
        if (!this.f5537w) {
            i4 = i5;
        }
        n0 n0Var = this.f5535u;
        C0129k0 c0129k0 = n0Var.f5522d;
        C0129k0 c0129k1 = n0Var.a;
        c0129k0.h(i4);
        g gVarC = r.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = r.d(gVarC);
        try {
            if (c0129k1.g() > i4) {
                c0129k1.h(i4);
            }
            r.f(gVarC, gVarD, cVarF);
            this.f5535u.f5520b.h(this.f5537w ? i3 : i2);
            return j2.x(i2, i3, u.f6912h, new C0150v0(i4, 1, this, pE));
        } catch (Throwable th) {
            r.f(gVarC, gVarD, cVarF);
            throw th;
        }
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return this.f5537w ? g2.f(i2) : g2.f(Integer.MAX_VALUE);
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return this.f5537w ? g2.s(Integer.MAX_VALUE) : g2.s(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return this.f5537w ? g2.R(Integer.MAX_VALUE) : g2.R(i2);
    }
}
