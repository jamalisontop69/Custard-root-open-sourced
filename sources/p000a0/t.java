package p000a0;

import C.T;
import C.d0;
import F1.j;
import F1.u;
import J.C0149v;
import M1.C0183q;
import S1.b;
import V.n;
import p021i.y;
import p049s0.d;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.InterfaceC0539k;
import p052t0.Z;
import p052t0.b0;
import p052t0.f0;
import p052t0.n0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class t extends n implements InterfaceC0539k, b0, d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3970u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3971v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public s f3972w;

    public static final boolean K0(t tVar) {
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            b.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        L.d dVar = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.l()) {
            n nVar3 = (n) dVar.n(dVar.f2163j - 1);
            if ((nVar3.f3047k & 1024) != 0) {
                for (n nVar4 = nVar3; nVar4 != null; nVar4 = nVar4.f3049m) {
                    if ((nVar4.f3046j & 1024) != 0) {
                        L.d dVar2 = null;
                        n nVarF = nVar4;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                if (tVar2.f3972w != null) {
                                    int iOrdinal = tVar2.J0().ordinal();
                                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                        return true;
                                    }
                                    if (iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C0183q();
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i2 = 0;
                                for (n nVar5 = ((AbstractC0541m) nVarF).f6854v; nVar5 != null; nVar5 = nVar5.f3049m) {
                                    if ((nVar5.f3046j & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarF = nVar5;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar2.b(nVar5);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                    }
                }
            }
            AbstractC0534f.b(dVar, nVar3);
        }
        return false;
    }

    public static final boolean L0(t tVar) {
        C0149v c0149v;
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(tVar);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 1024) != 0) {
                        n nVarF = nVar2;
                        L.d dVar = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                if (tVar2.f3972w != null) {
                                    int iOrdinal = tVar2.J0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C0183q();
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i2 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // V.n
    public final void B0() {
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0) {
            ((androidx.compose.ui.focus.b) ((C0618u) AbstractC0534f.u(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        } else if (iOrdinal == 1) {
            T tF = d.F(this);
            try {
                if (tF.f310b) {
                    T.a(tF);
                }
                tF.f310b = true;
                N0(s.f3968j);
                T.b(tF);
            } catch (Throwable th) {
                T.b(tF);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((androidx.compose.ui.focus.b) ((C0618u) AbstractC0534f.u(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        }
        this.f3972w = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [V.n] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final l I0() {
        C0149v c0149v;
        l lVar = new l();
        lVar.a = true;
        p pVar = p.f3963b;
        lVar.f3952b = pVar;
        lVar.f3953c = pVar;
        lVar.f3954d = pVar;
        lVar.f3955e = pVar;
        lVar.f3956f = pVar;
        lVar.f3957g = pVar;
        lVar.f3958h = pVar;
        lVar.f3959i = pVar;
        lVar.f3960j = i.f3945k;
        lVar.f3961k = i.f3946l;
        n nVar = this.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        D dT = AbstractC0534f.t(this);
        n nVar2 = nVar;
        loop0: while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 3072) != 0) {
                while (nVar2 != null) {
                    int i2 = nVar2.f3046j;
                    if ((i2 & 3072) != 0) {
                        if (nVar2 != nVar && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? F2 = nVar2;
                            ?? dVar = 0;
                            while (F2 != 0) {
                                if (F2 instanceof n) {
                                    ((n) F2).k0(lVar);
                                } else if ((F2.f3046j & 2048) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar3 = ((AbstractC0541m) F2).f6854v;
                                    int i3 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f3046j & 2048) != 0) {
                                            i3++;
                                            dVar = dVar;
                                            if (i3 == 1) {
                                                F2 = nVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new n[16]);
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
                                    if (i3 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar);
                            }
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return lVar;
    }

    public final s J0() {
        s sVar;
        D d2;
        f0 f0Var;
        h focusOwner;
        Z z2 = this.f3044h.f3051o;
        T t2 = (z2 == null || (d2 = z2.f6803s) == null || (f0Var = d2.p) == null || (focusOwner = ((C0618u) f0Var).getFocusOwner()) == null) ? null : ((androidx.compose.ui.focus.b) focusOwner).f4174h;
        if (t2 != null && (sVar = (s) ((y) t2.f311c).e(this)) != null) {
            return sVar;
        }
        s sVar2 = this.f3972w;
        return sVar2 == null ? s.f3968j : sVar2;
    }

    public final void M0() {
        s sVar = this.f3972w;
        if (sVar == null) {
            if (!(!(sVar != null))) {
                throw new IllegalStateException("Re-initializing focus target node.".toString());
            }
            T tF = d.F(this);
            try {
                if (tF.f310b) {
                    T.a(tF);
                }
                tF.f310b = true;
                N0((L0(this) && K0(this)) ? s.f3967i : s.f3968j);
                T.b(tF);
            } catch (Throwable th) {
                T.b(tF);
                throw th;
            }
        }
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            u uVar = new u();
            AbstractC0534f.q(this, new d0(uVar, 3, this));
            Object obj = uVar.f805h;
            if (obj == null) {
                j.h("focusProperties");
                throw null;
            }
            if (((k) obj).a()) {
                return;
            }
            ((androidx.compose.ui.focus.b) ((C0618u) AbstractC0534f.u(this)).getFocusOwner()).a(8, true, true);
        }
    }

    public final void N0(s sVar) {
        ((y) d.F(this).f311c).i(this, sVar);
    }

    @Override // p052t0.b0
    public final void c0() {
        s sVarJ0 = J0();
        M0();
        if (sVarJ0 != J0()) {
            d.A(this);
        }
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
