package p052t0;

import A.y;
import C0.C0037a;
import E1.c;
import F1.j;
import H1.a;
import J.C0149v;
import L.d;
import O0.h;
import O0.k;
import T.g;
import V.n;
import java.util.LinkedHashMap;
import p003b0.b;
import p003b0.f;
import p006c0.B;
import p006c0.C0305g;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p006c0.S;
import p006c0.z;
import p046r0.F;
import p046r0.G;
import p046r0.I;
import p046r0.V;
import p046r0.r;
import p053t1.m;
import p055u0.C0618u;
import p055u0.M;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z extends M implements G, r, g0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final K f6787N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C0548u f6788O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final float[] f6789P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final C0532d f6790Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final C0532d f6791R;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public k f6792A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public I f6794C;
    public LinkedHashMap D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f6795F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public b f6796G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C0548u f6797H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f6800K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public e0 f6801L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p013f0.b f6802M;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final D f6803s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6804t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Z f6805u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Z f6806v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6807w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6808x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f6809y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public O0.b f6810z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f6793B = 0.8f;
    public long E = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0037a f6798I = new C0037a(this, 11);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final y f6799J = new y(this, 29);

    static {
        K k2 = new K();
        k2.f4393i = 1.0f;
        k2.f4394j = 1.0f;
        k2.f4395k = 1.0f;
        long j2 = z.a;
        k2.f4399o = j2;
        k2.p = j2;
        k2.f4403t = 8.0f;
        k2.f4404u = S.f4429b;
        k2.f4405v = p006c0.I.a;
        k2.f4407x = 0;
        k2.f4408y = 9205357640488583168L;
        k2.f4409z = a.a();
        k2.f4390A = k.f2388h;
        f6787N = k2;
        f6788O = new C0548u();
        f6789P = B.a();
        f6790Q = new C0532d(1);
        f6791R = new C0532d(2);
    }

    public Z(D d2) {
        this.f6803s = d2;
        this.f6810z = d2.f6667y;
        this.f6792A = d2.f6668z;
    }

    public static Z i1(r rVar) {
        Z z2;
        F f2 = rVar instanceof F ? (F) rVar : null;
        if (f2 != null && (z2 = f2.f6268h.f6749s) != null) {
            return z2;
        }
        j.c(rVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (Z) rVar;
    }

    @Override // p046r0.r
    public final long A(long j2) {
        long jM = m(j2);
        C0618u c0618u = (C0618u) G.a(this.f6803s);
        c0618u.C();
        return B.b(jM, c0618u.f7365T);
    }

    @Override // p052t0.M
    public final M A0() {
        return this.f6806v;
    }

    @Override // p052t0.M
    public final long B0() {
        return this.E;
    }

    @Override // p046r0.r
    public final long C(long j2) {
        if (Q0().f3055t) {
            return Y0(V.g(this), ((C0618u) G.a(this.f6803s)).F(j2));
        }
        S1.b.Y("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p052t0.M
    public final void D0() {
        p013f0.b bVar = this.f6802M;
        if (bVar != null) {
            d1(this.E, this.f6795F, bVar);
        } else {
            c0(this.E, this.f6795F, this.f6809y);
        }
    }

    @Override // O0.b
    public final float E() {
        return this.f6803s.f6667y.E();
    }

    public final void E0(Z z2, b bVar, boolean z3) {
        if (z2 == this) {
            return;
        }
        Z z4 = this.f6806v;
        if (z4 != null) {
            z4.E0(z2, bVar, z3);
        }
        long j2 = this.E;
        float f2 = (int) (j2 >> 32);
        bVar.a -= f2;
        bVar.f4363c -= f2;
        float f3 = (int) (j2 & 4294967295L);
        bVar.f4362b -= f3;
        bVar.f4364d -= f3;
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            e0Var.b(bVar, true);
            if (this.f6808x && z3) {
                long j3 = this.f6276j;
                bVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
            }
        }
    }

    public final long F0(Z z2, long j2) {
        if (z2 == this) {
            return j2;
        }
        Z z3 = this.f6806v;
        return (z3 == null || j.a(z2, z3)) ? N0(j2, true) : N0(z3.F0(z2, j2), true);
    }

    public final long G0(long j2) {
        return S1.b.y(Math.max(0.0f, (f.d(j2) - X()) / 2.0f), Math.max(0.0f, (f.b(j2) - ((int) (this.f6276j & 4294967295L))) / 2.0f));
    }

    public final float H0(long j2, long j3) {
        if (X() >= f.d(j3) && ((int) (this.f6276j & 4294967295L)) >= f.b(j3)) {
            return Float.POSITIVE_INFINITY;
        }
        long jG0 = G0(j3);
        float fD = f.d(jG0);
        float fB = f.b(jG0);
        float fD2 = p003b0.c.d(j2);
        float fMax = Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - X());
        float fE = p003b0.c.e(j2);
        long jV = S1.b.v(fMax, Math.max(0.0f, fE < 0.0f ? -fE : fE - ((int) (this.f6276j & 4294967295L))));
        if ((fD <= 0.0f && fB <= 0.0f) || p003b0.c.d(jV) > fD || p003b0.c.e(jV) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void I0(InterfaceC0315q interfaceC0315q, p013f0.b bVar) {
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            e0Var.k(interfaceC0315q, bVar);
            return;
        }
        long j2 = this.E;
        float f2 = (int) (j2 >> 32);
        float f3 = (int) (j2 & 4294967295L);
        interfaceC0315q.q(f2, f3);
        K0(interfaceC0315q, bVar);
        interfaceC0315q.q(-f2, -f3);
    }

    public final void J0(InterfaceC0315q interfaceC0315q, C0305g c0305g) {
        long j2 = this.f6276j;
        interfaceC0315q.getClass();
        interfaceC0315q.s(0.5f, 0.5f, ((int) (j2 >> 32)) - 0.5f, ((int) (j2 & 4294967295L)) - 0.5f, c0305g);
    }

    public final void K0(InterfaceC0315q interfaceC0315q, p013f0.b bVar) {
        n nVarR0 = R0(4);
        if (nVarR0 == null) {
            c1(interfaceC0315q, bVar);
            return;
        }
        D d2 = this.f6803s;
        d2.getClass();
        F sharedDrawScope = ((C0618u) G.a(d2)).getSharedDrawScope();
        long jS = K1.j.S(this.f6276j);
        sharedDrawScope.getClass();
        d dVar = null;
        while (nVarR0 != null) {
            if (nVarR0 instanceof InterfaceC0543o) {
                sharedDrawScope.b(interfaceC0315q, jS, this, (InterfaceC0543o) nVarR0, bVar);
            } else if ((nVarR0.f3046j & 4) != 0 && (nVarR0 instanceof AbstractC0541m)) {
                int i2 = 0;
                for (n nVar = ((AbstractC0541m) nVarR0).f6854v; nVar != null; nVar = nVar.f3049m) {
                    if ((nVar.f3046j & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nVarR0 = nVar;
                        } else {
                            if (dVar == null) {
                                dVar = new d(new n[16]);
                            }
                            if (nVarR0 != null) {
                                dVar.b(nVarR0);
                                nVarR0 = null;
                            }
                            dVar.b(nVar);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nVarR0 = AbstractC0534f.f(dVar);
        }
    }

    public abstract void L0();

    @Override // p046r0.r
    public final boolean M() {
        return Q0().f3055t;
    }

    public final Z M0(Z z2) {
        D dT = z2.f6803s;
        D d2 = this.f6803s;
        if (dT == d2) {
            n nVarQ0 = z2.Q0();
            n nVar = Q0().f3044h;
            if (!nVar.f3055t) {
                S1.b.Y("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (n nVar2 = nVar.f3048l; nVar2 != null; nVar2 = nVar2.f3048l) {
                if ((nVar2.f3046j & 2) != 0 && nVar2 == nVarQ0) {
                    return z2;
                }
            }
            return this;
        }
        while (dT.f6660r > d2.f6660r) {
            dT = dT.t();
            j.b(dT);
        }
        D dT2 = d2;
        while (dT2.f6660r > dT.f6660r) {
            dT2 = dT2.t();
            j.b(dT2);
        }
        while (dT != dT2) {
            dT = dT.t();
            dT2 = dT2.t();
            if (dT == null || dT2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (dT2 == d2) {
            return this;
        }
        return dT == z2.f6803s ? z2 : (C0547t) dT.D.f1997c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // p046r0.P, p046r0.G
    public final Object N() {
        D d2 = this.f6803s;
        if (!d2.D.f(64)) {
            return null;
        }
        Q0();
        Object objL = null;
        for (n nVar = (n0) d2.D.f1999e; nVar != null; nVar = nVar.f3048l) {
            if ((nVar.f3046j & 64) != 0) {
                ?? F2 = nVar;
                ?? dVar = 0;
                while (F2 != 0) {
                    if (F2 instanceof i0) {
                        objL = ((i0) F2).L(objL);
                    } else if ((F2.f3046j & 64) != 0 && (F2 instanceof AbstractC0541m)) {
                        n nVar2 = ((AbstractC0541m) F2).f6854v;
                        int i2 = 0;
                        F2 = F2;
                        dVar = dVar;
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 64) != 0) {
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
        }
        return objL;
    }

    public final long N0(long j2, boolean z2) {
        if (z2 || !this.f6744m) {
            long j3 = this.E;
            j2 = S1.b.v(p003b0.c.d(j2) - ((int) (j3 >> 32)), p003b0.c.e(j2) - ((int) (j3 & 4294967295L)));
        }
        e0 e0Var = this.f6801L;
        return e0Var != null ? e0Var.h(j2, true) : j2;
    }

    @Override // p046r0.r
    public final void O(float[] fArr) {
        f0 f0VarA = G.a(this.f6803s);
        l1(i1(V.g(this)), fArr);
        C0618u c0618u = (C0618u) f0VarA;
        c0618u.C();
        B.g(fArr, c0618u.f7365T);
        float fD = p003b0.c.d(c0618u.f7369a0);
        float fE = p003b0.c.e(c0618u.f7369a0);
        float[] fArr2 = c0618u.f7364S;
        B.d(fArr2);
        B.h(fArr2, fD, fE, 0.0f);
        M.v(fArr, fArr2);
    }

    public abstract N O0();

    public final long P0() {
        return this.f6810z.f0(this.f6803s.f6637A.d());
    }

    public abstract n Q0();

    public final n R0(int i2) {
        boolean zH = a0.h(i2);
        n nVarQ0 = Q0();
        if (!zH && (nVarQ0 = nVarQ0.f3048l) == null) {
            return null;
        }
        for (n nVarS0 = S0(zH); nVarS0 != null && (nVarS0.f3047k & i2) != 0; nVarS0 = nVarS0.f3049m) {
            if ((nVarS0.f3046j & i2) != 0) {
                return nVarS0;
            }
            if (nVarS0 == nVarQ0) {
                return null;
            }
        }
        return null;
    }

    public final n S0(boolean z2) {
        n nVarQ0;
        C0149v c0149v = this.f6803s.D;
        if (((Z) c0149v.f1998d) == this) {
            return (n) c0149v.f2000f;
        }
        if (z2) {
            Z z3 = this.f6806v;
            if (z3 != null && (nVarQ0 = z3.Q0()) != null) {
                return nVarQ0.f3049m;
            }
        } else {
            Z z4 = this.f6806v;
            if (z4 != null) {
                return z4.Q0();
            }
        }
        return null;
    }

    @Override // p046r0.r
    public final r T() {
        if (Q0().f3055t) {
            Z0();
            return ((Z) this.f6803s.D.f1998d).f6806v;
        }
        S1.b.Y("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [V.n] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void T0(n nVar, C0532d c0532d, long j2, r rVar, boolean z2, boolean z3) {
        if (nVar == null) {
            V0(c0532d, j2, rVar, z2, z3);
            return;
        }
        rVar.b(nVar, -1.0f, z3, new W(this, nVar, c0532d, j2, rVar, z2, z3));
        Z z4 = nVar.f3051o;
        if (z4 != null) {
            n nVarS0 = z4.S0(a0.h(16));
            if (nVarS0 != null && nVarS0.f3055t) {
                n nVar2 = nVarS0.f3044h;
                if (!nVar2.f3055t) {
                    S1.b.Y("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((nVar2.f3047k & 16) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f3046j & 16) != 0) {
                            ?? F2 = nVar2;
                            ?? dVar = 0;
                            while (F2 != 0) {
                                if (F2 instanceof k0) {
                                    if (((k0) F2).R()) {
                                        return;
                                    }
                                } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar3 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f3046j & 16) != 0) {
                                            i2++;
                                            dVar = dVar;
                                            if (i2 == 1) {
                                                F2 = nVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f3049m;
                                        F2 = F2;
                                        dVar = dVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar);
                            }
                        }
                        nVar2 = nVar2.f3049m;
                    }
                }
            }
            rVar.f6870l = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        if (p052t0.AbstractC0534f.h(r20.a(), p052t0.AbstractC0534f.a(r14, r22)) > 0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U0(p052t0.C0532d r17, long r18, p052t0.r r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p052t0.Z.U0(t0.d, long, t0.r, boolean, boolean):void");
    }

    public void V0(C0532d c0532d, long j2, r rVar, boolean z2, boolean z3) {
        Z z4 = this.f6805u;
        if (z4 != null) {
            z4.U0(c0532d, z4.N0(j2, true), rVar, z2, z3);
        }
    }

    public final void W0() {
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            e0Var.invalidate();
            return;
        }
        Z z2 = this.f6806v;
        if (z2 != null) {
            z2.W0();
        }
    }

    public final boolean X0() {
        if (this.f6801L != null && this.f6793B <= 0.0f) {
            return true;
        }
        Z z2 = this.f6806v;
        if (z2 != null) {
            return z2.X0();
        }
        return false;
    }

    public final long Y0(r rVar, long j2) {
        if (rVar instanceof F) {
            ((F) rVar).f6268h.f6749s.Z0();
            return ((F) rVar).c(this, j2 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        Z zI1 = i1(rVar);
        zI1.Z0();
        Z zM0 = M0(zI1);
        while (zI1 != zM0) {
            j2 = zI1.j1(j2, true);
            zI1 = zI1.f6806v;
            j.b(zI1);
        }
        return F0(zM0, j2);
    }

    public final void Z0() {
        K k2 = this.f6803s.E;
        int i2 = k2.a.E.f6725c;
        if (i2 == 3 || i2 == 4) {
            if (k2.f6739r.D) {
                k2.e(true);
            } else {
                k2.d(true);
            }
        }
        if (i2 == 4) {
            I i3 = k2.f6740s;
            if (i3 == null || !i3.f6683A) {
                k2.f(true);
            } else {
                k2.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v7, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void a1() {
        n nVarQ0;
        n nVarS0 = S0(a0.h(128));
        if (nVarS0 == null || (nVarS0.f3044h.f3047k & 128) == 0) {
            return;
        }
        g gVarC = T.r.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = T.r.d(gVarC);
        try {
            boolean zH = a0.h(128);
            if (!zH) {
                nVarQ0 = Q0().f3048l;
                if (nVarQ0 == null) {
                }
            }
            nVarQ0 = Q0();
            for (n nVarS1 = S0(zH); nVarS1 != null && (nVarS1.f3047k & 128) != 0; nVarS1 = nVarS1.f3049m) {
                if ((nVarS1.f3046j & 128) != 0) {
                    ?? dVar = 0;
                    ?? F2 = nVarS1;
                    while (F2 != 0) {
                        if (F2 instanceof InterfaceC0549v) {
                            ((InterfaceC0549v) F2).X(this.f6276j);
                        } else if ((F2.f3046j & 128) != 0 && (F2 instanceof AbstractC0541m)) {
                            n nVar = ((AbstractC0541m) F2).f6854v;
                            int i2 = 0;
                            F2 = F2;
                            dVar = dVar;
                            while (nVar != null) {
                                if ((nVar.f3046j & 128) != 0) {
                                    i2++;
                                    dVar = dVar;
                                    if (i2 == 1) {
                                        F2 = nVar;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (F2 != 0) {
                                            dVar.b(F2);
                                            F2 = 0;
                                        }
                                        dVar.b(nVar);
                                    }
                                }
                                nVar = nVar.f3049m;
                                F2 = F2;
                                dVar = dVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        F2 = AbstractC0534f.f(dVar);
                    }
                }
                if (nVarS1 != nVarQ0) {
                }
            }
        } finally {
            T.r.f(gVarC, gVarD, cVarF);
        }
    }

    @Override // p046r0.r
    public final void b(r rVar, float[] fArr) {
        Z zI1 = i1(rVar);
        zI1.Z0();
        Z zM0 = M0(zI1);
        B.d(fArr);
        zI1.l1(zM0, fArr);
        k1(zM0, fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b1() {
        boolean zH = a0.h(128);
        n nVarQ0 = Q0();
        if (!zH && (nVarQ0 = nVarQ0.f3048l) == null) {
            return;
        }
        for (n nVarS0 = S0(zH); nVarS0 != null && (nVarS0.f3047k & 128) != 0; nVarS0 = nVarS0.f3049m) {
            if ((nVarS0.f3046j & 128) != 0) {
                ?? F2 = nVarS0;
                ?? dVar = 0;
                while (F2 != 0) {
                    if (F2 instanceof InterfaceC0549v) {
                        ((InterfaceC0549v) F2).M(this);
                    } else if ((F2.f3046j & 128) != 0 && (F2 instanceof AbstractC0541m)) {
                        n nVar = ((AbstractC0541m) F2).f6854v;
                        int i2 = 0;
                        F2 = F2;
                        dVar = dVar;
                        while (nVar != null) {
                            if ((nVar.f3046j & 128) != 0) {
                                i2++;
                                dVar = dVar;
                                if (i2 == 1) {
                                    F2 = nVar;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new n[16]);
                                    }
                                    if (F2 != 0) {
                                        dVar.b(F2);
                                        F2 = 0;
                                    }
                                    dVar.b(nVar);
                                }
                            }
                            nVar = nVar.f3049m;
                            F2 = F2;
                            dVar = dVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    F2 = AbstractC0534f.f(dVar);
                }
            }
            if (nVarS0 == nVarQ0) {
                return;
            }
        }
    }

    public abstract void c1(InterfaceC0315q interfaceC0315q, p013f0.b bVar);

    @Override // p046r0.r
    public final p003b0.d d(r rVar, boolean z2) {
        if (!Q0().f3055t) {
            S1.b.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!rVar.M()) {
            S1.b.Y("LayoutCoordinates " + rVar + " is not attached!");
            throw null;
        }
        Z zI1 = i1(rVar);
        zI1.Z0();
        Z zM0 = M0(zI1);
        b bVar = this.f6796G;
        if (bVar == null) {
            bVar = new b();
            bVar.a = 0.0f;
            bVar.f4362b = 0.0f;
            bVar.f4363c = 0.0f;
            bVar.f4364d = 0.0f;
            this.f6796G = bVar;
        }
        bVar.a = 0.0f;
        bVar.f4362b = 0.0f;
        bVar.f4363c = (int) (rVar.i() >> 32);
        bVar.f4364d = (int) (rVar.i() & 4294967295L);
        while (zI1 != zM0) {
            zI1.f1(bVar, z2, false);
            if (bVar.b()) {
                return p003b0.d.f4365e;
            }
            zI1 = zI1.f6806v;
            j.b(zI1);
        }
        E0(zM0, bVar, z2);
        return new p003b0.d(bVar.a, bVar.f4362b, bVar.f4363c, bVar.f4364d);
    }

    public abstract void d1(long j2, float f2, p013f0.b bVar);

    public final void e1(long j2, float f2, c cVar, p013f0.b bVar) {
        D d2 = this.f6803s;
        if (bVar == null) {
            if (this.f6802M != null) {
                this.f6802M = null;
                m1(null, false);
            }
            m1(cVar, false);
        } else {
            if (cVar != null) {
                S1.b.X("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.f6802M != bVar) {
                this.f6802M = null;
                m1(null, false);
                this.f6802M = bVar;
            }
            if (this.f6801L == null) {
                C0618u c0618u = (C0618u) G.a(d2);
                C0037a c0037a = this.f6798I;
                y yVar = this.f6799J;
                e0 e0VarK = c0618u.k(c0037a, yVar, bVar);
                e0VarK.l(this.f6276j);
                e0VarK.i(j2);
                this.f6801L = e0VarK;
                d2.f6642H = true;
                yVar.b();
            }
        }
        if (!h.a(this.E, j2)) {
            this.E = j2;
            d2.E.f6739r.q0();
            e0 e0Var = this.f6801L;
            if (e0Var != null) {
                e0Var.i(j2);
            } else {
                Z z2 = this.f6806v;
                if (z2 != null) {
                    z2.W0();
                }
            }
            M.C0(this);
            f0 f0Var = d2.p;
            if (f0Var != null) {
                ((C0618u) f0Var).y(d2);
            }
        }
        this.f6795F = f2;
        if (this.f6746o) {
            return;
        }
        k0(new j0(z0(), this));
    }

    public final void f1(b bVar, boolean z2, boolean z3) {
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            if (this.f6808x) {
                if (z3) {
                    long jP0 = P0();
                    float fD = f.d(jP0) / 2.0f;
                    float fB = f.b(jP0) / 2.0f;
                    long j2 = this.f6276j;
                    bVar.a(-fD, -fB, ((int) (j2 >> 32)) + fD, ((int) (j2 & 4294967295L)) + fB);
                } else if (z2) {
                    long j3 = this.f6276j;
                    bVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            e0Var.b(bVar, false);
        }
        long j4 = this.E;
        float f2 = (int) (j4 >> 32);
        bVar.a += f2;
        bVar.f4363c += f2;
        float f3 = (int) (j4 & 4294967295L);
        bVar.f4362b += f3;
        bVar.f4364d += f3;
    }

    @Override // O0.b
    public final float g() {
        return this.f6803s.f6667y.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void g1(I i2) {
        Z z2;
        I i3 = this.f6794C;
        if (i2 != i3) {
            this.f6794C = i2;
            D d2 = this.f6803s;
            if (i3 == null || i2.d() != i3.d() || i2.e() != i3.e()) {
                int iD = i2.d();
                int iE = i2.e();
                e0 e0Var = this.f6801L;
                if (e0Var != null) {
                    e0Var.l(K1.j.d(iD, iE));
                } else if (d2.F() && (z2 = this.f6806v) != null) {
                    z2.W0();
                }
                e0(K1.j.d(iD, iE));
                if (this.f6809y != null) {
                    n1(false);
                }
                boolean zH = a0.h(4);
                n nVarQ0 = Q0();
                if (zH || (nVarQ0 = nVarQ0.f3048l) != null) {
                    for (n nVarS0 = S0(zH); nVarS0 != null && (nVarS0.f3047k & 4) != 0; nVarS0 = nVarS0.f3049m) {
                        if ((nVarS0.f3046j & 4) != 0) {
                            ?? F2 = nVarS0;
                            ?? dVar = 0;
                            while (F2 != 0) {
                                if (F2 instanceof InterfaceC0543o) {
                                    ((InterfaceC0543o) F2).N();
                                } else if ((F2.f3046j & 4) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar = ((AbstractC0541m) F2).f6854v;
                                    int i4 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar != null) {
                                        if ((nVar.f3046j & 4) != 0) {
                                            i4++;
                                            dVar = dVar;
                                            if (i4 == 1) {
                                                F2 = nVar;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar.b(nVar);
                                            }
                                        }
                                        nVar = nVar.f3049m;
                                        F2 = F2;
                                        dVar = dVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar);
                            }
                        }
                        if (nVarS0 == nVarQ0) {
                            break;
                        }
                    }
                }
                f0 f0Var = d2.p;
                if (f0Var != null) {
                    ((C0618u) f0Var).y(d2);
                }
            }
            LinkedHashMap linkedHashMap = this.D;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!i2.a().isEmpty())) || j.a(i2.a(), this.D)) {
                return;
            }
            d2.E.f6739r.f6699A.g();
            LinkedHashMap linkedHashMap2 = this.D;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.D = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i2.a());
        }
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6803s.f6668z;
    }

    public final void h1(n nVar, C0532d c0532d, long j2, r rVar, boolean z2, boolean z3, float f2) {
        if (nVar == null) {
            V0(c0532d, j2, rVar, z2, z3);
            return;
        }
        if (!c0532d.d(nVar)) {
            h1(AbstractC0534f.e(nVar, c0532d.c()), c0532d, j2, rVar, z2, z3, f2);
            return;
        }
        X x2 = new X(this, nVar, c0532d, j2, rVar, z2, z3, f2, 1);
        if (rVar.f6868j == m.Z(rVar)) {
            rVar.b(nVar, f2, z3, x2);
            if (rVar.f6868j + 1 == m.Z(rVar)) {
                rVar.c();
                return;
            }
            return;
        }
        long jA = rVar.a();
        int i2 = rVar.f6868j;
        rVar.f6868j = m.Z(rVar);
        rVar.b(nVar, f2, z3, x2);
        if (rVar.f6868j + 1 < m.Z(rVar) && AbstractC0534f.h(jA, rVar.a()) > 0) {
            int i3 = rVar.f6868j + 1;
            int i4 = i2 + 1;
            Object[] objArr = rVar.f6866h;
            p053t1.k.W(objArr, objArr, i4, i3, rVar.f6869k);
            long[] jArr = rVar.f6867i;
            int i5 = rVar.f6869k;
            j.e(jArr, "<this>");
            System.arraycopy(jArr, i3, jArr, i4, i5 - i3);
            rVar.f6868j = ((rVar.f6869k + i2) - rVar.f6868j) - 1;
        }
        rVar.c();
        rVar.f6868j = i2;
    }

    @Override // p046r0.r
    public final long i() {
        return this.f6276j;
    }

    public final long j1(long j2, boolean z2) {
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            j2 = e0Var.h(j2, false);
        }
        if (!z2 && this.f6744m) {
            return j2;
        }
        long j3 = this.E;
        return S1.b.v(p003b0.c.d(j2) + ((int) (j3 >> 32)), p003b0.c.e(j2) + ((int) (4294967295L & j3)));
    }

    @Override // p052t0.g0
    public final boolean k() {
        return (this.f6801L == null || this.f6807w || !this.f6803s.E()) ? false : true;
    }

    public final void k1(Z z2, float[] fArr) {
        if (j.a(z2, this)) {
            return;
        }
        Z z3 = this.f6806v;
        j.b(z3);
        z3.k1(z2, fArr);
        if (!h.a(this.E, 0L)) {
            float[] fArr2 = f6789P;
            B.d(fArr2);
            long j2 = this.E;
            B.h(fArr2, -((int) (j2 >> 32)), -((int) (j2 & 4294967295L)), 0.0f);
            B.g(fArr, fArr2);
        }
        e0 e0Var = this.f6801L;
        if (e0Var != null) {
            e0Var.c(fArr);
        }
    }

    public final void l1(Z z2, float[] fArr) {
        while (!this.equals(z2)) {
            e0 e0Var = this.f6801L;
            if (e0Var != null) {
                e0Var.d(fArr);
            }
            long j2 = this.E;
            if (!h.a(j2, 0L)) {
                float[] fArr2 = f6789P;
                B.d(fArr2);
                B.h(fArr2, (int) (j2 >> 32), (int) (j2 & 4294967295L), 0.0f);
                B.g(fArr, fArr2);
            }
            this = this.f6806v;
            j.b(this);
        }
    }

    @Override // p046r0.r
    public final long m(long j2) {
        if (!Q0().f3055t) {
            S1.b.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        Z0();
        while (this != null) {
            j2 = this.j1(j2, true);
            this = this.f6806v;
        }
        return j2;
    }

    public final void m1(c cVar, boolean z2) {
        f0 f0Var;
        if (!(cVar == null || this.f6802M == null)) {
            S1.b.X("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        D d2 = this.f6803s;
        boolean z3 = (!z2 && this.f6809y == cVar && j.a(this.f6810z, d2.f6667y) && this.f6792A == d2.f6668z) ? false : true;
        this.f6810z = d2.f6667y;
        this.f6792A = d2.f6668z;
        boolean zE = d2.E();
        y yVar = this.f6799J;
        if (!zE || cVar == null) {
            this.f6809y = null;
            e0 e0Var = this.f6801L;
            if (e0Var != null) {
                e0Var.g();
                d2.f6642H = true;
                yVar.b();
                if (Q0().f3055t && (f0Var = d2.p) != null) {
                    ((C0618u) f0Var).y(d2);
                }
            }
            this.f6801L = null;
            this.f6800K = false;
            return;
        }
        this.f6809y = cVar;
        if (this.f6801L != null) {
            if (z3) {
                n1(true);
                return;
            }
            return;
        }
        e0 e0VarK = ((C0618u) G.a(d2)).k(this.f6798I, yVar, null);
        e0VarK.l(this.f6276j);
        e0VarK.i(this.E);
        this.f6801L = e0VarK;
        n1(true);
        d2.f6642H = true;
        yVar.b();
    }

    public final void n1(boolean z2) {
        f0 f0Var;
        if (this.f6802M != null) {
            return;
        }
        e0 e0Var = this.f6801L;
        if (e0Var == null) {
            if (this.f6809y == null) {
                return;
            }
            S1.b.Y("null layer with a non-null layerBlock");
            throw null;
        }
        c cVar = this.f6809y;
        if (cVar == null) {
            S1.b.Z("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        K k2 = f6787N;
        k2.e(1.0f);
        k2.f(1.0f);
        k2.a(1.0f);
        if (k2.f4396l != 0.0f) {
            k2.f4392h |= 8;
            k2.f4396l = 0.0f;
        }
        if (k2.f4397m != 0.0f) {
            k2.f4392h |= 16;
            k2.f4397m = 0.0f;
        }
        k2.h(0.0f);
        long j2 = z.a;
        k2.b(j2);
        k2.k(j2);
        if (k2.f4400q != 0.0f) {
            k2.f4392h |= 256;
            k2.f4400q = 0.0f;
        }
        if (k2.f4401r != 0.0f) {
            k2.f4392h |= 512;
            k2.f4401r = 0.0f;
        }
        if (k2.f4402s != 0.0f) {
            k2.f4392h |= 1024;
            k2.f4402s = 0.0f;
        }
        if (k2.f4403t != 8.0f) {
            k2.f4392h |= 2048;
            k2.f4403t = 8.0f;
        }
        k2.m(S.f4429b);
        k2.i(p006c0.I.a);
        k2.d(false);
        if (!j.a(null, null)) {
            k2.f4392h |= 131072;
        }
        if (!p006c0.I.o(k2.f4407x, 0)) {
            k2.f4392h |= 32768;
            k2.f4407x = 0;
        }
        k2.f4408y = 9205357640488583168L;
        k2.f4391B = null;
        k2.f4392h = 0;
        D d2 = this.f6803s;
        k2.f4409z = d2.f6667y;
        k2.f4390A = d2.f6668z;
        k2.f4408y = K1.j.S(this.f6276j);
        ((C0618u) G.a(d2)).getSnapshotObserver().a(this, C0533e.f6822m, new Y(cVar, 0));
        C0548u c0548u = this.f6797H;
        if (c0548u == null) {
            c0548u = new C0548u();
            this.f6797H = c0548u;
        }
        c0548u.a = k2.f4393i;
        c0548u.f6876b = k2.f4394j;
        c0548u.f6877c = k2.f4396l;
        c0548u.f6878d = k2.f4397m;
        c0548u.f6879e = k2.f4400q;
        c0548u.f6880f = k2.f4401r;
        c0548u.f6881g = k2.f4402s;
        c0548u.f6882h = k2.f4403t;
        c0548u.f6883i = k2.f4404u;
        e0Var.a(k2);
        this.f6808x = k2.f4406w;
        this.f6793B = k2.f4395k;
        if (!z2 || (f0Var = d2.p) == null) {
            return;
        }
        ((C0618u) f0Var).y(d2);
    }

    @Override // p046r0.r
    public final long o(long j2) {
        if (!Q0().f3055t) {
            S1.b.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        r rVarG = V.g(this);
        C0618u c0618u = (C0618u) G.a(this.f6803s);
        c0618u.C();
        return Y0(rVarG, p003b0.c.g(B.b(j2, c0618u.f7366U), rVarG.m(0L)));
    }

    public final boolean o1(long j2) {
        long j3 = 9187343241974906880L ^ (j2 & 9187343241974906880L);
        if (((~j3) & (j3 - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        e0 e0Var = this.f6801L;
        return e0Var == null || !this.f6808x || e0Var.f(j2);
    }

    @Override // p052t0.M
    public final M q0() {
        return this.f6805u;
    }

    @Override // p052t0.M
    public final r w0() {
        return this;
    }

    @Override // p052t0.M
    public final boolean x0() {
        return this.f6794C != null;
    }

    @Override // p052t0.M
    public final D y0() {
        return this.f6803s;
    }

    @Override // p046r0.r
    public final long z(r rVar, long j2) {
        return Y0(rVar, j2);
    }

    @Override // p052t0.M
    public final I z0() {
        I i2 = this.f6794C;
        if (i2 != null) {
            return i2;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }
}
