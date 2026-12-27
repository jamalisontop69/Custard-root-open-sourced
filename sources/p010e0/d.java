package p010e0;

import I0.n;
import O0.b;
import O0.k;
import p003b0.c;
import p003b0.f;
import p006c0.AbstractC0313o;
import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.G;

/* JADX INFO: loaded from: classes.dex */
public interface d extends b {
    static void G(d dVar, C0304f c0304f, long j2, long j3, long j4, float f2, C0310l c0310l, int i2, int i3) {
        dVar.u(c0304f, (i3 & 2) != 0 ? 0L : j2, j3, 0L, (i3 & 16) != 0 ? j3 : j4, (i3 & 32) != 0 ? 1.0f : f2, g.a, c0310l, 3, (i3 & 512) != 0 ? 1 : i2);
    }

    static /* synthetic */ void j0(d dVar, long j2, long j3, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? 0L : j3;
        dVar.r0(j2, j5, (i2 & 4) != 0 ? p0(dVar.c(), j5) : j4, 1.0f, g.a, null, (i2 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void n(d dVar, G g2, AbstractC0313o abstractC0313o, float f2, h hVar, int i2) {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        e eVar = hVar;
        if ((i2 & 8) != 0) {
            eVar = g.a;
        }
        dVar.U(g2, abstractC0313o, f3, eVar, null, (i2 & 32) != 0 ? 3 : 0);
    }

    static void n0(d dVar, AbstractC0313o abstractC0313o, long j2, long j3, long j4, e eVar, int i2) {
        long j5 = (i2 & 2) != 0 ? 0L : j2;
        dVar.J(abstractC0313o, j5, (i2 & 4) != 0 ? p0(dVar.c(), j5) : j3, j4, 1.0f, (i2 & 32) != 0 ? g.a : eVar, null, 3);
    }

    static long p0(long j2, long j3) {
        return S1.b.y(f.d(j2) - c.d(j3), f.b(j2) - c.e(j3));
    }

    static /* synthetic */ void s0(d dVar, AbstractC0313o abstractC0313o, long j2, long j3, float f2, e eVar, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        dVar.I(abstractC0313o, j4, (i2 & 4) != 0 ? p0(dVar.c(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? g.a : eVar, null, 3);
    }

    n B();

    void I(AbstractC0313o abstractC0313o, long j2, long j3, float f2, e eVar, C0310l c0310l, int i2);

    void J(AbstractC0313o abstractC0313o, long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2);

    void K(long j2, long j3, long j4, float f2, int i2, float f3, C0310l c0310l, int i3);

    default long P() {
        return S1.b.G(B().h());
    }

    void S(long j2, float f2, long j3, float f3, e eVar, C0310l c0310l, int i2);

    void U(G g2, AbstractC0313o abstractC0313o, float f2, e eVar, C0310l c0310l, int i2);

    default long c() {
        return B().h();
    }

    k getLayoutDirection();

    void p(G g2, long j2, float f2, e eVar, C0310l c0310l, int i2);

    void r0(long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2);

    void u(C0304f c0304f, long j2, long j3, long j4, long j5, float f2, e eVar, C0310l c0310l, int i2, int i3);

    void u0(long j2, float f2, float f3, long j3, long j4, float f4, e eVar, C0310l c0310l, int i2);

    void v0(long j2, long j3, long j4, long j5, e eVar, float f2, C0310l c0310l, int i2);

    void y(C0304f c0304f, long j2, float f2, e eVar, C0310l c0310l, int i2);
}
