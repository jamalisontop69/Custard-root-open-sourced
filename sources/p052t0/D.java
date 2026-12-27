package p052t0;

import A.I;
import A.y;
import A.z;
import A0.i;
import A0.j;
import C.T;
import C.d0;
import D0.q;
import E1.a;
import E1.c;
import F1.u;
import J.C0135n0;
import J.C0149v;
import J.C0153x;
import J.InterfaceC0128k;
import J.InterfaceC0155y;
import L.d;
import O0.b;
import R0.k;
import V.l;
import V.m;
import V.n;
import V.o;
import java.util.List;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p030l.AbstractC0382j;
import p046r0.H;
import p055u0.C0618u;
import p055u0.M;
import p055u0.M0;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0128k, g0, InterfaceC0538j {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final A f6634Q = new A("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final C0553z f6635R = new C0553z();

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final q f6636S = new q(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public M0 f6637A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0155y f6638B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f6639C;
    public final C0149v D;
    public final K E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p046r0.D f6640F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Z f6641G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f6642H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public o f6643I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public o f6644J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public c f6645K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public c f6646L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f6647M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f6648N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f6649O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f6650P;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public D f6653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z f6655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f6656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public D f6658o;
    public f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public k f6659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f6662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f6663u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public H f6665w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z f6666x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b f6667y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public O0.k f6668z;

    public D(int i2, int i3, boolean z2) {
        this(j.a.addAndGet(1), (i2 & 1) != 0 ? false : z2);
    }

    public static void Q(D d2, boolean z2, int i2) {
        D dT;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 2) != 0;
        boolean z4 = (i2 & 4) != 0;
        if (d2.f6653j == null) {
            S1.b.Y("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        f0 f0Var = d2.p;
        if (f0Var == null || d2.f6661s || d2.f6651h) {
            return;
        }
        ((C0618u) f0Var).z(d2, true, z2, z3);
        if (z4) {
            I i3 = d2.E.f6740s;
            F1.j.b(i3);
            K k2 = i3.E;
            D dT2 = k2.a.t();
            int i4 = k2.a.f6649O;
            if (dT2 == null || i4 == 3) {
                return;
            }
            while (dT2.f6649O == i4 && (dT = dT2.t()) != null) {
                dT2 = dT;
            }
            int iC = AbstractC0382j.c(i4);
            if (iC == 0) {
                if (dT2.f6653j != null) {
                    Q(dT2, z2, 6);
                    return;
                } else {
                    S(dT2, z2, 6);
                    return;
                }
            }
            if (iC != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (dT2.f6653j != null) {
                dT2.P(z2);
            } else {
                dT2.R(z2);
            }
        }
    }

    public static void S(D d2, boolean z2, int i2) {
        f0 f0Var;
        D dT;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 2) != 0;
        boolean z4 = (i2 & 4) != 0;
        if (d2.f6661s || d2.f6651h || (f0Var = d2.p) == null) {
            return;
        }
        ((C0618u) f0Var).z(d2, false, z2, z3);
        if (z4) {
            K k2 = d2.E.f6739r.f6710N;
            D dT2 = k2.a.t();
            int i3 = k2.a.f6649O;
            if (dT2 == null || i3 == 3) {
                return;
            }
            while (dT2.f6649O == i3 && (dT = dT2.t()) != null) {
                dT2 = dT;
            }
            int iC = AbstractC0382j.c(i3);
            if (iC == 0) {
                S(dT2, z2, 6);
            } else {
                if (iC != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
                }
                dT2.R(z2);
            }
        }
    }

    public static void T(D d2) {
        int i2 = C.a[AbstractC0382j.c(d2.E.f6725c)];
        K k2 = d2.E;
        if (i2 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(B.j.s(k2.f6725c)));
        }
        if (k2.f6729g) {
            Q(d2, true, 6);
            return;
        }
        if (k2.f6730h) {
            d2.P(true);
        }
        if (k2.f6726d) {
            S(d2, true, 6);
        } else if (k2.f6727e) {
            d2.R(true);
        }
    }

    public final void A() {
        C0149v c0149v = this.D;
        Z z2 = (Z) c0149v.f1998d;
        C0547t c0547t = (C0547t) c0149v.f1997c;
        while (z2 != c0547t) {
            F1.j.c(z2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0552y c0552y = (C0552y) z2;
            e0 e0Var = c0552y.f6801L;
            if (e0Var != null) {
                e0Var.invalidate();
            }
            z2 = c0552y.f6805u;
        }
        e0 e0Var2 = ((C0547t) c0149v.f1997c).f6801L;
        if (e0Var2 != null) {
            e0Var2.invalidate();
        }
    }

    public final void B() {
        if (this.f6653j != null) {
            Q(this, false, 7);
        } else {
            S(this, false, 7);
        }
    }

    public final void C() {
        this.f6662t = null;
        ((C0618u) G.a(this)).B();
    }

    public final void D() {
        D d2;
        if (this.f6654k > 0) {
            this.f6657n = true;
        }
        if (!this.f6651h || (d2 = this.f6658o) == null) {
            return;
        }
        d2.D();
    }

    public final boolean E() {
        return this.p != null;
    }

    public final boolean F() {
        return this.E.f6739r.f6722y;
    }

    public final Boolean G() {
        I i2 = this.E.f6740s;
        if (i2 != null) {
            return Boolean.valueOf(i2.f6695w);
        }
        return null;
    }

    public final void H() {
        D dT;
        if (this.f6649O == 3) {
            g();
        }
        I i2 = this.E.f6740s;
        F1.j.b(i2);
        try {
            i2.f6686m = true;
            if (!i2.f6689q) {
                S1.b.Y("replace() called on item that was not placed");
                throw null;
            }
            i2.D = false;
            boolean z2 = i2.f6695w;
            i2.x0(i2.f6692t, i2.f6693u, i2.f6694v);
            if (z2 && !i2.D && (dT = i2.E.a.t()) != null) {
                dT.P(false);
            }
            i2.f6686m = false;
        } catch (Throwable th) {
            i2.f6686m = false;
            throw th;
        }
    }

    public final void I(int i2, int i3, int i4) {
        if (i2 == i3) {
            return;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i2 > i3 ? i2 + i5 : i2;
            int i7 = i2 > i3 ? i3 + i5 : (i3 + i4) - 2;
            z zVar = this.f6655l;
            Object objN = ((d) zVar.f88i).n(i6);
            a aVar = (a) zVar.f89j;
            aVar.b();
            ((d) zVar.f88i).a(i7, (D) objN);
            aVar.b();
        }
        L();
        D();
        B();
    }

    public final void J(D d2) {
        if (d2.E.f6736n > 0) {
            K k2 = this.E;
            k2.b(k2.f6736n - 1);
        }
        if (this.p != null) {
            d2.i();
        }
        d2.f6658o = null;
        ((Z) d2.D.f1998d).f6806v = null;
        if (d2.f6651h) {
            this.f6654k--;
            d dVar = (d) d2.f6655l.f88i;
            int i2 = dVar.f2163j;
            if (i2 > 0) {
                Object[] objArr = dVar.f2161h;
                int i3 = 0;
                do {
                    ((Z) ((D) objArr[i3]).D.f1998d).f6806v = null;
                    i3++;
                } while (i3 < i2);
            }
        }
        D();
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void K() {
        n nVar;
        C0149v c0149v = this.D;
        C0547t c0547t = (C0547t) c0149v.f1997c;
        boolean zH = a0.h(128);
        if (zH) {
            nVar = c0547t.f6874S;
        } else {
            nVar = c0547t.f6874S.f3048l;
            if (nVar == null) {
                return;
            }
        }
        K k2 = Z.f6787N;
        for (n nVarS0 = c0547t.S0(zH); nVarS0 != null && (nVarS0.f3047k & 128) != 0; nVarS0 = nVarS0.f3049m) {
            if ((nVarS0.f3046j & 128) != 0) {
                ?? F2 = nVarS0;
                ?? dVar = 0;
                while (F2 != 0) {
                    if (F2 instanceof InterfaceC0549v) {
                        ((InterfaceC0549v) F2).M((C0547t) c0149v.f1997c);
                    } else if ((F2.f3046j & 128) != 0 && (F2 instanceof AbstractC0541m)) {
                        n nVar2 = ((AbstractC0541m) F2).f6854v;
                        int i2 = 0;
                        F2 = F2;
                        dVar = dVar;
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 128) != 0) {
                                i2++;
                                dVar = dVar;
                                if (i2 == 1) {
                                    F2 = nVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new n[16]);
                                    }
                                    if (F2 != 0) {
                                        dVar.b(F2);
                                        F2 = 0;
                                    }
                                    dVar.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f3049m;
                            F2 = F2;
                            dVar = dVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    F2 = AbstractC0534f.f(dVar);
                }
            }
            if (nVarS0 == nVar) {
                return;
            }
        }
    }

    public final void L() {
        if (!this.f6651h) {
            this.f6664v = true;
            return;
        }
        D dT = t();
        if (dT != null) {
            dT.L();
        }
    }

    public final void M() {
        z zVar = this.f6655l;
        int i2 = ((d) zVar.f88i).f2163j;
        while (true) {
            i2--;
            d dVar = (d) zVar.f88i;
            if (-1 >= i2) {
                dVar.g();
                ((a) zVar.f89j).b();
                return;
            }
            J((D) dVar.f2161h[i2]);
        }
    }

    public final void N(int i2, int i3) {
        if (i3 < 0) {
            S1.b.X("count (" + i3 + ") must be greater than 0");
            throw null;
        }
        int i4 = (i3 + i2) - 1;
        if (i2 > i4) {
            return;
        }
        while (true) {
            z zVar = this.f6655l;
            J((D) ((d) zVar.f88i).f2161h[i4]);
            Object objN = ((d) zVar.f88i).n(i4);
            ((a) zVar.f89j).b();
            if (i4 == i2) {
                return;
            } else {
                i4--;
            }
        }
    }

    public final void O() {
        D dT;
        if (this.f6649O == 3) {
            g();
        }
        J j2 = this.E.f6739r;
        j2.getClass();
        try {
            j2.f6711m = true;
            if (!j2.f6714q) {
                S1.b.Y("replace called on unplaced item");
                throw null;
            }
            boolean z2 = j2.f6722y;
            j2.y0(j2.f6716s, j2.f6719v, j2.f6717t, j2.f6718u);
            if (z2 && !j2.f6703G && (dT = j2.f6710N.a.t()) != null) {
                dT.R(false);
            }
            j2.f6711m = false;
        } catch (Throwable th) {
            j2.f6711m = false;
            throw th;
        }
    }

    public final void P(boolean z2) {
        f0 f0Var;
        if (this.f6651h || (f0Var = this.p) == null) {
            return;
        }
        ((C0618u) f0Var).A(this, true, z2);
    }

    public final void R(boolean z2) {
        f0 f0Var;
        if (this.f6651h || (f0Var = this.p) == null) {
            return;
        }
        ((C0618u) f0Var).A(this, false, z2);
    }

    public final void U() {
        d dVarW = w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d2 = (D) objArr[i3];
                int i4 = d2.f6650P;
                d2.f6649O = i4;
                if (i4 != 3) {
                    d2.U();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void V(b bVar) {
        if (F1.j.a(this.f6667y, bVar)) {
            return;
        }
        this.f6667y = bVar;
        B();
        D dT = t();
        if (dT != null) {
            dT.z();
        }
        A();
        for (n nVar = (n) this.D.f2000f; nVar != null; nVar = nVar.f3049m) {
            if ((nVar.f3046j & 16) != 0) {
                ((k0) nVar).s();
            } else if (nVar instanceof Z.b) {
                ((Z.b) nVar).I0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final void W(O0.k kVar) {
        if (this.f6668z != kVar) {
            this.f6668z = kVar;
            B();
            D dT = t();
            if (dT != null) {
                dT.z();
            }
            A();
            n nVar = (n) this.D.f2000f;
            if ((nVar.f3047k & 4) != 0) {
                while (nVar != null) {
                    if ((nVar.f3046j & 4) != 0) {
                        ?? F2 = nVar;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof InterfaceC0543o) {
                                InterfaceC0543o interfaceC0543o = (InterfaceC0543o) F2;
                                if (interfaceC0543o instanceof Z.b) {
                                    ((Z.b) interfaceC0543o).I0();
                                }
                            } else if ((F2.f3046j & 4) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar2 = ((AbstractC0541m) F2).f6854v;
                                int i2 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar2 != null) {
                                    if ((nVar2.f3046j & 4) != 0) {
                                        i2++;
                                        dVar = dVar;
                                        if (i2 == 1) {
                                            F2 = nVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new n[16]);
                                            }
                                            if (F2 != 0) {
                                                dVar.b(F2);
                                                F2 = 0;
                                            }
                                            dVar.b(nVar2);
                                        }
                                    }
                                    nVar2 = nVar2.f3049m;
                                    F2 = F2;
                                    dVar = dVar;
                                }
                                if (i2 == 1) {
                                }
                            }
                            F2 = AbstractC0534f.f(dVar);
                        }
                    }
                    if ((nVar.f3047k & 4) == 0) {
                        return;
                    } else {
                        nVar = nVar.f3049m;
                    }
                }
            }
        }
    }

    public final void X(D d2) {
        if (F1.j.a(d2, this.f6653j)) {
            return;
        }
        this.f6653j = d2;
        if (d2 != null) {
            K k2 = this.E;
            if (k2.f6740s == null) {
                k2.f6740s = new I(k2);
            }
            C0149v c0149v = this.D;
            Z z2 = ((C0547t) c0149v.f1997c).f6805u;
            for (Z z3 = (Z) c0149v.f1998d; !F1.j.a(z3, z2) && z3 != null; z3 = z3.f6805u) {
                z3.L0();
            }
        }
        B();
    }

    public final void Y(H h2) {
        if (F1.j.a(this.f6665w, h2)) {
            return;
        }
        this.f6665w = h2;
        z zVar = this.f6666x;
        if (zVar != null) {
            ((C0135n0) zVar.f89j).setValue(h2);
        }
        B();
    }

    public final void Z(o oVar) {
        if (!(!this.f6651h || this.f6643I == l.f3043b)) {
            S1.b.X("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (!(!this.f6648N)) {
            S1.b.X("modifier is updated when deactivated");
            throw null;
        }
        if (E()) {
            d(oVar);
        } else {
            this.f6644J = oVar;
        }
    }

    @Override // J.InterfaceC0128k
    public final void a() {
        if (!E()) {
            S1.b.X("onReuse is only expected on attached node");
            throw null;
        }
        k kVar = this.f6659q;
        if (kVar != null) {
            kVar.a();
        }
        p046r0.D d2 = this.f6640F;
        if (d2 != null) {
            d2.f(false);
        }
        boolean z2 = this.f6648N;
        C0149v c0149v = this.D;
        if (z2) {
            this.f6648N = false;
            C();
        } else {
            for (n nVar = (n0) c0149v.f1999e; nVar != null; nVar = nVar.f3048l) {
                if (nVar.f3055t) {
                    nVar.D0();
                }
            }
            n nVar2 = (n0) c0149v.f1999e;
            for (n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f3048l) {
                if (nVar3.f3055t) {
                    nVar3.F0();
                }
            }
            while (nVar2 != null) {
                if (nVar2.f3055t) {
                    nVar2.z0();
                }
                nVar2 = nVar2.f3048l;
            }
        }
        this.f6652i = j.a.addAndGet(1);
        for (n nVar4 = (n) c0149v.f2000f; nVar4 != null; nVar4 = nVar4.f3049m) {
            nVar4.y0();
        }
        c0149v.i();
        T(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void a0(M0 m2) {
        if (F1.j.a(this.f6637A, m2)) {
            return;
        }
        this.f6637A = m2;
        n nVar = (n) this.D.f2000f;
        if ((nVar.f3047k & 16) != 0) {
            while (nVar != null) {
                if ((nVar.f3046j & 16) != 0) {
                    ?? F2 = nVar;
                    ?? dVar = 0;
                    while (F2 != 0) {
                        if (F2 instanceof k0) {
                            ((k0) F2).q0();
                        } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                            n nVar2 = ((AbstractC0541m) F2).f6854v;
                            int i2 = 0;
                            F2 = F2;
                            dVar = dVar;
                            while (nVar2 != null) {
                                if ((nVar2.f3046j & 16) != 0) {
                                    i2++;
                                    dVar = dVar;
                                    if (i2 == 1) {
                                        F2 = nVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (F2 != 0) {
                                            dVar.b(F2);
                                            F2 = 0;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f3049m;
                                F2 = F2;
                                dVar = dVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        F2 = AbstractC0534f.f(dVar);
                    }
                }
                if ((nVar.f3047k & 16) == 0) {
                    return;
                } else {
                    nVar = nVar.f3049m;
                }
            }
        }
    }

    @Override // J.InterfaceC0128k
    public final void b() {
        k kVar = this.f6659q;
        if (kVar != null) {
            kVar.b();
        }
        p046r0.D d2 = this.f6640F;
        if (d2 != null) {
            d2.f(true);
        }
        this.f6648N = true;
        C0149v c0149v = this.D;
        for (n nVar = (n0) c0149v.f1999e; nVar != null; nVar = nVar.f3048l) {
            if (nVar.f3055t) {
                nVar.D0();
            }
        }
        n nVar2 = (n0) c0149v.f1999e;
        for (n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f3048l) {
            if (nVar3.f3055t) {
                nVar3.F0();
            }
        }
        while (nVar2 != null) {
            if (nVar2.f3055t) {
                nVar2.z0();
            }
            nVar2 = nVar2.f3048l;
        }
        if (E()) {
            C();
        }
    }

    public final void b0() {
        if (this.f6654k <= 0 || !this.f6657n) {
            return;
        }
        int i2 = 0;
        this.f6657n = false;
        d dVar = this.f6656m;
        if (dVar == null) {
            dVar = new d(new D[16]);
            this.f6656m = dVar;
        }
        dVar.g();
        d dVar2 = (d) this.f6655l.f88i;
        int i3 = dVar2.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVar2.f2161h;
            do {
                D d2 = (D) objArr[i2];
                if (d2.f6651h) {
                    dVar.c(dVar.f2163j, d2.w());
                } else {
                    dVar.b(d2);
                }
                i2++;
            } while (i2 < i3);
        }
        K k2 = this.E;
        k2.f6739r.f6701C = true;
        I i4 = k2.f6740s;
        if (i4 != null) {
            i4.f6698z = true;
        }
    }

    @Override // J.InterfaceC0128k
    public final void c() {
        k kVar = this.f6659q;
        if (kVar != null) {
            kVar.c();
        }
        p046r0.D d2 = this.f6640F;
        if (d2 != null) {
            d2.c();
        }
        C0149v c0149v = this.D;
        Z z2 = ((C0547t) c0149v.f1997c).f6805u;
        for (Z z3 = (Z) c0149v.f1998d; !F1.j.a(z3, z2) && z3 != null; z3 = z3.f6805u) {
            z3.f6807w = true;
            z3.f6799J.b();
            if (z3.f6801L != null) {
                if (z3.f6802M != null) {
                    z3.f6802M = null;
                }
                z3.m1(null, false);
                z3.f6803s.R(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(o oVar) {
        this.f6643I = oVar;
        C0149v c0149v = this.D;
        n nVar = (n) c0149v.f2000f;
        n nVarB = V.a;
        if (nVar == nVarB) {
            S1.b.Y("padChain called on already padded chain");
            throw null;
        }
        nVar.f3048l = nVarB;
        nVarB.f3049m = nVar;
        d dVar = (d) c0149v.f2001g;
        int i2 = 0;
        int i3 = dVar != null ? dVar.f2163j : 0;
        d dVar2 = (d) c0149v.f2002h;
        if (dVar2 == null) {
            dVar2 = new d(new m[16]);
        }
        d dVar3 = dVar2;
        int i4 = dVar3.f2163j;
        if (i4 < 16) {
            i4 = 16;
        }
        d dVar4 = new d(new o[i4]);
        dVar4.b(oVar);
        I i5 = null;
        while (dVar4.l()) {
            o oVar2 = (o) dVar4.n(dVar4.f2163j - 1);
            if (oVar2 instanceof V.i) {
                V.i iVar = (V.i) oVar2;
                dVar4.b(iVar.f3040c);
                dVar4.b(iVar.f3039b);
            } else if (oVar2 instanceof m) {
                dVar3.b(oVar2);
            } else {
                if (i5 == null) {
                    i5 = new I(dVar3, 29);
                }
                oVar2.c(i5);
                i5 = i5;
            }
        }
        int i6 = dVar3.f2163j;
        n nVar2 = (n0) c0149v.f1999e;
        D d2 = (D) c0149v.f1996b;
        if (i6 == i3) {
            n nVar3 = nVarB.f3049m;
            int i7 = 0;
            while (nVar3 != null && i7 < i3) {
                if (dVar == null) {
                    S1.b.Z("expected prior modifier list to be non-empty");
                    throw null;
                }
                m mVar = (m) dVar.f2161h[i7];
                m mVar2 = (m) dVar3.f2161h[i7];
                char c2 = F1.j.a(mVar, mVar2) ? (char) 2 : V.a.a(mVar, mVar2) ? (char) 1 : (char) 0;
                if (c2 == 0) {
                    nVar3 = nVar3.f3048l;
                    break;
                }
                if (c2 == 1) {
                    C0149v.l(mVar, mVar2, nVar3);
                }
                nVar3 = nVar3.f3049m;
                i7++;
            }
            n nVar4 = nVar3;
            if (i7 < i3) {
                if (dVar == null) {
                    S1.b.Z("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (nVar4 == null) {
                    S1.b.Z("structuralUpdate requires a non-null tail");
                    throw null;
                }
                c0149v.j(i7, dVar, dVar3, nVar4, (d2.f6644J != null ? 1 : 0) ^ 1);
                i2 = 1;
            }
        } else {
            o oVar3 = d2.f6644J;
            if (oVar3 != null && i3 == 0) {
                for (int i8 = 0; i8 < dVar3.f2163j; i8++) {
                    nVarB = C0149v.b((m) dVar3.f2161h[i8], nVarB);
                }
                for (n nVar5 = nVar2.f3048l; nVar5 != null && nVar5 != V.a; nVar5 = nVar5.f3048l) {
                    i2 |= nVar5.f3046j;
                    nVar5.f3047k = i2;
                }
            } else if (i6 != 0) {
                if (dVar == null) {
                    dVar = new d(new m[16]);
                }
                c0149v.j(0, dVar, dVar3, nVarB, (oVar3 != null ? 1 : 0) ^ 1);
            } else {
                if (dVar == null) {
                    S1.b.Z("expected prior modifier list to be non-empty");
                    throw null;
                }
                n nVar6 = nVarB.f3049m;
                for (int i9 = 0; nVar6 != null && i9 < dVar.f2163j; i9++) {
                    nVar6 = C0149v.c(nVar6).f3049m;
                }
                D dT = d2.t();
                C0547t c0547t = dT != null ? (C0547t) dT.D.f1997c : null;
                C0547t c0547t2 = (C0547t) c0149v.f1997c;
                c0547t2.f6806v = c0547t;
                c0149v.f1998d = c0547t2;
            }
            i2 = 1;
        }
        c0149v.f2001g = dVar3;
        if (dVar != null) {
            dVar.g();
        } else {
            dVar = null;
        }
        c0149v.f2002h = dVar;
        U u2 = V.a;
        n nVar7 = u2.f3049m;
        if (nVar7 != null) {
            nVar2 = nVar7;
        }
        nVar2.f3048l = null;
        u2.f3049m = null;
        u2.f3047k = -1;
        u2.f3051o = null;
        if (nVar2 == u2) {
            S1.b.Y("trimChain did not update the head");
            throw null;
        }
        c0149v.f2000f = nVar2;
        if (i2 != 0) {
            c0149v.k();
        }
        this.E.h();
        if (this.f6653j == null && c0149v.f(512)) {
            X(this);
        }
    }

    public final void e(f0 f0Var) {
        D d2;
        if (!(this.p == null)) {
            S1.b.Y("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        D d3 = this.f6658o;
        if (d3 != null && !F1.j.a(d3.p, f0Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(f0Var);
            sb.append(") than the parent's owner(");
            D dT = t();
            sb.append(dT != null ? dT.p : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            D d4 = this.f6658o;
            sb.append(d4 != null ? d4.h(0) : null);
            S1.b.Y(sb.toString());
            throw null;
        }
        D dT2 = t();
        K k2 = this.E;
        if (dT2 == null) {
            k2.f6739r.f6722y = true;
            I i2 = k2.f6740s;
            if (i2 != null) {
                i2.f6695w = true;
            }
        }
        C0149v c0149v = this.D;
        ((Z) c0149v.f1998d).f6806v = dT2 != null ? (C0547t) dT2.D.f1997c : null;
        this.p = f0Var;
        this.f6660r = (dT2 != null ? dT2.f6660r : -1) + 1;
        o oVar = this.f6644J;
        if (oVar != null) {
            d(oVar);
        }
        this.f6644J = null;
        if (c0149v.f(8)) {
            C();
        }
        f0Var.getClass();
        D d5 = this.f6658o;
        if (d5 == null || (d2 = d5.f6653j) == null) {
            d2 = this.f6653j;
        }
        X(d2);
        if (this.f6653j == null && c0149v.f(512)) {
            X(this);
        }
        if (!this.f6648N) {
            for (n nVar = (n) c0149v.f2000f; nVar != null; nVar = nVar.f3049m) {
                nVar.y0();
            }
        }
        d dVar = (d) this.f6655l.f88i;
        int i3 = dVar.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVar.f2161h;
            int i4 = 0;
            do {
                ((D) objArr[i4]).e(f0Var);
                i4++;
            } while (i4 < i3);
        }
        if (!this.f6648N) {
            c0149v.i();
        }
        B();
        if (dT2 != null) {
            dT2.B();
        }
        Z z2 = ((C0547t) c0149v.f1997c).f6805u;
        for (Z z3 = (Z) c0149v.f1998d; !F1.j.a(z3, z2) && z3 != null; z3 = z3.f6805u) {
            z3.m1(z3.f6809y, true);
            e0 e0Var = z3.f6801L;
            if (e0Var != null) {
                e0Var.invalidate();
            }
        }
        c cVar = this.f6645K;
        if (cVar != null) {
            cVar.k(f0Var);
        }
        k2.h();
        if (this.f6648N) {
            return;
        }
        n nVar2 = (n) c0149v.f2000f;
        if ((nVar2.f3047k & 7168) != 0) {
            while (nVar2 != null) {
                int i5 = nVar2.f3046j;
                if (((i5 & 4096) != 0) | ((i5 & 1024) != 0) | ((i5 & 2048) != 0)) {
                    a0.a(nVar2);
                }
                nVar2 = nVar2.f3049m;
            }
        }
    }

    public final void f() {
        this.f6650P = this.f6649O;
        this.f6649O = 3;
        d dVarW = w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d2 = (D) objArr[i3];
                if (d2.f6649O != 3) {
                    d2.f();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void g() {
        this.f6650P = this.f6649O;
        this.f6649O = 3;
        d dVarW = w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                D d2 = (D) objArr[i3];
                if (d2.f6649O == 2) {
                    d2.g();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final String h(int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        d dVarW = w();
        int i4 = dVarW.f2163j;
        if (i4 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i5 = 0;
            do {
                sb.append(((D) objArr[i5]).h(i2 + 1));
                i5++;
            } while (i5 < i4);
        }
        String string = sb.toString();
        if (i2 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        F1.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void i() {
        E e2;
        f0 f0Var = this.p;
        if (f0Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            D dT = t();
            sb.append(dT != null ? dT.h(0) : null);
            S1.b.Z(sb.toString());
            throw null;
        }
        D dT2 = t();
        K k2 = this.E;
        if (dT2 != null) {
            dT2.z();
            dT2.B();
            k2.f6739r.f6715r = 3;
            I i2 = k2.f6740s;
            if (i2 != null) {
                i2.p = 3;
            }
        }
        E e3 = k2.f6739r.f6699A;
        e3.f6669b = true;
        e3.f6670c = false;
        e3.f6672e = false;
        e3.f6671d = false;
        e3.f6673f = false;
        e3.f6674g = false;
        e3.f6675h = null;
        I i3 = k2.f6740s;
        if (i3 != null && (e2 = i3.f6696x) != null) {
            e2.f6669b = true;
            e2.f6670c = false;
            e2.f6672e = false;
            e2.f6671d = false;
            e2.f6673f = false;
            e2.f6674g = false;
            e2.f6675h = null;
        }
        c cVar = this.f6646L;
        if (cVar != null) {
            cVar.k(f0Var);
        }
        C0149v c0149v = this.D;
        if (c0149v.f(8)) {
            C();
        }
        n nVar = (n0) c0149v.f1999e;
        for (n nVar2 = nVar; nVar2 != null; nVar2 = nVar2.f3048l) {
            if (nVar2.f3055t) {
                nVar2.F0();
            }
        }
        this.f6661s = true;
        d dVar = (d) this.f6655l.f88i;
        int i4 = dVar.f2163j;
        if (i4 > 0) {
            Object[] objArr = dVar.f2161h;
            int i5 = 0;
            do {
                ((D) objArr[i5]).i();
                i5++;
            } while (i5 < i4);
        }
        this.f6661s = false;
        while (nVar != null) {
            if (nVar.f3055t) {
                nVar.z0();
            }
            nVar = nVar.f3048l;
        }
        C0618u c0618u = (C0618u) f0Var;
        P p = c0618u.f7360O;
        z zVar = p.f6757b;
        ((T) zVar.f88i).j(this);
        ((T) zVar.f89j).j(this);
        ((d) p.f6760e.f88i).m(this);
        c0618u.f7352G = true;
        this.p = null;
        X(null);
        this.f6660r = 0;
        J j2 = k2.f6739r;
        j2.f6713o = Integer.MAX_VALUE;
        j2.f6712n = Integer.MAX_VALUE;
        j2.f6722y = false;
        I i6 = k2.f6740s;
        if (i6 != null) {
            i6.f6688o = Integer.MAX_VALUE;
            i6.f6687n = Integer.MAX_VALUE;
            i6.f6695w = false;
        }
    }

    public final void j(InterfaceC0315q interfaceC0315q, p013f0.b bVar) {
        ((Z) this.D.f1998d).I0(interfaceC0315q, bVar);
    }

    @Override // p052t0.g0
    public final boolean k() {
        return E();
    }

    public final void l() {
        if (this.f6653j != null) {
            Q(this, false, 5);
        } else {
            S(this, false, 5);
        }
        J j2 = this.E.f6739r;
        O0.a aVar = j2.p ? new O0.a(j2.f6277k) : null;
        if (aVar != null) {
            f0 f0Var = this.p;
            if (f0Var != null) {
                ((C0618u) f0Var).u(this, aVar.a);
                return;
            }
            return;
        }
        f0 f0Var2 = this.p;
        if (f0Var2 != null) {
            ((C0618u) f0Var2).t(true);
        }
    }

    public final List m() {
        I i2 = this.E.f6740s;
        F1.j.b(i2);
        K k2 = i2.E;
        k2.a.o();
        boolean z2 = i2.f6698z;
        d dVar = i2.f6697y;
        if (!z2) {
            return dVar.f();
        }
        D d2 = k2.a;
        d dVarW = d2.w();
        int i3 = dVarW.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i4 = 0;
            do {
                D d3 = (D) objArr[i4];
                if (dVar.f2163j <= i4) {
                    I i5 = d3.E.f6740s;
                    F1.j.b(i5);
                    dVar.b(i5);
                } else {
                    I i6 = d3.E.f6740s;
                    F1.j.b(i6);
                    Object[] objArr2 = dVar.f2161h;
                    Object obj = objArr2[i4];
                    objArr2[i4] = i6;
                }
                i4++;
            } while (i4 < i3);
        }
        dVar.o(d2.o().size(), dVar.f2163j);
        i2.f6698z = false;
        return dVar.f();
    }

    public final List n() {
        return this.E.f6739r.i0();
    }

    public final List o() {
        return w().f();
    }

    public final i p() {
        if (!E() || this.f6648N) {
            return null;
        }
        if (!this.D.f(8) || this.f6662t != null) {
            return this.f6662t;
        }
        u uVar = new u();
        uVar.f805h = new i();
        h0 snapshotObserver = ((C0618u) G.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f6840d, new d0(this, 7, uVar));
        i iVar = (i) uVar.f805h;
        this.f6662t = iVar;
        return iVar;
    }

    public final List q() {
        return ((d) this.f6655l.f88i).f();
    }

    public final int r() {
        int i2;
        I i3 = this.E.f6740s;
        if (i3 == null || (i2 = i3.p) == 0) {
            return 3;
        }
        return i2;
    }

    public final z s() {
        z zVar = this.f6666x;
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this, this.f6665w);
        this.f6666x = zVar2;
        return zVar2;
    }

    public final D t() {
        D d2 = this.f6658o;
        while (d2 != null && d2.f6651h) {
            d2 = d2.f6658o;
        }
        return d2;
    }

    public final String toString() {
        return M.x(this) + " children: " + o().size() + " measurePolicy: " + this.f6665w;
    }

    public final int u() {
        return this.E.f6739r.f6713o;
    }

    public final d v() {
        boolean z2 = this.f6664v;
        d dVar = this.f6663u;
        if (z2) {
            dVar.g();
            dVar.c(dVar.f2163j, w());
            dVar.p(f6636S);
            this.f6664v = false;
        }
        return dVar;
    }

    public final d w() {
        b0();
        if (this.f6654k == 0) {
            return (d) this.f6655l.f88i;
        }
        d dVar = this.f6656m;
        F1.j.b(dVar);
        return dVar;
    }

    public final void x(long j2, r rVar, boolean z2, boolean z3) {
        C0149v c0149v = this.D;
        Z z4 = (Z) c0149v.f1998d;
        K k2 = Z.f6787N;
        ((Z) c0149v.f1998d).U0(Z.f6790Q, z4.N0(j2, true), rVar, z2, z3);
    }

    public final void y(int i2, D d2) {
        if (!(d2.f6658o == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(d2);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            D d3 = d2.f6658o;
            sb.append(d3 != null ? d3.h(0) : null);
            S1.b.Y(sb.toString());
            throw null;
        }
        if (d2.p != null) {
            S1.b.Y("Cannot insert " + d2 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + d2.h(0));
            throw null;
        }
        d2.f6658o = this;
        z zVar = this.f6655l;
        ((d) zVar.f88i).a(i2, d2);
        ((a) zVar.f89j).b();
        L();
        if (d2.f6651h) {
            this.f6654k++;
        }
        D();
        f0 f0Var = this.p;
        if (f0Var != null) {
            d2.e(f0Var);
        }
        if (d2.E.f6736n > 0) {
            K k2 = this.E;
            k2.b(k2.f6736n + 1);
        }
    }

    public final void z() {
        if (this.f6642H) {
            C0149v c0149v = this.D;
            Z z2 = (C0547t) c0149v.f1997c;
            Z z3 = ((Z) c0149v.f1998d).f6806v;
            this.f6641G = null;
            while (!F1.j.a(z2, z3)) {
                if ((z2 != null ? z2.f6801L : null) != null) {
                    this.f6641G = z2;
                    break;
                }
                z2 = z2 != null ? z2.f6806v : null;
            }
        }
        Z z4 = this.f6641G;
        if (z4 != null && z4.f6801L == null) {
            S1.b.Z("layer was not set");
            throw null;
        }
        if (z4 != null) {
            z4.W0();
            return;
        }
        D dT = t();
        if (dT != null) {
            dT.z();
        }
    }

    public D(int i2, boolean z2) {
        this.f6651h = z2;
        this.f6652i = i2;
        this.f6655l = new z(new d(new D[16]), 15, new y(this, 26));
        this.f6663u = new d(new D[16]);
        this.f6664v = true;
        this.f6665w = f6634Q;
        this.f6667y = G.a;
        this.f6668z = O0.k.f2388h;
        this.f6637A = f6635R;
        InterfaceC0155y.a.getClass();
        this.f6638B = C0153x.f2033b;
        this.f6649O = 3;
        this.f6650P = 3;
        this.D = new C0149v(this);
        this.E = new K(this);
        this.f6642H = true;
        this.f6643I = l.f3043b;
    }
}
