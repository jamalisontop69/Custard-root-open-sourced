package p027k;

import C.C0034x;
import J.InterfaceC0119f0;
import J.W0;
import K1.j;
import p030l.e0;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.InterfaceC0521t;
import p046r0.J;
import p046r0.P;
import p053t1.u;

/* JADX INFO: renamed from: k.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0369o implements InterfaceC0521t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f5072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W0 f5073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0370p f5074d;

    public C0369o(C0370p c0370p, e0 e0Var, InterfaceC0119f0 interfaceC0119f0) {
        this.f5074d = c0370p;
        this.f5072b = e0Var;
        this.f5073c = interfaceC0119f0;
    }

    @Override // p046r0.InterfaceC0521t
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return g2.V(i2);
    }

    @Override // p046r0.InterfaceC0521t
    public final I d(J j2, G g2, long j3) {
        P pE = g2.e(j3);
        C0370p c0370p = this.f5074d;
        long jD = j2.Y() ? j.d(pE.f6274h, pE.f6275i) : ((O0.j) this.f5072b.a(new C0034x(c0370p, 18, this), new A.I(c0370p, 16)).getValue()).a;
        return j2.x((int) (jD >> 32), (int) (4294967295L & jD), u.f6912h, new C0368n(c0370p, pE, jD));
    }

    @Override // p046r0.InterfaceC0521t
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return g2.f(i2);
    }

    @Override // p046r0.InterfaceC0521t
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return g2.s(i2);
    }

    @Override // p046r0.InterfaceC0521t
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return g2.R(i2);
    }
}
