package p052t0;

import A.I;
import A.y;
import C.d0;
import E1.c;
import J.C0149v;
import L.d;
import O0.a;
import O0.h;
import O0.j;
import java.util.List;
import p013f0.b;
import p030l.AbstractC0382j;
import p046r0.G;
import p046r0.O;
import p046r0.P;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class J extends P implements G, InterfaceC0529a, S {
    public boolean D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f6702F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f6703G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public c f6704H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public b f6705I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f6707K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d0 f6708L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f6709M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final /* synthetic */ K f6710N;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6711m;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6714q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f6717t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f6718u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f6719v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f6721x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6722y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6723z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6712n = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6713o = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6715r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6716s = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6720w = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final E f6699A = new E(this, 0);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f6700B = new d(new J[16]);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f6701C = true;
    public final y E = new y(this, 27);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f6706J = 0;

    public J(K k2) {
        this.f6710N = k2;
        this.f6708L = new d0(k2, 8, this);
    }

    public final boolean A0(long j2) {
        K k2 = this.f6710N;
        D d2 = k2.a;
        boolean z2 = true;
        if (!(!d2.f6648N)) {
            S1.b.X("measure is called on a deactivated node");
            throw null;
        }
        f0 f0VarA = G.a(d2);
        D d3 = k2.a;
        D dT = d3.t();
        d3.f6639C = d3.f6639C || (dT != null && dT.f6639C);
        if (!d3.E.f6726d && a.b(this.f6277k, j2)) {
            ((C0618u) f0VarA).l(d3, false);
            d3.U();
            return false;
        }
        this.f6699A.f6673f = false;
        d dVarW = d3.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                ((D) objArr[i3]).E.f6739r.f6699A.f6670c = false;
                i3++;
            } while (i3 < i2);
        }
        this.p = true;
        long j3 = k2.a().f6276j;
        g0(j2);
        if (k2.f6725c != 5) {
            S1.b.Y("layout state is not idle before measure starts");
            throw null;
        }
        k2.f6725c = 1;
        k2.f6726d = false;
        k2.f6741t = j2;
        h0 snapshotObserver = ((C0618u) G.a(d3)).getSnapshotObserver();
        snapshotObserver.a(d3, snapshotObserver.f6839c, k2.f6742u);
        if (k2.f6725c == 1) {
            k2.f6727e = true;
            k2.f6728f = true;
            k2.f6725c = 5;
        }
        if (j.a(k2.a().f6276j, j3) && k2.a().f6274h == this.f6274h && k2.a().f6275i == this.f6275i) {
            z2 = false;
        }
        e0(K1.j.d(k2.a().f6274h, k2.a().f6275i));
        return z2;
    }

    @Override // p052t0.InterfaceC0529a
    public final C0547t F() {
        return (C0547t) this.f6710N.a.D.f1997c;
    }

    @Override // p052t0.InterfaceC0529a
    public final void L() {
        D.S(this.f6710N.a, false, 7);
    }

    @Override // p046r0.P, p046r0.G
    public final Object N() {
        return this.f6721x;
    }

    @Override // p046r0.G
    public final int R(int i2) {
        w0();
        return this.f6710N.a().R(i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        w0();
        return this.f6710N.a().V(i2);
    }

    @Override // p052t0.InterfaceC0529a
    public final E a() {
        return this.f6699A;
    }

    @Override // p046r0.P
    public final void c0(long j2, float f2, c cVar) {
        z0(j2, f2, cVar, null);
    }

    @Override // p046r0.G
    public final P e(long j2) {
        int i2;
        K k2 = this.f6710N;
        D d2 = k2.a;
        if (d2.f6649O == 3) {
            d2.f();
        }
        D d3 = k2.a;
        if (AbstractC0534f.p(d3)) {
            I i3 = k2.f6740s;
            F1.j.b(i3);
            i3.p = 3;
            i3.e(j2);
        }
        D dT = d3.t();
        if (dT == null) {
            this.f6715r = 3;
        } else {
            if (this.f6715r != 3 && !d3.f6639C) {
                S1.b.Y("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            K k3 = dT.E;
            int iC = AbstractC0382j.c(k3.f6725c);
            if (iC != 0) {
                i2 = 2;
                if (iC != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(B.j.s(k3.f6725c)));
                }
            } else {
                i2 = 1;
            }
            this.f6715r = i2;
        }
        A0(j2);
        return this;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        w0();
        return this.f6710N.a().f(i2);
    }

    @Override // p052t0.S
    public final void h(boolean z2) {
        K k2 = this.f6710N;
        boolean z3 = k2.a().f6744m;
        if (z2 != z3) {
            k2.a().f6744m = z3;
            this.f6709M = true;
        }
    }

    public final List i0() {
        K k2 = this.f6710N;
        k2.a.b0();
        boolean z2 = this.f6701C;
        d dVar = this.f6700B;
        if (!z2) {
            return dVar.f();
        }
        D d2 = k2.a;
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (dVar.f2163j <= i3) {
                    dVar.b(d3.E.f6739r);
                } else {
                    J j2 = d3.E.f6739r;
                    Object[] objArr2 = dVar.f2161h;
                    Object obj = objArr2[i3];
                    objArr2[i3] = j2;
                }
                i3++;
            } while (i3 < i2);
        }
        dVar.o(d2.o().size(), dVar.f2163j);
        this.f6701C = false;
        return dVar.f();
    }

    public final void k0() {
        boolean z2 = this.f6722y;
        this.f6722y = true;
        D d2 = this.f6710N.a;
        if (!z2) {
            K k2 = d2.E;
            if (k2.f6726d) {
                D.S(d2, true, 6);
            } else if (k2.f6729g) {
                D.Q(d2, true, 6);
            }
        }
        C0149v c0149v = d2.D;
        Z z3 = ((C0547t) c0149v.f1997c).f6805u;
        for (Z z4 = (Z) c0149v.f1998d; !F1.j.a(z4, z3) && z4 != null; z4 = z4.f6805u) {
            if (z4.f6800K) {
                z4.W0();
            }
        }
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (d3.u() != Integer.MAX_VALUE) {
                    d3.E.f6739r.k0();
                    D.T(d3);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void m0() {
        if (this.f6722y) {
            int i2 = 0;
            this.f6722y = false;
            K k2 = this.f6710N;
            C0149v c0149v = k2.a.D;
            Z z2 = ((C0547t) c0149v.f1997c).f6805u;
            for (Z z3 = (Z) c0149v.f1998d; !F1.j.a(z3, z2) && z3 != null; z3 = z3.f6805u) {
                if (z3.f6801L != null) {
                    if (z3.f6802M != null) {
                        z3.f6802M = null;
                    }
                    z3.m1(null, false);
                    z3.f6803s.R(false);
                }
            }
            d dVarW = k2.a.w();
            int i3 = dVarW.f2163j;
            if (i3 > 0) {
                Object[] objArr = dVarW.f2161h;
                do {
                    ((D) objArr[i2]).E.f6739r.m0();
                    i2++;
                } while (i2 < i3);
            }
        }
    }

    public final void q0() {
        d dVarW;
        int i2;
        K k2 = this.f6710N;
        if (k2.f6736n <= 0 || (i2 = (dVarW = k2.a.w()).f2163j) <= 0) {
            return;
        }
        Object[] objArr = dVarW.f2161h;
        int i3 = 0;
        do {
            D d2 = (D) objArr[i3];
            K k3 = d2.E;
            if ((k3.f6734l || k3.f6735m) && !k3.f6727e) {
                d2.R(false);
            }
            k3.f6739r.q0();
            i3++;
        } while (i3 < i2);
    }

    @Override // p052t0.InterfaceC0529a
    public final InterfaceC0529a r() {
        K k2;
        D dT = this.f6710N.a.t();
        if (dT == null || (k2 = dT.E) == null) {
            return null;
        }
        return k2.f6739r;
    }

    @Override // p052t0.InterfaceC0529a
    public final void requestLayout() {
        this.f6710N.a.R(false);
    }

    @Override // p046r0.G
    public final int s(int i2) {
        w0();
        return this.f6710N.a().s(i2);
    }

    @Override // p052t0.InterfaceC0529a
    public final void t() {
        d dVarW;
        int i2;
        boolean zA0;
        this.D = true;
        E e2 = this.f6699A;
        e2.i();
        K k2 = this.f6710N;
        boolean z2 = k2.f6727e;
        D d2 = k2.a;
        if (z2 && (i2 = (dVarW = d2.w()).f2163j) > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                K k3 = d3.E;
                if (k3.f6726d) {
                    J j2 = k3.f6739r;
                    if (j2.f6715r == 1) {
                        a aVar = j2.p ? new a(j2.f6277k) : null;
                        if (aVar != null) {
                            if (d3.f6649O == 3) {
                                d3.f();
                            }
                            zA0 = d3.E.f6739r.A0(aVar.a);
                        } else {
                            zA0 = false;
                        }
                        if (zA0) {
                            D.S(d2, false, 7);
                        }
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        if (k2.f6728f || (!F().f6746o && k2.f6727e)) {
            k2.f6727e = false;
            int i4 = k2.f6725c;
            k2.f6725c = 3;
            k2.e(false);
            h0 snapshotObserver = ((C0618u) G.a(d2)).getSnapshotObserver();
            snapshotObserver.a(d2, snapshotObserver.f6841e, this.E);
            k2.f6725c = i4;
            if (F().f6746o && k2.f6734l) {
                requestLayout();
            }
            k2.f6728f = false;
        }
        if (e2.f6671d) {
            e2.f6672e = true;
        }
        if (e2.f6669b && e2.f()) {
            e2.h();
        }
        this.D = false;
    }

    @Override // p052t0.InterfaceC0529a
    public final boolean v() {
        return this.f6722y;
    }

    @Override // p052t0.InterfaceC0529a
    public final void w(I i2) {
        d dVarW = this.f6710N.a.w();
        int i3 = dVarW.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i4 = 0;
            do {
                i2.k(((D) objArr[i4]).E.f6739r);
                i4++;
            } while (i4 < i3);
        }
    }

    public final void w0() {
        int i2;
        K k2 = this.f6710N;
        D.S(k2.a, false, 7);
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

    public final void x0() {
        this.f6703G = true;
        K k2 = this.f6710N;
        D dT = k2.a.t();
        float f2 = F().f6795F;
        C0149v c0149v = k2.a.D;
        Z z2 = (Z) c0149v.f1998d;
        while (z2 != ((C0547t) c0149v.f1997c)) {
            F1.j.c(z2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0552y c0552y = (C0552y) z2;
            f2 += c0552y.f6795F;
            z2 = c0552y.f6805u;
        }
        if (f2 != this.f6702F) {
            this.f6702F = f2;
            if (dT != null) {
                dT.L();
            }
            if (dT != null) {
                dT.z();
            }
        }
        if (!this.f6722y) {
            if (dT != null) {
                dT.z();
            }
            k0();
            if (this.f6711m && dT != null) {
                dT.R(false);
            }
        }
        if (dT == null) {
            this.f6713o = 0;
        } else if (!this.f6711m) {
            K k3 = dT.E;
            if (k3.f6725c == 3) {
                if (this.f6713o != Integer.MAX_VALUE) {
                    S1.b.Y("Place was called on a node which was placed already");
                    throw null;
                }
                int i2 = k3.f6733k;
                this.f6713o = i2;
                k3.f6733k = i2 + 1;
            }
        }
        t();
    }

    public final void y0(long j2, float f2, c cVar, b bVar) {
        K k2 = this.f6710N;
        D d2 = k2.a;
        if (!(!d2.f6648N)) {
            S1.b.X("place is called on a deactivated node");
            throw null;
        }
        k2.f6725c = 3;
        this.f6716s = j2;
        this.f6719v = f2;
        this.f6717t = cVar;
        this.f6718u = bVar;
        this.f6714q = true;
        this.f6703G = false;
        f0 f0VarA = G.a(d2);
        if (k2.f6727e || !this.f6722y) {
            this.f6699A.f6674g = false;
            k2.d(false);
            this.f6704H = cVar;
            this.f6706J = j2;
            this.f6707K = f2;
            this.f6705I = bVar;
            h0 snapshotObserver = ((C0618u) f0VarA).getSnapshotObserver();
            snapshotObserver.a(k2.a, snapshotObserver.f6842f, this.f6708L);
        } else {
            Z zA = k2.a();
            zA.e1(h.c(j2, zA.f6278l), f2, cVar, bVar);
            x0();
        }
        k2.f6725c = 5;
    }

    public final void z0(long j2, float f2, c cVar, b bVar) {
        O placementScope;
        this.f6723z = true;
        boolean zA = h.a(j2, this.f6716s);
        boolean z2 = false;
        K k2 = this.f6710N;
        if (!zA || this.f6709M) {
            if (k2.f6735m || k2.f6734l || this.f6709M) {
                k2.f6727e = true;
                this.f6709M = false;
            }
            q0();
        }
        if (AbstractC0534f.p(k2.a)) {
            Z z3 = k2.a().f6806v;
            D d2 = k2.a;
            if (z3 == null || (placementScope = z3.p) == null) {
                placementScope = ((C0618u) G.a(d2)).getPlacementScope();
            }
            I i2 = k2.f6740s;
            F1.j.b(i2);
            D dT = d2.t();
            if (dT != null) {
                dT.E.f6732j = 0;
            }
            i2.f6688o = Integer.MAX_VALUE;
            O.d(placementScope, i2, (int) (j2 >> 32), (int) (4294967295L & j2));
        }
        I i3 = k2.f6740s;
        if (i3 != null && !i3.f6689q) {
            z2 = true;
        }
        if (true ^ z2) {
            y0(j2, f2, cVar, bVar);
        } else {
            S1.b.Y("Error: Placement happened before lookahead.");
            throw null;
        }
    }
}
