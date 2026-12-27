package Z;

import K1.j;
import V.n;
import p006c0.C0310l;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.K;
import p046r0.P;
import p046r0.V;
import p052t0.F;
import p052t0.InterfaceC0543o;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements InterfaceC0550w, InterfaceC0543o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p016g0.b f3911u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3912v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public V.c f3913w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public K f3914x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0310l f3916z;

    public static boolean J0(long j2) {
        if (!p003b0.f.a(j2, 9205357640488583168L)) {
            float fB = p003b0.f.b(j2);
            if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K0(long j2) {
        if (!p003b0.f.a(j2, 9205357640488583168L)) {
            float fD = p003b0.f.d(j2);
            if (!Float.isInfinite(fD) && !Float.isNaN(fD)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I0() {
        return this.f3912v && this.f3911u.d() != 9205357640488583168L;
    }

    public final long L0(long j2) {
        boolean z2 = false;
        boolean z3 = O0.a.d(j2) && O0.a.c(j2);
        if (O0.a.f(j2) && O0.a.e(j2)) {
            z2 = true;
        }
        if ((!I0() && z3) || z2) {
            return O0.a.a(j2, O0.a.h(j2), 0, O0.a.g(j2), 0, 10);
        }
        long jD = this.f3911u.d();
        long jY = S1.b.y(p031l0.c.n(j2, K0(jD) ? Math.round(p003b0.f.d(jD)) : O0.a.j(j2)), p031l0.c.m(j2, J0(jD) ? Math.round(p003b0.f.b(jD)) : O0.a.i(j2)));
        if (I0()) {
            long jY2 = S1.b.y(!K0(this.f3911u.d()) ? p003b0.f.d(jY) : p003b0.f.d(this.f3911u.d()), !J0(this.f3911u.d()) ? p003b0.f.b(jY) : p003b0.f.b(this.f3911u.d()));
            jY = (p003b0.f.d(jY) == 0.0f || p003b0.f.b(jY) == 0.0f) ? 0L : V.i(jY2, this.f3914x.a(jY2, jY));
        }
        return O0.a.a(j2, p031l0.c.n(j2, Math.round(p003b0.f.d(jY))), 0, p031l0.c.m(j2, Math.round(p003b0.f.b(jY))), 0, 10);
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        if (!I0()) {
            return g2.V(i2);
        }
        long jL0 = L0(p031l0.c.b(i2, 0, 13));
        return Math.max(O0.a.i(jL0), g2.V(i2));
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        P pE = g2.e(L0(j3));
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new B.h(pE, 3));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        if (!I0()) {
            return g2.f(i2);
        }
        long jL0 = L0(p031l0.c.b(i2, 0, 13));
        return Math.max(O0.a.i(jL0), g2.f(i2));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        long jI;
        long jD = this.f3911u.d();
        long jY = S1.b.y(K0(jD) ? p003b0.f.d(jD) : p003b0.f.d(f2.f6678h.c()), J0(jD) ? p003b0.f.b(jD) : p003b0.f.b(f2.f6678h.c()));
        if (p003b0.f.d(f2.f6678h.c()) == 0.0f) {
            jI = 0;
        } else {
            p010e0.b bVar = f2.f6678h;
            if (p003b0.f.b(bVar.c()) == 0.0f) {
                jI = 0;
            } else {
                jI = V.i(jY, this.f3914x.a(jY, bVar.c()));
            }
        }
        long j2 = jI;
        V.c cVar = this.f3913w;
        long jD2 = j.d(Math.round(p003b0.f.d(j2)), Math.round(p003b0.f.b(j2)));
        p010e0.b bVar2 = f2.f6678h;
        long jA = cVar.a(jD2, j.d(Math.round(p003b0.f.d(bVar2.c())), Math.round(p003b0.f.b(bVar2.c()))), f2.getLayoutDirection());
        float f3 = (int) (jA >> 32);
        float f4 = (int) (jA & 4294967295L);
        ((A.F) f2.f6678h.f4586i.a).E(f3, f4);
        try {
            this.f3911u.c(f2, j2, this.f3915y, this.f3916z);
            ((A.F) f2.f6678h.f4586i.a).E(-f3, -f4);
            f2.a();
        } catch (Throwable th) {
            ((A.F) f2.f6678h.f4586i.a).E(-f3, -f4);
            throw th;
        }
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        if (!I0()) {
            return g2.s(i2);
        }
        long jL0 = L0(p031l0.c.b(0, i2, 7));
        return Math.max(O0.a.j(jL0), g2.s(i2));
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        if (!I0()) {
            return g2.R(i2);
        }
        long jL0 = L0(p031l0.c.b(0, i2, 7));
        return Math.max(O0.a.j(jL0), g2.R(i2));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f3911u + ", sizeToIntrinsics=" + this.f3912v + ", alignment=" + this.f3913w + ", alpha=" + this.f3915y + ", colorFilter=" + this.f3916z + ')';
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
