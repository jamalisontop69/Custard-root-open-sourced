package p046r0;

import F1.j;
import H1.a;
import O0.h;
import S1.b;
import p003b0.c;
import p003b0.d;
import p052t0.N;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class F implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N f6268h;

    public F(N n2) {
        this.f6268h = n2;
    }

    @Override // p046r0.r
    public final long A(long j2) {
        return this.f6268h.f6749s.A(c.h(j2, a()));
    }

    @Override // p046r0.r
    public final long C(long j2) {
        return c.h(this.f6268h.f6749s.C(j2), a());
    }

    @Override // p046r0.r
    public final boolean M() {
        return this.f6268h.f6749s.Q0().f3055t;
    }

    @Override // p046r0.r
    public final void O(float[] fArr) {
        this.f6268h.f6749s.O(fArr);
    }

    @Override // p046r0.r
    public final r T() {
        N nO0;
        if (!M()) {
            b.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        Z z2 = ((Z) this.f6268h.f6749s.f6803s.D.f1998d).f6806v;
        if (z2 == null || (nO0 = z2.O0()) == null) {
            return null;
        }
        return nO0.f6752v;
    }

    public final long a() {
        N n2 = this.f6268h;
        N nH = V.h(n2);
        return c.g(c(nH.f6752v, 0L), n2.f6749s.Y0(nH.f6749s, 0L));
    }

    @Override // p046r0.r
    public final void b(r rVar, float[] fArr) {
        this.f6268h.f6749s.b(rVar, fArr);
    }

    public final long c(r rVar, long j2) {
        boolean z2 = rVar instanceof F;
        N n2 = this.f6268h;
        if (!z2) {
            N nH = V.h(n2);
            long jC = c(nH.f6752v, j2);
            Z z3 = nH.f6749s;
            z3.getClass();
            return c.h(jC, z3.Y0(rVar, 0L));
        }
        N n3 = ((F) rVar).f6268h;
        n3.f6749s.Z0();
        N nO0 = n2.f6749s.M0(n3.f6749s).O0();
        if (nO0 != null) {
            long jB = h.b(h.c(n3.H0(nO0, false), a.N(j2)), n2.H0(nO0, false));
            return b.v((int) (jB >> 32), (int) (jB & 4294967295L));
        }
        N nH2 = V.h(n3);
        long jC2 = h.c(h.c(n3.H0(nH2, false), nH2.f6750t), a.N(j2));
        N nH3 = V.h(n2);
        long jB2 = h.b(jC2, h.c(n2.H0(nH3, false), nH3.f6750t));
        long jV = b.v((int) (jB2 >> 32), (int) (jB2 & 4294967295L));
        Z z4 = nH3.f6749s.f6806v;
        j.b(z4);
        Z z5 = nH2.f6749s.f6806v;
        j.b(z5);
        return z4.Y0(z5, jV);
    }

    @Override // p046r0.r
    public final d d(r rVar, boolean z2) {
        return this.f6268h.f6749s.d(rVar, z2);
    }

    @Override // p046r0.r
    public final long i() {
        N n2 = this.f6268h;
        return K1.j.d(n2.f6274h, n2.f6275i);
    }

    @Override // p046r0.r
    public final long m(long j2) {
        return this.f6268h.f6749s.m(c.h(j2, a()));
    }

    @Override // p046r0.r
    public final long o(long j2) {
        return c.h(this.f6268h.f6749s.o(j2), a());
    }

    @Override // p046r0.r
    public final long z(r rVar, long j2) {
        return c(rVar, j2);
    }
}
