package p052t0;

import E1.c;
import K1.j;
import O0.h;
import O0.k;
import java.util.LinkedHashMap;
import p046r0.F;
import p046r0.G;
import p046r0.I;
import p046r0.r;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends M implements G {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Z f6749s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinkedHashMap f6751u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public I f6753w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6750t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final F f6752v = new F(this);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinkedHashMap f6754x = new LinkedHashMap();

    public N(Z z2) {
        this.f6749s = z2;
    }

    public static final void E0(N n2, I i2) {
        m mVar;
        LinkedHashMap linkedHashMap;
        if (i2 != null) {
            n2.getClass();
            n2.e0(j.d(i2.d(), i2.e()));
            mVar = m.a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            n2.e0(0L);
        }
        if (!F1.j.a(n2.f6753w, i2) && i2 != null && ((((linkedHashMap = n2.f6751u) != null && !linkedHashMap.isEmpty()) || (!i2.a().isEmpty())) && !F1.j.a(i2.a(), n2.f6751u))) {
            I i3 = n2.f6749s.f6803s.E.f6740s;
            F1.j.b(i3);
            i3.f6696x.g();
            LinkedHashMap linkedHashMap2 = n2.f6751u;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                n2.f6751u = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i2.a());
        }
        n2.f6753w = i2;
    }

    @Override // p052t0.M
    public final M A0() {
        Z z2 = this.f6749s.f6806v;
        if (z2 != null) {
            return z2.O0();
        }
        return null;
    }

    @Override // p052t0.M
    public final long B0() {
        return this.f6750t;
    }

    @Override // p052t0.M
    public final void D0() {
        c0(this.f6750t, 0.0f, null);
    }

    @Override // O0.b
    public final float E() {
        return this.f6749s.E();
    }

    public void F0() {
        z0().c();
    }

    public final void G0(long j2) {
        if (!h.a(this.f6750t, j2)) {
            this.f6750t = j2;
            Z z2 = this.f6749s;
            I i2 = z2.f6803s.E.f6740s;
            if (i2 != null) {
                i2.m0();
            }
            M.C0(z2);
        }
        if (this.f6746o) {
            return;
        }
        k0(new j0(z0(), this));
    }

    public final long H0(N n2, boolean z2) {
        long jC = 0;
        while (!this.equals(n2)) {
            if (!this.f6744m || !z2) {
                jC = h.c(jC, this.f6750t);
            }
            Z z3 = this.f6749s.f6806v;
            F1.j.b(z3);
            this = z3.O0();
            F1.j.b(this);
        }
        return jC;
    }

    @Override // p046r0.P, p046r0.G
    public final Object N() {
        return this.f6749s.N();
    }

    @Override // p052t0.M, p046r0.InterfaceC0517o
    public final boolean Y() {
        return true;
    }

    @Override // p046r0.P
    public final void c0(long j2, float f2, c cVar) {
        G0(j2);
        if (this.f6745n) {
            return;
        }
        F0();
    }

    @Override // O0.b
    public final float g() {
        return this.f6749s.g();
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6749s.f6803s.f6668z;
    }

    @Override // p052t0.M
    public final M q0() {
        Z z2 = this.f6749s.f6805u;
        if (z2 != null) {
            return z2.O0();
        }
        return null;
    }

    @Override // p052t0.M
    public final r w0() {
        return this.f6752v;
    }

    @Override // p052t0.M
    public final boolean x0() {
        return this.f6753w != null;
    }

    @Override // p052t0.M
    public final D y0() {
        return this.f6749s.f6803s;
    }

    @Override // p052t0.M
    public final I z0() {
        I i2 = this.f6753w;
        if (i2 != null) {
            return i2;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }
}
