package p052t0;

import A.z;
import C.T;
import F1.j;
import L.d;
import M1.C0183q;
import O0.a;
import S1.b;
import p030l.AbstractC0382j;
import p046r0.O;
import p055u0.C0618u;
import p055u0.r;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    public final D a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6759d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f6764i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f6757b = new z(13);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f6760e = new z(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f6761f = new d(new D[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6762g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f6763h = new d(new O[16]);

    public P(D d2) {
        this.a = d2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(D d2, a aVar) {
        boolean zY0;
        D d3 = d2.f6653j;
        if (d3 == null) {
            return false;
        }
        K k2 = d2.E;
        if (aVar == null) {
            I i2 = k2.f6740s;
            a aVar2 = i2 != null ? i2.f6691s : null;
            if (aVar2 == null || d3 == null) {
                zY0 = false;
            } else {
                j.b(i2);
                zY0 = i2.y0(aVar2.a);
            }
        } else if (d3 != null) {
            I i3 = k2.f6740s;
            j.b(i3);
            zY0 = i3.y0(aVar.a);
        } else {
            zY0 = false;
        }
        D dT = d2.t();
        if (zY0 && dT != null) {
            if (dT.f6653j == null) {
                D.S(dT, false, 3);
            } else if (d2.r() == 1) {
                D.Q(dT, false, 3);
            } else if (d2.r() == 2) {
                dT.P(false);
            }
        }
        return zY0;
    }

    public static boolean c(D d2, a aVar) {
        boolean zA0;
        if (aVar != null) {
            if (d2.f6649O == 3) {
                d2.f();
            }
            zA0 = d2.E.f6739r.A0(aVar.a);
        } else {
            J j2 = d2.E.f6739r;
            a aVar2 = j2.p ? new a(j2.f6277k) : null;
            if (aVar2 != null) {
                if (d2.f6649O == 3) {
                    d2.f();
                }
                zA0 = d2.E.f6739r.A0(aVar2.a);
            } else {
                zA0 = false;
            }
        }
        D dT = d2.t();
        if (zA0 && dT != null) {
            int i2 = d2.E.f6739r.f6715r;
            if (i2 == 1) {
                D.S(dT, false, 3);
            } else if (i2 == 2) {
                dT.R(false);
            }
        }
        return zA0;
    }

    public static boolean h(D d2) {
        return d2.E.f6726d && i(d2);
    }

    public static boolean i(D d2) {
        J j2 = d2.E.f6739r;
        return j2.f6715r == 1 || j2.f6699A.f();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z2) {
        Object[] objArr;
        z zVar = this.f6760e;
        if (z2) {
            d dVar = (d) zVar.f88i;
            dVar.g();
            D d2 = this.a;
            dVar.b(d2);
            d2.f6647M = true;
        }
        d0 d0Var = d0.f6818b;
        d dVar2 = (d) zVar.f88i;
        dVar2.p(d0Var);
        int i2 = dVar2.f2163j;
        D[] dArr = (D[]) zVar.f89j;
        if (dArr != null) {
            int length = dArr.length;
            objArr = dArr;
            if (length < i2) {
                objArr = new D[Math.max(16, i2)];
            }
        } else {
            objArr = new D[Math.max(16, i2)];
        }
        zVar.f89j = null;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = dVar2.f2161h[i3];
        }
        dVar2.g();
        for (int i4 = i2 - 1; -1 < i4; i4--) {
            D d3 = objArr[i4];
            j.b(d3);
            if (d3.f6647M) {
                z.q(d3);
            }
        }
        zVar.f89j = objArr;
    }

    public final void d() {
        d dVar = this.f6763h;
        if (dVar.l()) {
            int i2 = dVar.f2163j;
            if (i2 > 0) {
                Object[] objArr = dVar.f2161h;
                int i3 = 0;
                do {
                    O o2 = (O) objArr[i3];
                    if (o2.a.E()) {
                        boolean z2 = o2.f6755b;
                        boolean z3 = o2.f6756c;
                        D d2 = o2.a;
                        if (z2) {
                            D.Q(d2, z3, 2);
                        } else {
                            D.S(d2, z3, 2);
                        }
                    }
                    i3++;
                } while (i3 < i2);
            }
            dVar.g();
        }
    }

    public final void e(D d2) {
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (j.a(d3.G(), Boolean.TRUE) && !d3.f6648N) {
                    if (this.f6757b.p(d3, true)) {
                        d3.H();
                    }
                    e(d3);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void f(D d2, boolean z2) {
        z zVar = this.f6757b;
        if (((q0) ((T) (z2 ? zVar.f88i : zVar.f89j)).f312d).isEmpty()) {
            return;
        }
        if (!this.f6758c) {
            b.Y("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (!(z2 ? d2.E.f6729g : d2.E.f6726d)) {
            g(d2, z2);
        } else {
            b.X("node not yet measured");
            throw null;
        }
    }

    public final void g(D d2, boolean z2) {
        I i2;
        E e2;
        d dVarW = d2.w();
        int i3 = dVarW.f2163j;
        z zVar = this.f6757b;
        if (i3 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i4 = 0;
            do {
                D d3 = (D) objArr[i4];
                if ((!z2 && i(d3)) || (z2 && (d3.r() == 1 || ((i2 = d3.E.f6740s) != null && (e2 = i2.f6696x) != null && e2.f())))) {
                    boolean zP = AbstractC0534f.p(d3);
                    K k2 = d3.E;
                    if (zP && !z2) {
                        if (k2.f6729g && zVar.p(d3, true)) {
                            m(d3, true, false);
                        } else {
                            f(d3, true);
                        }
                    }
                    if ((z2 ? k2.f6729g : k2.f6726d) && zVar.p(d3, z2)) {
                        m(d3, z2, false);
                    }
                    if (!(z2 ? k2.f6729g : k2.f6726d)) {
                        g(d3, z2);
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        K k3 = d2.E;
        if ((z2 ? k3.f6729g : k3.f6726d) && zVar.p(d2, z2)) {
            m(d2, z2, false);
        }
    }

    public final boolean j(r rVar) {
        boolean z2;
        D d2;
        z zVar = this.f6757b;
        D d3 = this.a;
        if (!d3.E()) {
            b.X("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d3.F()) {
            b.X("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f6758c)) {
            b.X("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i2 = 0;
        if (this.f6764i != null) {
            this.f6758c = true;
            this.f6759d = true;
            try {
                if (zVar.t()) {
                    z2 = false;
                    while (true) {
                        boolean zT = zVar.t();
                        T t2 = (T) zVar.f88i;
                        if (!zT) {
                            break;
                        }
                        boolean z3 = !((q0) t2.f312d).isEmpty();
                        if (z3) {
                            d2 = (D) ((q0) t2.f312d).first();
                        } else {
                            t2 = (T) zVar.f89j;
                            d2 = (D) ((q0) t2.f312d).first();
                        }
                        t2.j(d2);
                        boolean zM = m(d2, z3, true);
                        if (d2 == d3 && zM) {
                            z2 = true;
                        }
                    }
                    if (rVar != null) {
                        rVar.b();
                    }
                } else {
                    z2 = false;
                }
                this.f6758c = false;
                this.f6759d = false;
            } catch (Throwable th) {
                this.f6758c = false;
                this.f6759d = false;
                throw th;
            }
        } else {
            z2 = false;
        }
        d dVar = this.f6761f;
        int i3 = dVar.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVar.f2161h;
            do {
                ((D) objArr[i2]).K();
                i2++;
            } while (i2 < i3);
        }
        dVar.g();
        return z2;
    }

    public final void k(D d2, long j2) {
        if (d2.f6648N) {
            return;
        }
        D d3 = this.a;
        if (!(!d2.equals(d3))) {
            b.X("measureAndLayout called on root");
            throw null;
        }
        if (!d3.E()) {
            b.X("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d3.F()) {
            b.X("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f6758c)) {
            b.X("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i2 = 0;
        if (this.f6764i != null) {
            this.f6758c = true;
            this.f6759d = false;
            try {
                z zVar = this.f6757b;
                ((T) zVar.f88i).j(d2);
                ((T) zVar.f89j).j(d2);
                boolean zB = b(d2, new a(j2));
                K k2 = d2.E;
                if ((zB || k2.f6730h) && j.a(d2.G(), Boolean.TRUE)) {
                    d2.H();
                }
                e(d2);
                c(d2, new a(j2));
                if (k2.f6727e && d2.F()) {
                    d2.O();
                    ((d) this.f6760e.f88i).b(d2);
                    d2.f6647M = true;
                }
                d();
                this.f6758c = false;
                this.f6759d = false;
            } catch (Throwable th) {
                this.f6758c = false;
                this.f6759d = false;
                throw th;
            }
        }
        d dVar = this.f6761f;
        int i3 = dVar.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVar.f2161h;
            do {
                ((D) objArr[i2]).K();
                i2++;
            } while (i2 < i3);
        }
        dVar.g();
    }

    public final void l() {
        z zVar = this.f6757b;
        if (zVar.t()) {
            D d2 = this.a;
            if (!d2.E()) {
                b.X("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!d2.F()) {
                b.X("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (!(!this.f6758c)) {
                b.X("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f6764i != null) {
                this.f6758c = true;
                this.f6759d = false;
                try {
                    if (!((q0) ((T) zVar.f88i).f312d).isEmpty()) {
                        if (d2.f6653j != null) {
                            o(d2, true);
                        } else {
                            n(d2);
                        }
                    }
                    o(d2, false);
                } finally {
                    this.f6758c = false;
                    this.f6759d = false;
                }
            }
        }
    }

    public final boolean m(D d2, boolean z2, boolean z3) {
        a aVar;
        O placementScope;
        C0547t c0547t;
        D dT;
        I i2;
        E e2;
        I i3;
        E e3;
        boolean zB = false;
        if (d2.f6648N) {
            return false;
        }
        boolean zF = d2.F();
        K k2 = d2.E;
        if (zF || k2.f6739r.f6723z || h(d2) || j.a(d2.G(), Boolean.TRUE) || ((k2.f6729g && (d2.r() == 1 || ((i3 = k2.f6740s) != null && (e3 = i3.f6696x) != null && e3.f()))) || k2.f6739r.f6699A.f() || ((i2 = k2.f6740s) != null && (e2 = i2.f6696x) != null && e2.f()))) {
            D d3 = this.a;
            if (d2 == d3) {
                aVar = this.f6764i;
                j.b(aVar);
            } else {
                aVar = null;
            }
            if (z2) {
                zB = k2.f6729g ? b(d2, aVar) : false;
                if (z3 && ((zB || k2.f6730h) && j.a(d2.G(), Boolean.TRUE))) {
                    d2.H();
                }
            } else {
                boolean zC = k2.f6726d ? c(d2, aVar) : false;
                if (z3 && k2.f6727e && (d2 == d3 || ((dT = d2.t()) != null && dT.F() && k2.f6739r.f6723z))) {
                    if (d2 == d3) {
                        if (d2.f6649O == 3) {
                            d2.g();
                        }
                        D dT2 = d2.t();
                        if (dT2 == null || (c0547t = (C0547t) dT2.D.f1997c) == null || (placementScope = c0547t.p) == null) {
                            placementScope = ((C0618u) G.a(d2)).getPlacementScope();
                        }
                        O.f(placementScope, k2.f6739r, 0, 0);
                    } else {
                        d2.O();
                    }
                    ((d) this.f6760e.f88i).b(d2);
                    d2.f6647M = true;
                }
                zB = zC;
            }
            d();
        }
        return zB;
    }

    public final void n(D d2) {
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (i(d3)) {
                    if (AbstractC0534f.p(d3)) {
                        o(d3, true);
                    } else {
                        n(d3);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void o(D d2, boolean z2) {
        a aVar;
        if (d2.f6648N) {
            return;
        }
        if (d2 == this.a) {
            aVar = this.f6764i;
            j.b(aVar);
        } else {
            aVar = null;
        }
        if (z2) {
            b(d2, aVar);
        } else {
            c(d2, aVar);
        }
    }

    public final boolean p(D d2, boolean z2) {
        int iC = AbstractC0382j.c(d2.E.f6725c);
        if (iC == 0 || iC == 1) {
            return false;
        }
        if (iC == 2 || iC == 3) {
            this.f6763h.b(new O(d2, false, z2));
            return false;
        }
        if (iC != 4) {
            throw new C0183q();
        }
        K k2 = d2.E;
        if (k2.f6726d && !z2) {
            return false;
        }
        k2.f6726d = true;
        if (d2.f6648N) {
            return false;
        }
        if (!d2.F() && !h(d2)) {
            return false;
        }
        D dT = d2.t();
        if (dT == null || !dT.E.f6726d) {
            this.f6757b.n(d2, false);
        }
        return !this.f6759d;
    }

    public final void q(long j2) {
        a aVar = this.f6764i;
        if (aVar == null ? false : a.b(aVar.a, j2)) {
            return;
        }
        if (!(!this.f6758c)) {
            b.X("updateRootConstraints called while measuring");
            throw null;
        }
        this.f6764i = new a(j2);
        D d2 = this.a;
        D d3 = d2.f6653j;
        K k2 = d2.E;
        if (d3 != null) {
            k2.f6729g = true;
        }
        k2.f6726d = true;
        this.f6757b.n(d2, d3 != null);
    }
}
