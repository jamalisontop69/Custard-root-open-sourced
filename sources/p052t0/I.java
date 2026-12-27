package p052t0;

import E1.c;
import F1.j;
import J.C0140q;
import K0.e;
import L.d;
import O0.a;
import O0.h;
import p013f0.b;
import p030l.AbstractC0382j;
import p046r0.G;
import p046r0.P;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class I extends P implements G, InterfaceC0529a, S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6683A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Object f6685C;
    public boolean D;
    public final /* synthetic */ K E;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6686m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f6691s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f6693u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b f6694v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6695w;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6687n = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6688o = Integer.MAX_VALUE;
    public int p = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6692t = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final E f6696x = new E(this, 1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f6697y = new d(new I[16]);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6698z = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f6684B = true;

    public I(K k2) {
        this.E = k2;
        this.f6685C = k2.f6739r.f6721x;
    }

    @Override // p052t0.InterfaceC0529a
    public final C0547t F() {
        return (C0547t) this.E.a.D.f1997c;
    }

    @Override // p052t0.InterfaceC0529a
    public final void L() {
        D.Q(this.E.a, false, 7);
    }

    @Override // p046r0.P, p046r0.G
    public final Object N() {
        return this.f6685C;
    }

    @Override // p046r0.G
    public final int R(int i2) {
        q0();
        N nO0 = this.E.a().O0();
        j.b(nO0);
        return nO0.R(i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        q0();
        N nO0 = this.E.a().O0();
        j.b(nO0);
        return nO0.V(i2);
    }

    @Override // p052t0.InterfaceC0529a
    public final E a() {
        return this.f6696x;
    }

    @Override // p046r0.P
    public final void c0(long j2, float f2, c cVar) {
        x0(j2, cVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // p046r0.G
    public final P e(long j2) {
        K k2 = this.E;
        D dT = k2.a.t();
        int i2 = dT != null ? dT.E.f6725c : 0;
        int i3 = 2;
        D d2 = k2.a;
        if (i2 == 2) {
            k2.f6724b = false;
        } else {
            D dT2 = d2.t();
            if ((dT2 != null ? dT2.E.f6725c : 0) == 4) {
                k2.f6724b = false;
            }
        }
        D dT3 = d2.t();
        if (dT3 == null) {
            this.p = 3;
        } else {
            if (this.p != 3 && !d2.f6639C) {
                S1.b.Y("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            K k3 = dT3.E;
            int iC = AbstractC0382j.c(k3.f6725c);
            if (iC == 0 || iC == 1) {
                i3 = 1;
            } else if (iC != 2 && iC != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(B.j.s(k3.f6725c)));
            }
            this.p = i3;
        }
        if (d2.f6649O == 3) {
            d2.f();
        }
        y0(j2);
        return this;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        q0();
        N nO0 = this.E.a().O0();
        j.b(nO0);
        return nO0.f(i2);
    }

    @Override // p052t0.S
    public final void h(boolean z2) {
        N nO0;
        K k2 = this.E;
        N nO1 = k2.a().O0();
        if (Boolean.valueOf(z2).equals(nO1 != null ? Boolean.valueOf(nO1.f6744m) : null) || (nO0 = k2.a().O0()) == null) {
            return;
        }
        nO0.f6744m = z2;
    }

    public final void i0() {
        boolean z2 = this.f6695w;
        this.f6695w = true;
        K k2 = this.E;
        if (!z2 && k2.f6729g) {
            D.Q(k2.a, true, 6);
        }
        d dVarW = k2.a.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d2 = (D) objArr[i3];
                I i4 = d2.E.f6740s;
                if (i4 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.".toString());
                }
                if (i4.f6688o != Integer.MAX_VALUE) {
                    i4.i0();
                    D.T(d2);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void k0() {
        if (this.f6695w) {
            int i2 = 0;
            this.f6695w = false;
            d dVarW = this.E.a.w();
            int i3 = dVarW.f2163j;
            if (i3 > 0) {
                Object[] objArr = dVarW.f2161h;
                do {
                    I i4 = ((D) objArr[i2]).E.f6740s;
                    j.b(i4);
                    i4.k0();
                    i2++;
                } while (i2 < i3);
            }
        }
    }

    public final void m0() {
        d dVarW;
        int i2;
        K k2 = this.E;
        if (k2.f6738q <= 0 || (i2 = (dVarW = k2.a.w()).f2163j) <= 0) {
            return;
        }
        Object[] objArr = dVarW.f2161h;
        int i3 = 0;
        do {
            D d2 = (D) objArr[i3];
            K k3 = d2.E;
            if ((k3.f6737o || k3.p) && !k3.f6730h) {
                d2.P(false);
            }
            I i4 = k3.f6740s;
            if (i4 != null) {
                i4.m0();
            }
            i3++;
        } while (i3 < i2);
    }

    public final void q0() {
        int i2;
        K k2 = this.E;
        D.Q(k2.a, false, 7);
        D d2 = k2.a;
        D dT = d2.t();
        if (dT == null || d2.f6649O != 3) {
            return;
        }
        int iC = AbstractC0382j.c(dT.E.f6725c);
        if (iC != 0) {
            i2 = 2;
            if (iC != 2) {
                i2 = dT.f6649O;
            }
        } else {
            i2 = 1;
        }
        d2.f6649O = i2;
    }

    @Override // p052t0.InterfaceC0529a
    public final InterfaceC0529a r() {
        K k2;
        D dT = this.E.a.t();
        if (dT == null || (k2 = dT.E) == null) {
            return null;
        }
        return k2.f6740s;
    }

    @Override // p052t0.InterfaceC0529a
    public final void requestLayout() {
        this.E.a.P(false);
    }

    @Override // p046r0.G
    public final int s(int i2) {
        q0();
        N nO0 = this.E.a().O0();
        j.b(nO0);
        return nO0.s(i2);
    }

    @Override // p052t0.InterfaceC0529a
    public final void t() {
        d dVarW;
        int i2;
        this.f6683A = true;
        E e2 = this.f6696x;
        e2.i();
        K k2 = this.E;
        boolean z2 = k2.f6730h;
        D d2 = k2.a;
        if (z2 && (i2 = (dVarW = d2.w()).f2163j) > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (d3.E.f6729g && d3.r() == 1) {
                    K k3 = d3.E;
                    I i4 = k3.f6740s;
                    j.b(i4);
                    I i5 = k3.f6740s;
                    a aVar = i5 != null ? i5.f6691s : null;
                    j.b(aVar);
                    if (i4.y0(aVar.a)) {
                        D.Q(d2, false, 7);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        N n2 = F().f6875T;
        j.b(n2);
        if (k2.f6731i || (!n2.f6746o && k2.f6730h)) {
            k2.f6730h = false;
            int i6 = k2.f6725c;
            k2.f6725c = 4;
            f0 f0VarA = G.a(d2);
            k2.g(false);
            h0 snapshotObserver = ((C0618u) f0VarA).getSnapshotObserver();
            C0140q c0140q = new C0140q(this, (C0546s) n2, k2, 4);
            snapshotObserver.getClass();
            if (d2.f6653j != null) {
                snapshotObserver.a(d2, snapshotObserver.f6844h, c0140q);
            } else {
                snapshotObserver.a(d2, snapshotObserver.f6841e, c0140q);
            }
            k2.f6725c = i6;
            if (k2.f6737o && n2.f6746o) {
                requestLayout();
            }
            k2.f6731i = false;
        }
        if (e2.f6671d) {
            e2.f6672e = true;
        }
        if (e2.f6669b && e2.f()) {
            e2.h();
        }
        this.f6683A = false;
    }

    @Override // p052t0.InterfaceC0529a
    public final boolean v() {
        return this.f6695w;
    }

    @Override // p052t0.InterfaceC0529a
    public final void w(A.I i2) {
        d dVarW = this.E.a.w();
        int i3 = dVarW.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i4 = 0;
            do {
                I i5 = ((D) objArr[i4]).E.f6740s;
                j.b(i5);
                i2.k(i5);
                i4++;
            } while (i4 < i3);
        }
    }

    public final void w0() {
        K k2;
        int i2;
        this.D = true;
        D dT = this.E.a.t();
        if (!this.f6695w) {
            i0();
            if (this.f6686m && dT != null) {
                dT.P(false);
            }
        }
        if (dT == null) {
            this.f6688o = 0;
        } else if (!this.f6686m && ((i2 = (k2 = dT.E).f6725c) == 3 || i2 == 4)) {
            if (this.f6688o != Integer.MAX_VALUE) {
                S1.b.Y("Place was called on a node which was placed already");
                throw null;
            }
            int i3 = k2.f6732j;
            this.f6688o = i3;
            k2.f6732j = i3 + 1;
        }
        t();
    }

    public final void x0(long j2, c cVar, b bVar) {
        K k2 = this.E;
        if (!(!k2.a.f6648N)) {
            S1.b.X("place is called on a deactivated node");
            throw null;
        }
        k2.f6725c = 4;
        this.f6689q = true;
        this.D = false;
        if (!h.a(j2, this.f6692t)) {
            if (k2.p || k2.f6737o) {
                k2.f6730h = true;
            }
            m0();
        }
        D d2 = k2.a;
        f0 f0VarA = G.a(d2);
        if (k2.f6730h || !this.f6695w) {
            k2.f(false);
            this.f6696x.f6674g = false;
            h0 snapshotObserver = ((C0618u) f0VarA).getSnapshotObserver();
            H h2 = new H(k2, f0VarA, j2);
            snapshotObserver.getClass();
            if (d2.f6653j != null) {
                snapshotObserver.a(d2, snapshotObserver.f6843g, h2);
            } else {
                snapshotObserver.a(d2, snapshotObserver.f6842f, h2);
            }
        } else {
            N nO0 = k2.a().O0();
            j.b(nO0);
            nO0.G0(h.c(j2, nO0.f6278l));
            w0();
        }
        this.f6692t = j2;
        this.f6693u = cVar;
        this.f6694v = bVar;
        k2.f6725c = 5;
    }

    public final boolean y0(long j2) {
        K k2 = this.E;
        D d2 = k2.a;
        if (!(!d2.f6648N)) {
            S1.b.X("measure is called on a deactivated node");
            throw null;
        }
        D dT = d2.t();
        D d3 = k2.a;
        d3.f6639C = d3.f6639C || (dT != null && dT.f6639C);
        if (!d3.E.f6729g) {
            a aVar = this.f6691s;
            if (aVar == null ? false : a.b(aVar.a, j2)) {
                f0 f0Var = d3.p;
                if (f0Var != null) {
                    ((C0618u) f0Var).l(d3, true);
                }
                d3.U();
                return false;
            }
        }
        this.f6691s = new a(j2);
        g0(j2);
        this.f6696x.f6673f = false;
        d dVarW = d3.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                I i4 = ((D) objArr[i3]).E.f6740s;
                j.b(i4);
                i4.f6696x.f6670c = false;
                i3++;
            } while (i3 < i2);
        }
        long jD = this.f6690r ? this.f6276j : K1.j.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f6690r = true;
        N nO0 = k2.a().O0();
        if (!(nO0 != null)) {
            S1.b.Y("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        k2.f6725c = 2;
        k2.f6729g = false;
        h0 snapshotObserver = ((C0618u) G.a(d3)).getSnapshotObserver();
        e eVar = new e(1, j2, k2);
        snapshotObserver.getClass();
        if (d3.f6653j != null) {
            snapshotObserver.a(d3, snapshotObserver.f6838b, eVar);
        } else {
            snapshotObserver.a(d3, snapshotObserver.f6839c, eVar);
        }
        k2.f6730h = true;
        k2.f6731i = true;
        if (AbstractC0534f.p(d3)) {
            k2.f6727e = true;
            k2.f6728f = true;
        } else {
            k2.f6726d = true;
        }
        k2.f6725c = 5;
        e0(K1.j.d(nO0.f6274h, nO0.f6275i));
        return (((int) (jD >> 32)) == nO0.f6274h && ((int) (4294967295L & jD)) == nO0.f6275i) ? false : true;
    }
}
