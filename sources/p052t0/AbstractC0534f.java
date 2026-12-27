package p052t0;

import E1.c;
import F1.j;
import J.AbstractC0146t0;
import J.C0114d;
import J.C0149v;
import L.d;
import S1.b;
import V.a;
import V.n;
import android.view.View;
import p046r0.C0516n;
import p055u0.C0618u;

/* JADX INFO: renamed from: t0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0534f {
    public static final /* synthetic */ int a = 0;

    public static final long a(float f2, boolean z2) {
        return ((z2 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f2)) << 32);
    }

    public static final void b(d dVar, n nVar) {
        d dVarW = t(nVar).w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = dVarW.f2161h;
            do {
                dVar.b((n) ((D) objArr[i3]).D.f2000f);
                i3--;
            } while (i3 >= 0);
        }
    }

    public static final int c(M m2, C0516n c0516n) {
        M mQ0 = m2.q0();
        if (mQ0 == null) {
            b.Y("Child of " + m2 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (m2.z0().a().containsKey(c0516n)) {
            Integer num = (Integer) m2.z0().a().get(c0516n);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iM0 = mQ0.m0(c0516n);
        if (iM0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        mQ0.f6745n = true;
        m2.f6746o = true;
        m2.D0();
        mQ0.f6745n = false;
        m2.f6746o = false;
        return iM0 + ((int) (c0516n instanceof C0516n ? mQ0.B0() & 4294967295L : mQ0.B0() >> 32));
    }

    public static final boolean d(C0531c c0531c) {
        n0 n0Var = (n0) t(c0531c).D.f1999e;
        j.c(n0Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return n0Var.f6858u;
    }

    public static final n e(InterfaceC0540l interfaceC0540l, int i2) {
        n nVar = ((n) interfaceC0540l).f3044h.f3049m;
        if (nVar == null || (nVar.f3047k & i2) == 0) {
            return null;
        }
        while (nVar != null) {
            int i3 = nVar.f3046j;
            if ((i3 & 2) != 0) {
                return null;
            }
            if ((i3 & i2) != 0) {
                return nVar;
            }
            nVar = nVar.f3049m;
        }
        return null;
    }

    public static final n f(d dVar) {
        if (dVar == null || dVar.k()) {
            return null;
        }
        return (n) dVar.n(dVar.f2163j - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0550w g(n nVar) {
        if ((nVar.f3046j & 2) != 0) {
            if (nVar instanceof InterfaceC0550w) {
                return (InterfaceC0550w) nVar;
            }
            if (nVar instanceof AbstractC0541m) {
                n nVar2 = ((AbstractC0541m) nVar).f6854v;
                while (nVar2 != 0) {
                    if (nVar2 instanceof InterfaceC0550w) {
                        return (InterfaceC0550w) nVar2;
                    }
                    nVar2 = (!(nVar2 instanceof AbstractC0541m) || (nVar2.f3046j & 2) == 0) ? nVar2.f3049m : ((AbstractC0541m) nVar2).f6854v;
                }
            }
        }
        return null;
    }

    public static final int h(long j2, long j3) {
        boolean z2 = ((int) (j2 & 4294967295L)) != 0;
        if (z2 != (((int) (4294967295L & j3)) != 0)) {
            return z2 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (j3 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(InterfaceC0539k interfaceC0539k, AbstractC0146t0 abstractC0146t0) {
        if (!((n) interfaceC0539k).f3044h.f3055t) {
            b.Y("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        R.d dVar = (R.d) t(interfaceC0539k).f6638B;
        dVar.getClass();
        return C0114d.N(dVar, abstractC0146t0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [V.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [V.n] */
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
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final p0 j(InterfaceC0540l interfaceC0540l, Object obj) {
        C0149v c0149v;
        n nVar = ((n) interfaceC0540l).f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = t(interfaceC0540l);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 262144) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof p0) {
                                p0 p0Var = (p0) F2;
                                if (obj.equals(p0Var.O())) {
                                    return p0Var;
                                }
                            } else if ((F2.f3046j & 262144) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) F2).f6854v;
                                int i2 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 262144) != 0) {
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
                            F2 = f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, t0.l, t0.p0] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [V.n] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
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
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final p0 k(p0 p0Var) {
        C0149v c0149v;
        n nVar = ((n) p0Var).f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = t(p0Var);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 262144) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof p0) {
                                p0 p0Var2 = (p0) F2;
                                if (j.a(p0Var.O(), p0Var2.O()) && a.a(p0Var, p0Var2)) {
                                    return p0Var2;
                                }
                            } else if ((F2.f3046j & 262144) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) F2).f6854v;
                                int i2 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 262144) != 0) {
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
                            F2 = f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return null;
    }

    public static final int l(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(InterfaceC0543o interfaceC0543o) {
        if (((n) interfaceC0543o).f3044h.f3055t) {
            r(interfaceC0543o, 1).W0();
        }
    }

    public static final void n(InterfaceC0550w interfaceC0550w) {
        t(interfaceC0550w).B();
    }

    public static final void o(m0 m0Var) {
        t(m0Var).C();
    }

    public static final boolean p(D d2) {
        if (d2.f6653j != null) {
            D dT = d2.t();
            if ((dT != null ? dT.f6653j : null) == null || d2.E.f6724b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(n nVar, E1.a aVar) {
        c0 c0Var = nVar.f3050n;
        if (c0Var == null) {
            c0Var = new c0((b0) nVar);
            nVar.f3050n = c0Var;
        }
        ((C0618u) u(nVar)).getSnapshotObserver().a(c0Var, C0533e.f6823n, aVar);
    }

    public static final Z r(InterfaceC0540l interfaceC0540l, int i2) {
        Z z2 = ((n) interfaceC0540l).f3044h.f3051o;
        j.b(z2);
        if (z2.Q0() != interfaceC0540l || !a0.h(i2)) {
            return z2;
        }
        Z z3 = z2.f6805u;
        j.b(z3);
        return z3;
    }

    public static final Z s(InterfaceC0540l interfaceC0540l) {
        if (!((n) interfaceC0540l).f3044h.f3055t) {
            b.Y("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        Z zR = r(interfaceC0540l, 2);
        if (zR.Q0().f3055t) {
            return zR;
        }
        b.Y("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final D t(InterfaceC0540l interfaceC0540l) {
        Z z2 = ((n) interfaceC0540l).f3044h.f3051o;
        if (z2 != null) {
            return z2.f6803s;
        }
        b.Z("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final f0 u(InterfaceC0540l interfaceC0540l) {
        f0 f0Var = t(interfaceC0540l).p;
        if (f0Var != null) {
            return f0Var;
        }
        b.Z("This node does not have an owner.");
        throw null;
    }

    public static final View v(InterfaceC0540l interfaceC0540l) {
        if (((n) interfaceC0540l).f3044h.f3055t) {
            return (View) G.a(t(interfaceC0540l));
        }
        b.Y("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, t0.l, t0.p0] */
    /* JADX WARN: Type inference failed for: r12v0, types: [E1.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [V.n] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [V.n] */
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
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void w(p0 p0Var, c cVar) {
        C0149v c0149v;
        n nVar = ((n) p0Var).f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = t(p0Var);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 262144) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            boolean zBooleanValue = true;
                            if (F2 instanceof p0) {
                                p0 p0Var2 = (p0) F2;
                                if (j.a(p0Var.O(), p0Var2.O()) && a.a(p0Var, p0Var2)) {
                                    zBooleanValue = ((Boolean) cVar.k(p0Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((F2.f3046j & 262144) != 0) && (F2 instanceof AbstractC0541m)) {
                                    n nVar3 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f3046j & 262144) != 0) {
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
                            }
                            F2 = f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, t0.p0] */
    /* JADX WARN: Type inference failed for: r13v0, types: [E1.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [V.n] */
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
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void x(p0 p0Var, c cVar) {
        n nVar = ((n) p0Var).f3044h;
        if (!nVar.f3055t) {
            b.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        d dVar = new d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.l()) {
            n nVar3 = (n) dVar.n(dVar.f2163j - 1);
            if ((nVar3.f3047k & 262144) != 0) {
                n nVar4 = nVar3;
                while (true) {
                    if (nVar4 != null) {
                        if ((nVar4.f3046j & 262144) != 0) {
                            ?? dVar2 = 0;
                            ?? F2 = nVar4;
                            while (F2 != 0) {
                                if (F2 instanceof p0) {
                                    p0 p0Var2 = (p0) F2;
                                    o0 o0Var = (j.a(p0Var.O(), p0Var2.O()) && a.a(p0Var, p0Var2)) ? (o0) cVar.k(p0Var2) : o0.f6859h;
                                    if (o0Var != o0.f6861j) {
                                        if (o0Var == o0.f6860i) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((F2.f3046j & 262144) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar5 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar2 = dVar2;
                                    while (nVar5 != null) {
                                        if ((nVar5.f3046j & 262144) != 0) {
                                            i2++;
                                            dVar2 = dVar2;
                                            if (i2 == 1) {
                                                F2 = nVar5;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar2.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar2.b(nVar5);
                                            }
                                        }
                                        nVar5 = nVar5.f3049m;
                                        F2 = F2;
                                        dVar2 = dVar2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                F2 = f(dVar2);
                            }
                        }
                        nVar4 = nVar4.f3049m;
                    }
                }
            }
            b(dVar, nVar3);
        }
    }
}
