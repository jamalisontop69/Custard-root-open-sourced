package p000a0;

import C.T;
import E1.c;
import F1.j;
import F1.u;
import J.C0149v;
import J.H;
import M1.C0183q;
import R0.f;
import V.n;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.b;
import java.util.Arrays;
import p030l.AbstractC0382j;
import p037n0.h;
import p046r0.AbstractC0510h;
import p046r0.V;
import p049s0.g;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.InterfaceC0540l;
import p052t0.Z;
import p052t0.n0;
import p054u.C0567m;
import p054u.C0569o;
import p054u.C0570p;
import p054u.InterfaceC0571q;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final int[] a = new int[2];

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
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void A(t tVar) {
        C0149v c0149v;
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        D dT = AbstractC0534f.t(tVar);
        n nVar2 = nVar;
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 5120) != 0) {
                while (nVar2 != null) {
                    int i2 = nVar2.f3046j;
                    if ((i2 & 5120) != 0) {
                        if (nVar2 != nVar && (i2 & 1024) != 0) {
                            return;
                        }
                        if ((i2 & 4096) != 0) {
                            ?? F2 = nVar2;
                            ?? dVar = 0;
                            while (F2 != 0) {
                                if (F2 instanceof c) {
                                    c cVar = (c) F2;
                                    cVar.V(o(cVar));
                                } else if ((F2.f3046j & 4096) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar3 = ((AbstractC0541m) F2).f6854v;
                                    int i3 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f3046j & 4096) != 0) {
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
    }

    public static final boolean B(t tVar) {
        Boolean boolC = C(tVar, 7);
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public static final Boolean C(t tVar, int i2) {
        Boolean boolValueOf;
        T tF = F(tVar);
        u uVar = new u(tVar, 1);
        try {
            if (tF.f310b) {
                T.a(tF);
            }
            tF.f310b = true;
            ((L.d) tF.f312d).b(uVar);
            int iC = AbstractC0382j.c(w(tVar, i2));
            if (iC == 0) {
                boolValueOf = Boolean.valueOf(x(tVar));
            } else if (iC == 1) {
                boolValueOf = null;
            } else if (iC == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iC != 3) {
                    throw new C0183q();
                }
                boolValueOf = null;
            }
            T.b(tF);
            return boolValueOf;
        } catch (Throwable th) {
            T.b(tF);
            throw th;
        }
    }

    public static final boolean D(t tVar, t tVar2) {
        n nVarF;
        n nVarF2;
        C0149v c0149v;
        C0149v c0149v2;
        n nVar = tVar2.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(tVar2);
        loop0: while (true) {
            if (dT == null) {
                nVarF = null;
                break;
            }
            if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 1024) != 0) {
                        nVarF = nVar2;
                        L.d dVar = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                break loop0;
                            }
                            if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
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
            nVar2 = (dT == null || (c0149v2 = dT.D) == null) ? null : (n0) c0149v2.f1999e;
        }
        if (!j.a(nVarF, tVar)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = tVar.J0().ordinal();
        s sVar = s.f3967i;
        if (iOrdinal == 0) {
            p(tVar2);
            tVar.N0(sVar);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                throw new C0183q();
            }
            n nVar4 = tVar.f3044h;
            if (!nVar4.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            n nVar5 = nVar4.f3048l;
            D dT2 = AbstractC0534f.t(tVar);
            loop4: while (true) {
                if (dT2 == null) {
                    nVarF2 = null;
                    break;
                }
                if ((((n) dT2.D.f2000f).f3047k & 1024) != 0) {
                    while (nVar5 != null) {
                        if ((nVar5.f3046j & 1024) != 0) {
                            nVarF2 = nVar5;
                            L.d dVar2 = null;
                            while (nVarF2 != null) {
                                if (nVarF2 instanceof t) {
                                    break loop4;
                                }
                                if ((nVarF2.f3046j & 1024) != 0 && (nVarF2 instanceof AbstractC0541m)) {
                                    int i3 = 0;
                                    for (n nVar6 = ((AbstractC0541m) nVarF2).f6854v; nVar6 != null; nVar6 = nVar6.f3049m) {
                                        if ((nVar6.f3046j & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                nVarF2 = nVar6;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new L.d(new n[16]);
                                                }
                                                if (nVarF2 != null) {
                                                    dVar2.b(nVarF2);
                                                    nVarF2 = null;
                                                }
                                                dVar2.b(nVar6);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                nVarF2 = AbstractC0534f.f(dVar2);
                            }
                        }
                        nVar5 = nVar5.f3048l;
                    }
                }
                dT2 = dT2.t();
                nVar5 = (dT2 == null || (c0149v = dT2.D) == null) ? null : (n0) c0149v.f1999e;
            }
            t tVar3 = (t) nVarF2;
            if (tVar3 != null || !((Boolean) ((b) ((C0618u) AbstractC0534f.u(tVar)).getFocusOwner()).a.i(null, null)).booleanValue()) {
                if (tVar3 == null || !D(tVar3, tVar)) {
                    return false;
                }
                boolean zD = D(tVar, tVar2);
                if (tVar.J0() != sVar) {
                    throw new IllegalStateException("Deactivated node is focused".toString());
                }
                if (!zD) {
                    return zD;
                }
                A(tVar3);
                return zD;
            }
            p(tVar2);
            tVar.N0(sVar);
        } else {
            if (n(tVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            t tVarN = n(tVar);
            if (!(tVarN != null ? e(tVarN, false, true) : true)) {
                return false;
            }
            p(tVar2);
        }
        return true;
    }

    public static final boolean E(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C0618u)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final T F(t tVar) {
        return ((b) ((C0618u) AbstractC0534f.u(tVar)).getFocusOwner()).f4174h;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a9 A[PHI: r0
  0x00a9: PHI (r0v16 int) = (r0v4 int), (r0v5 int), (r0v6 int), (r0v7 int) binds: [B:53:0x00a7, B:56:0x00b0, B:59:0x00b8, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object G(t tVar, int i2, c cVar) {
        int i3;
        Object objK;
        n nVarF;
        C0149v c0149v;
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(tVar);
        loop0: while (true) {
            i3 = 1;
            objK = null;
            if (dT == null) {
                nVarF = null;
                break;
            }
            if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 1024) != 0) {
                        nVarF = nVar2;
                        L.d dVar = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                break loop0;
                            }
                            if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i4 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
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
                                if (i4 == 1) {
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
        t tVar2 = (t) nVarF;
        if (tVar2 != null) {
            g gVar = AbstractC0510h.a;
            if (j.a((C0570p) tVar2.a(gVar), (C0570p) tVar.a(gVar))) {
                return null;
            }
        }
        C0570p c0570p = (C0570p) tVar.a(AbstractC0510h.a);
        if (c0570p == null) {
            return null;
        }
        int i5 = 5;
        if (b.a(i2, 5)) {
            i3 = i5;
        } else {
            i5 = 6;
            if (b.a(i2, 6)) {
                i3 = i5;
            } else {
                i5 = 3;
                if (b.a(i2, 3)) {
                    i3 = i5;
                } else {
                    i5 = 4;
                    if (b.a(i2, 4)) {
                        i3 = i5;
                    } else if (b.a(i2, 1)) {
                        i3 = 2;
                    } else if (!b.a(i2, 2)) {
                        throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
                    }
                }
            }
        }
        InterfaceC0571q interfaceC0571q = c0570p.f7030b;
        if (interfaceC0571q.a() <= 0 || !interfaceC0571q.e()) {
            return cVar.k(C0570p.f7029g);
        }
        int iB = c0570p.k(i3) ? interfaceC0571q.b() : interfaceC0571q.c();
        u uVar = new u();
        h hVar = c0570p.f7031c;
        hVar.getClass();
        C0567m c0567m = new C0567m(iB, iB);
        L.d dVar2 = hVar.a;
        dVar2.b(c0567m);
        uVar.f805h = c0567m;
        while (objK == null && c0570p.j((C0567m) uVar.f805h, i3)) {
            C0567m c0567m2 = (C0567m) uVar.f805h;
            int i6 = c0567m2.a;
            boolean zK = c0570p.k(i3);
            int i7 = c0567m2.f7026b;
            if (zK) {
                i7++;
            } else {
                i6--;
            }
            C0567m c0567m3 = new C0567m(i6, i7);
            dVar2.b(c0567m3);
            dVar2.m((C0567m) uVar.f805h);
            uVar.f805h = c0567m3;
            interfaceC0571q.d();
            objK = cVar.k(new C0569o(c0570p, uVar, i3));
        }
        dVar2.m((C0567m) uVar.f805h);
        interfaceC0571q.d();
        return objK;
    }

    public static final boolean H(int i2, f fVar, t tVar, p003b0.d dVar) {
        t tVarH;
        L.d dVar2 = new L.d(new t[16]);
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar3 = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar3, nVar);
        } else {
            dVar3.b(nVar2);
        }
        while (dVar3.l()) {
            n nVarF = (n) dVar3.n(dVar3.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar3, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar4 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                if (tVar2.f3055t) {
                                    dVar2.b(tVar2);
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i3 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar4 == null) {
                                                dVar4 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar4.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar4.b(nVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar4);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
        while (dVar2.l() && (tVarH = h(dVar2, dVar, i2)) != null) {
            if (tVarH.I0().a) {
                return ((Boolean) fVar.k(tVarH)).booleanValue();
            }
            if (l(i2, fVar, tVarH, dVar)) {
                return true;
            }
            dVar2.m(tVarH);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ad  */
    public static final boolean I(t tVar, t tVar2, int i2, f fVar) {
        n nVar;
        C0149v c0149v;
        if (tVar.J0() != s.f3967i) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArrCopyOf = new t[16];
        n nVar2 = tVar.f3044h;
        if (!nVar2.f3055t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar = new L.d(new n[16]);
        n nVar3 = nVar2.f3049m;
        if (nVar3 == null) {
            AbstractC0534f.b(dVar, nVar2);
        } else {
            dVar.b(nVar3);
        }
        int i3 = 0;
        while (dVar.l()) {
            n nVarF = (n) dVar.n(dVar.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar3 = (t) nVarF;
                                int i4 = i3 + 1;
                                if (objArrCopyOf.length < i4) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                                    j.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = tVar3;
                                i3 = i4;
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i5 = 0;
                                for (n nVar4 = ((AbstractC0541m) nVarF).f6854v; nVar4 != null; nVar4 = nVar4.f3049m) {
                                    if ((nVar4.f3046j & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVarF = nVar4;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar2.b(nVar4);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
        v vVar = v.a;
        j.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, vVar);
        if (b.a(i2, 1)) {
            int i6 = new I1.d(0, i3 - 1, 1).f1721i;
            if (i6 >= 0) {
                boolean z2 = false;
                int i7 = 0;
                while (true) {
                    if (z2) {
                        t tVar4 = (t) objArrCopyOf[i7];
                        if (t(tVar4) && k(tVar4, fVar)) {
                            return true;
                        }
                    }
                    if (j.a(objArrCopyOf[i7], tVar2)) {
                        z2 = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            if (!b.a(i2, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i8 = new I1.d(0, i3 - 1, 1).f1721i;
            if (i8 >= 0) {
                boolean z3 = false;
                while (true) {
                    if (z3) {
                        t tVar5 = (t) objArrCopyOf[i8];
                        if (t(tVar5) && a(tVar5, fVar)) {
                            return true;
                        }
                    }
                    if (j.a(objArrCopyOf[i8], tVar2)) {
                        z3 = true;
                    }
                    if (i8 == 0) {
                        break;
                    }
                    i8--;
                }
            }
        }
        if (!b.a(i2, 1) && tVar.I0().a) {
            n nVar5 = tVar.f3044h;
            if (!nVar5.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            n nVar6 = nVar5.f3048l;
            D dT = AbstractC0534f.t(tVar);
            while (dT != null) {
                if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                    while (nVar6 != null) {
                        if ((nVar6.f3046j & 1024) != 0) {
                            n nVarF2 = nVar6;
                            L.d dVar3 = null;
                            while (nVarF2 != null) {
                                if (nVarF2 instanceof t) {
                                    nVar = nVarF2;
                                    if (nVar != null) {
                                        return ((Boolean) fVar.k(tVar)).booleanValue();
                                    }
                                } else {
                                    if ((nVarF2.f3046j & 1024) != 0 && (nVarF2 instanceof AbstractC0541m)) {
                                        int i9 = 0;
                                        for (n nVar7 = ((AbstractC0541m) nVarF2).f6854v; nVar7 != null; nVar7 = nVar7.f3049m) {
                                            if ((nVar7.f3046j & 1024) != 0) {
                                                i9++;
                                                if (i9 == 1) {
                                                    nVarF2 = nVar7;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new L.d(new n[16]);
                                                    }
                                                    if (nVarF2 != null) {
                                                        dVar3.b(nVarF2);
                                                        nVarF2 = null;
                                                    }
                                                    dVar3.b(nVar7);
                                                }
                                            }
                                        }
                                        if (i9 == 1) {
                                        }
                                    }
                                    nVarF2 = AbstractC0534f.f(dVar3);
                                }
                            }
                        }
                        nVar6 = nVar6.f3048l;
                    }
                }
                dT = dT.t();
                nVar6 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
            }
            nVar = null;
            if (nVar != null) {
                return ((Boolean) fVar.k(tVar)).booleanValue();
            }
        }
        return false;
    }

    public static final Integer J(int i2) {
        if (b.a(i2, 5)) {
            return 33;
        }
        if (b.a(i2, 6)) {
            return 130;
        }
        if (b.a(i2, 3)) {
            return 17;
        }
        if (b.a(i2, 4)) {
            return 66;
        }
        if (b.a(i2, 1)) {
            return 2;
        }
        return b.a(i2, 2) ? 1 : null;
    }

    public static final b K(int i2) {
        if (i2 == 1) {
            return new b(2);
        }
        if (i2 == 2) {
            return new b(1);
        }
        if (i2 == 17) {
            return new b(3);
        }
        if (i2 == 33) {
            return new b(5);
        }
        if (i2 == 66) {
            return new b(4);
        }
        if (i2 != 130) {
            return null;
        }
        return new b(6);
    }

    public static final Boolean L(int i2, f fVar, t tVar, p003b0.d dVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = tVarN.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolL = L(i2, fVar, tVarN, dVar);
                        if (!j.a(boolL, Boolean.FALSE)) {
                            return boolL;
                        }
                        if (dVar == null) {
                            if (tVarN.J0() != s.f3967i) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
                            }
                            t tVarG = g(tVarN);
                            if (tVarG == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                            }
                            dVar = j(tVarG);
                        }
                        return Boolean.valueOf(l(i2, fVar, tVar, dVar));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C0183q();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                if (dVar == null) {
                    dVar = j(tVarN);
                }
                return Boolean.valueOf(l(i2, fVar, tVar, dVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0183q();
                }
                if (tVar.I0().a) {
                    return (Boolean) fVar.k(tVar);
                }
                return dVar == null ? Boolean.valueOf(i(tVar, i2, fVar)) : Boolean.valueOf(H(i2, fVar, tVar, dVar));
            }
        }
        return Boolean.valueOf(i(tVar, i2, fVar));
    }

    public static final boolean a(t tVar, f fVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = tVarN.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new C0183q();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!a(tVarN, fVar) && !m(tVar, tVarN, 2, fVar) && (!tVarN.I0().a || !((Boolean) fVar.k(tVarN)).booleanValue())) {
                        return false;
                    }
                }
                return m(tVar, tVarN, 2, fVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0183q();
                }
                if (!y(tVar, fVar)) {
                    if (!(tVar.I0().a ? ((Boolean) fVar.k(tVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return y(tVar, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    public static final boolean b(p003b0.d dVar, p003b0.d dVar2, p003b0.d dVar3, int i2) {
        float f2;
        float fMax;
        float f3;
        if (!c(i2, dVar3, dVar) && c(i2, dVar2, dVar)) {
            boolean zA = b.a(i2, 3);
            float f4 = dVar3.f4366b;
            float f5 = dVar3.f4368d;
            float f6 = dVar3.a;
            float f7 = dVar3.f4367c;
            float f8 = dVar.f4368d;
            float f9 = dVar.f4366b;
            float f10 = dVar.f4367c;
            float f11 = dVar.a;
            if (zA) {
                if (f11 >= f7) {
                    if (!b.a(i2, 3) && !b.a(i2, 4)) {
                        if (b.a(i2, 3)) {
                            f2 = f11 - dVar2.f4367c;
                        } else if (b.a(i2, 4)) {
                            f2 = dVar2.a - f10;
                        } else if (b.a(i2, 5)) {
                            f2 = f9 - dVar2.f4368d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = dVar2.f4366b - f8;
                        }
                        fMax = Math.max(0.0f, f2);
                        if (b.a(i2, 3)) {
                            f3 = f11 - f6;
                        } else if (b.a(i2, 4)) {
                            f3 = f7 - f10;
                        } else if (b.a(i2, 5)) {
                            f3 = f9 - f4;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = f5 - f8;
                        }
                        if (fMax < Math.max(1.0f, f3)) {
                        }
                    }
                }
            } else if (b.a(i2, 4)) {
                if (f10 <= f6) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f2 = f11 - dVar2.f4367c;
                        } else if (b.a(i2, 4)) {
                            f2 = dVar2.a - f10;
                        } else if (b.a(i2, 5)) {
                            f2 = f9 - dVar2.f4368d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = dVar2.f4366b - f8;
                        }
                        fMax = Math.max(0.0f, f2);
                        if (b.a(i2, 3)) {
                            f3 = f11 - f6;
                        } else if (b.a(i2, 4)) {
                            f3 = f7 - f10;
                        } else if (b.a(i2, 5)) {
                            f3 = f9 - f4;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = f5 - f8;
                        }
                        if (fMax < Math.max(1.0f, f3)) {
                        }
                    }
                }
            } else if (b.a(i2, 5)) {
                if (f9 >= f5) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f2 = f11 - dVar2.f4367c;
                        } else if (b.a(i2, 4)) {
                            f2 = dVar2.a - f10;
                        } else if (b.a(i2, 5)) {
                            f2 = f9 - dVar2.f4368d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = dVar2.f4366b - f8;
                        }
                        fMax = Math.max(0.0f, f2);
                        if (b.a(i2, 3)) {
                            f3 = f11 - f6;
                        } else if (b.a(i2, 4)) {
                            f3 = f7 - f10;
                        } else if (b.a(i2, 5)) {
                            f3 = f9 - f4;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = f5 - f8;
                        }
                        if (fMax < Math.max(1.0f, f3)) {
                        }
                    }
                }
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                if (f8 <= f4) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f2 = f11 - dVar2.f4367c;
                        } else if (b.a(i2, 4)) {
                            f2 = dVar2.a - f10;
                        } else if (b.a(i2, 5)) {
                            f2 = f9 - dVar2.f4368d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = dVar2.f4366b - f8;
                        }
                        fMax = Math.max(0.0f, f2);
                        if (b.a(i2, 3)) {
                            f3 = f11 - f6;
                        } else if (b.a(i2, 4)) {
                            f3 = f7 - f10;
                        } else if (b.a(i2, 5)) {
                            f3 = f9 - f4;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = f5 - f8;
                        }
                        if (fMax < Math.max(1.0f, f3)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(int i2, p003b0.d dVar, p003b0.d dVar2) {
        if (b.a(i2, 3) ? true : b.a(i2, 4)) {
            if (dVar.f4368d > dVar2.f4366b && dVar.f4366b < dVar2.f4368d) {
                return true;
            }
        } else {
            if (!(b.a(i2, 5) ? true : b.a(i2, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (dVar.f4367c > dVar2.a && dVar.a < dVar2.f4367c) {
                return true;
            }
        }
        return false;
    }

    public static final p003b0.d d(View view) {
        int[] iArr = a;
        view.getLocationInWindow(iArr);
        int i2 = iArr[0];
        return new p003b0.d(i2, iArr[1], i2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    public static final boolean e(t tVar, boolean z2, boolean z3) {
        int iOrdinal = tVar.J0().ordinal();
        s sVar = s.f3968j;
        if (iOrdinal == 0) {
            tVar.N0(sVar);
            if (z3) {
                A(tVar);
            }
        } else if (iOrdinal == 1) {
            t tVarN = n(tVar);
            if (!(tVarN != null ? e(tVarN, z2, z3) : true)) {
                return false;
            }
            tVar.N0(sVar);
            if (z3) {
                A(tVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z2) {
                    return z2;
                }
                tVar.N0(sVar);
                if (!z3) {
                    return z2;
                }
                A(tVar);
                return z2;
            }
            if (iOrdinal != 3) {
                throw new C0183q();
            }
        }
        return true;
    }

    public static final void f(InterfaceC0540l interfaceC0540l, L.d dVar) {
        n nVar = ((n) interfaceC0540l).f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar2 = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar2, nVar);
        } else {
            dVar2.b(nVar2);
        }
        while (dVar2.l()) {
            n nVarF = (n) dVar2.n(dVar2.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar2, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar3 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar = (t) nVarF;
                                if (tVar.f3055t && !AbstractC0534f.t(tVar).f6648N) {
                                    if (tVar.I0().a) {
                                        dVar.b(tVar);
                                    } else {
                                        f(tVar, dVar);
                                    }
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i2 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar3.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar3.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar3);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
    }

    public static final t g(t tVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                n nVar = tVar.f3044h;
                if (!nVar.f3055t) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                L.d dVar = new L.d(new n[16]);
                n nVar2 = nVar.f3049m;
                if (nVar2 == null) {
                    AbstractC0534f.b(dVar, nVar);
                } else {
                    dVar.b(nVar2);
                }
                while (dVar.l()) {
                    n nVarF = (n) dVar.n(dVar.f2163j - 1);
                    if ((nVarF.f3047k & 1024) == 0) {
                        AbstractC0534f.b(dVar, nVarF);
                    } else {
                        while (nVarF != null) {
                            if ((nVarF.f3046j & 1024) != 0) {
                                L.d dVar2 = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof t) {
                                        t tVarG = g((t) nVarF);
                                        if (tVarG != null) {
                                            return tVarG;
                                        }
                                    } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                        int i2 = 0;
                                        for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                            if ((nVar3.f3046j & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nVarF = nVar3;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new L.d(new n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        dVar2.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    dVar2.b(nVar3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nVarF = AbstractC0534f.f(dVar2);
                                }
                                break;
                            }
                            nVarF = nVarF.f3049m;
                        }
                    }
                }
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return null;
                }
                throw new C0183q();
            }
        }
        return tVar;
    }

    public static final t h(L.d dVar, p003b0.d dVar2, int i2) {
        p003b0.d dVarH;
        if (b.a(i2, 3)) {
            dVarH = dVar2.h(dVar2.d() + 1, 0.0f);
        } else if (b.a(i2, 4)) {
            dVarH = dVar2.h(-(dVar2.d() + 1), 0.0f);
        } else if (b.a(i2, 5)) {
            dVarH = dVar2.h(0.0f, dVar2.c() + 1);
        } else {
            if (!b.a(i2, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            dVarH = dVar2.h(0.0f, -(dVar2.c() + 1));
        }
        int i3 = dVar.f2163j;
        t tVar = null;
        if (i3 > 0) {
            Object[] objArr = dVar.f2161h;
            int i4 = 0;
            do {
                t tVar2 = (t) objArr[i4];
                if (t(tVar2)) {
                    p003b0.d dVarJ = j(tVar2);
                    if (r(i2, dVarJ, dVar2) && (!r(i2, dVarH, dVar2) || b(dVar2, dVarJ, dVarH, i2) || (!b(dVar2, dVarH, dVarJ, i2) && s(i2, dVar2, dVarJ) < s(i2, dVar2, dVarH)))) {
                        tVar = tVar2;
                        dVarH = dVarJ;
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        return tVar;
    }

    public static final boolean i(t tVar, int i2, c cVar) {
        p003b0.d dVar;
        L.d dVar2 = new L.d(new t[16]);
        f(tVar, dVar2);
        if (dVar2.f2163j <= 1) {
            t tVar2 = (t) (dVar2.k() ? null : dVar2.f2161h[0]);
            if (tVar2 != null) {
                return ((Boolean) cVar.k(tVar2)).booleanValue();
            }
            return false;
        }
        if (b.a(i2, 7)) {
            i2 = 4;
        }
        if (b.a(i2, 4) ? true : b.a(i2, 6)) {
            p003b0.d dVarJ = j(tVar);
            float f2 = dVarJ.f4366b;
            float f3 = dVarJ.a;
            dVar = new p003b0.d(f3, f2, f3, f2);
        } else {
            if (!(b.a(i2, 3) ? true : b.a(i2, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            p003b0.d dVarJ2 = j(tVar);
            float f4 = dVarJ2.f4368d;
            float f5 = dVarJ2.f4367c;
            dVar = new p003b0.d(f5, f4, f5, f4);
        }
        t tVarH = h(dVar2, dVar, i2);
        if (tVarH != null) {
            return ((Boolean) cVar.k(tVarH)).booleanValue();
        }
        return false;
    }

    public static final p003b0.d j(t tVar) {
        Z z2 = tVar.f3051o;
        return z2 != null ? V.g(z2).d(z2, false) : p003b0.d.f4365e;
    }

    public static final boolean k(t tVar, f fVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null) {
                    return k(tVarN, fVar) || m(tVar, tVarN, 1, fVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return tVar.I0().a ? ((Boolean) fVar.k(tVar)).booleanValue() : z(tVar, fVar);
                }
                throw new C0183q();
            }
        }
        return z(tVar, fVar);
    }

    public static final boolean l(int i2, f fVar, t tVar, p003b0.d dVar) {
        if (H(i2, fVar, tVar, dVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(tVar, i2, new H(tVar, dVar, i2, fVar, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(t tVar, t tVar2, int i2, f fVar) {
        if (I(tVar, tVar2, i2, fVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(tVar, i2, new H(tVar, tVar2, i2, fVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final t n(t tVar) {
        int iOrdinal;
        n nVar = tVar.f3044h;
        boolean z2 = nVar.f3055t;
        if (!z2) {
            return null;
        }
        if (!z2) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.l()) {
            n nVarF = (n) dVar.n(dVar.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                if (tVar2.f3044h.f3055t && ((iOrdinal = tVar2.J0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                    return tVar2;
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i2 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final s o(c cVar) {
        n nVar = (n) cVar;
        n nVarF = nVar.f3044h;
        L.d dVar = null;
        while (true) {
            int i2 = 0;
            if (nVarF == null) {
                n nVar2 = nVar.f3044h;
                if (!nVar2.f3055t) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                L.d dVar2 = new L.d(new n[16]);
                n nVar3 = nVar2.f3049m;
                if (nVar3 == null) {
                    AbstractC0534f.b(dVar2, nVar2);
                } else {
                    dVar2.b(nVar3);
                }
                while (dVar2.l()) {
                    n nVarF2 = (n) dVar2.n(dVar2.f2163j - 1);
                    if ((nVarF2.f3047k & 1024) == 0) {
                        AbstractC0534f.b(dVar2, nVarF2);
                    } else {
                        while (nVarF2 != null) {
                            if ((nVarF2.f3046j & 1024) != 0) {
                                L.d dVar3 = null;
                                while (nVarF2 != null) {
                                    if (nVarF2 instanceof t) {
                                        s sVarJ0 = ((t) nVarF2).J0();
                                        int iOrdinal = sVarJ0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return sVarJ0;
                                        }
                                    } else if ((nVarF2.f3046j & 1024) != 0 && (nVarF2 instanceof AbstractC0541m)) {
                                        int i3 = 0;
                                        for (n nVar4 = ((AbstractC0541m) nVarF2).f6854v; nVar4 != null; nVar4 = nVar4.f3049m) {
                                            if ((nVar4.f3046j & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    nVarF2 = nVar4;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new L.d(new n[16]);
                                                    }
                                                    if (nVarF2 != null) {
                                                        dVar3.b(nVarF2);
                                                        nVarF2 = null;
                                                    }
                                                    dVar3.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nVarF2 = AbstractC0534f.f(dVar3);
                                }
                                break;
                            }
                            nVarF2 = nVarF2.f3049m;
                        }
                    }
                }
                return s.f3968j;
            }
            if (nVarF instanceof t) {
                s sVarJ1 = ((t) nVarF).J0();
                int iOrdinal2 = sVarJ1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return sVarJ1;
                }
            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                for (n nVar5 = ((AbstractC0541m) nVarF).f6854v; nVar5 != null; nVar5 = nVar5.f3049m) {
                    if ((nVar5.f3046j & 1024) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nVarF = nVar5;
                        } else {
                            if (dVar == null) {
                                dVar = new L.d(new n[16]);
                            }
                            if (nVarF != null) {
                                dVar.b(nVarF);
                                nVarF = null;
                            }
                            dVar.b(nVar5);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nVarF = AbstractC0534f.f(dVar);
        }
    }

    public static final void p(t tVar) {
        AbstractC0534f.q(tVar, new u(tVar, 0));
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            tVar.N0(s.f3966h);
        }
    }

    public static final void q(t tVar) {
        f fVar = ((b) ((C0618u) AbstractC0534f.u(tVar)).getFocusOwner()).f4173g;
        fVar.b(fVar.f3937c, tVar);
    }

    public static final boolean r(int i2, p003b0.d dVar, p003b0.d dVar2) {
        boolean zA = b.a(i2, 3);
        float f2 = dVar.a;
        float f3 = dVar.f4367c;
        if (zA) {
            float f4 = dVar2.f4367c;
            float f5 = dVar2.a;
            if ((f4 <= f3 && f5 < f3) || f5 <= f2) {
                return false;
            }
        } else if (b.a(i2, 4)) {
            float f6 = dVar2.a;
            float f7 = dVar2.f4367c;
            if ((f6 >= f2 && f7 > f2) || f7 >= f3) {
                return false;
            }
        } else {
            boolean zA2 = b.a(i2, 5);
            float f8 = dVar.f4366b;
            float f9 = dVar.f4368d;
            if (zA2) {
                float f10 = dVar2.f4368d;
                float f11 = dVar2.f4366b;
                if ((f10 <= f9 && f11 < f9) || f11 <= f8) {
                    return false;
                }
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f12 = dVar2.f4366b;
                float f13 = dVar2.f4368d;
                if ((f12 >= f8 && f13 > f8) || f13 >= f9) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long s(int i2, p003b0.d dVar, p003b0.d dVar2) {
        float f2;
        float f3;
        float f4;
        boolean zA;
        float fD;
        float fD2;
        boolean zA2 = b.a(i2, 3);
        float f5 = dVar2.f4366b;
        float f6 = dVar2.a;
        if (!zA2) {
            if (b.a(i2, 4)) {
                f2 = f6 - dVar.f4367c;
            } else if (b.a(i2, 5)) {
                f3 = dVar.f4366b;
                f4 = dVar2.f4368d;
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                f2 = f5 - dVar.f4368d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f2));
            if (b.a(i2, 3)) {
                zA = true;
            } else {
                zA = b.a(i2, 4);
            }
            if (zA) {
                float f7 = 2;
                fD = (dVar.c() / f7) + dVar.f4366b;
                fD2 = (dVar2.c() / f7) + f5;
            } else {
                if (b.a(i2, 5) ? true : b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f8 = 2;
                fD = (dVar.d() / f8) + dVar.a;
                fD2 = (dVar2.d() / f8) + f6;
            }
            long jAbs2 = (long) Math.abs(fD - fD2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f3 = dVar.a;
        f4 = dVar2.f4367c;
        f2 = f3 - f4;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f2));
        if (b.a(i2, 3)) {
            zA = true;
        } else {
            zA = b.a(i2, 4);
        }
        if (zA) {
            float f9 = 2;
            fD = (dVar.c() / f9) + dVar.f4366b;
            fD2 = (dVar2.c() / f9) + f5;
        } else {
            if (b.a(i2, 5) ? true : b.a(i2, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            float f10 = 2;
            fD = (dVar.d() / f10) + dVar.a;
            fD2 = (dVar2.d() / f10) + f6;
        }
        long jAbs4 = (long) Math.abs(fD - fD2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    public static final boolean t(t tVar) {
        D d2;
        Z z2;
        D d3;
        Z z3 = tVar.f3051o;
        return (z3 == null || (d2 = z3.f6803s) == null || !d2.F() || (z2 = tVar.f3051o) == null || (d3 = z2.f6803s) == null || !d3.E()) ? false : true;
    }

    public static final int u(t tVar, int i2) {
        int iOrdinal = tVar.J0().ordinal();
        int i3 = 1;
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            t tVarN = n(tVar);
            if (tVarN == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            int iU = u(tVarN, i2);
            if (iU == 1) {
                iU = 0;
            }
            if (iU != 0) {
                return iU;
            }
            if (tVar.f3970u) {
                return 1;
            }
            tVar.f3970u = true;
            try {
                p pVar = (p) tVar.I0().f3961k.k(new b(i2));
                if (pVar != p.f3963b) {
                    if (pVar != p.f3964c) {
                        i3 = pVar.a(i.f3947m) ? 3 : 4;
                    }
                }
                return i3;
            } finally {
                tVar.f3970u = false;
            }
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return 1;
            }
            throw new C0183q();
        }
        return 2;
    }

    public static final int v(t tVar, int i2) {
        if (!tVar.f3971v) {
            tVar.f3971v = true;
            try {
                p pVar = (p) tVar.I0().f3960j.k(new b(i2));
                if (pVar != p.f3963b) {
                    if (pVar == p.f3964c) {
                        return 2;
                    }
                    return pVar.a(i.f3947m) ? 3 : 4;
                }
            } finally {
                tVar.f3971v = false;
            }
        }
        return 1;
    }

    public static final int w(t tVar, int i2) {
        n nVar;
        C0149v c0149v;
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null) {
                    return u(tVarN, i2);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0183q();
                }
                n nVar2 = tVar.f3044h;
                if (!nVar2.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                n nVar3 = nVar2.f3048l;
                D dT = AbstractC0534f.t(tVar);
                loop0: while (true) {
                    nVar = null;
                    if (dT == null) {
                        break;
                    }
                    if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f3046j & 1024) != 0) {
                                n nVarF = nVar3;
                                L.d dVar = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof t) {
                                        nVar = nVarF;
                                        break loop0;
                                    }
                                    if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                        int i3 = 0;
                                        for (n nVar4 = ((AbstractC0541m) nVarF).f6854v; nVar4 != null; nVar4 = nVar4.f3049m) {
                                            if ((nVar4.f3046j & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    nVarF = nVar4;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new L.d(new n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        dVar.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    dVar.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nVarF = AbstractC0534f.f(dVar);
                                }
                            }
                            nVar3 = nVar3.f3048l;
                        }
                    }
                    dT = dT.t();
                    nVar3 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
                }
                t tVar2 = (t) nVar;
                if (tVar2 == null) {
                    return 1;
                }
                int iOrdinal2 = tVar2.J0().ordinal();
                if (iOrdinal2 == 0) {
                    return v(tVar2, i2);
                }
                if (iOrdinal2 == 1) {
                    return w(tVar2, i2);
                }
                if (iOrdinal2 == 2) {
                    return 2;
                }
                if (iOrdinal2 != 3) {
                    throw new C0183q();
                }
                int iW = w(tVar2, i2);
                int i4 = iW == 1 ? 0 : iW;
                return i4 == 0 ? v(tVar2, i2) : i4;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public static final boolean x(t tVar) {
        n nVarF;
        C0149v c0149v;
        int iOrdinal = tVar.J0().ordinal();
        boolean zD = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null ? e(tVarN, false, true) : true) {
                    p(tVar);
                } else {
                    zD = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0183q();
                }
                n nVar = tVar.f3044h;
                if (!nVar.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                n nVar2 = nVar.f3048l;
                D dT = AbstractC0534f.t(tVar);
                loop0: while (true) {
                    if (dT == null) {
                        nVarF = null;
                        break;
                    }
                    if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 1024) != 0) {
                                nVarF = nVar2;
                                L.d dVar = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof t) {
                                        break loop0;
                                    }
                                    if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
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
                t tVar2 = (t) nVarF;
                if (tVar2 != null) {
                    s sVarJ0 = tVar2.J0();
                    zD = D(tVar2, tVar);
                    if (zD && sVarJ0 != tVar2.J0()) {
                        A(tVar2);
                    }
                } else if (((Boolean) ((b) ((C0618u) AbstractC0534f.u(tVar)).getFocusOwner()).a.i(null, null)).booleanValue()) {
                    p(tVar);
                } else {
                    zD = false;
                }
            }
        }
        if (zD) {
            A(tVar);
        }
        return zD;
    }

    public static final boolean y(t tVar, f fVar) {
        Object[] objArrCopyOf = new t[16];
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i2 = 0;
        while (dVar.l()) {
            n nVarF = (n) dVar.n(dVar.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                    j.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i2] = tVar2;
                                i2 = i3;
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i4 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
        v vVar = v.a;
        j.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i2, vVar);
        if (i2 > 0) {
            int i5 = i2 - 1;
            do {
                t tVar3 = (t) objArrCopyOf[i5];
                if (t(tVar3) && a(tVar3, fVar)) {
                    return true;
                }
                i5--;
            } while (i5 >= 0);
        }
        return false;
    }

    public static final boolean z(t tVar, f fVar) {
        Object[] objArrCopyOf = new t[16];
        n nVar = tVar.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        L.d dVar = new L.d(new n[16]);
        n nVar2 = nVar.f3049m;
        if (nVar2 == null) {
            AbstractC0534f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i2 = 0;
        while (dVar.l()) {
            n nVarF = (n) dVar.n(dVar.f2163j - 1);
            if ((nVarF.f3047k & 1024) == 0) {
                AbstractC0534f.b(dVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f3046j & 1024) != 0) {
                        L.d dVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof t) {
                                t tVar2 = (t) nVarF;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                    j.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i2] = tVar2;
                                i2 = i3;
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                int i4 = 0;
                                for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f3049m;
                }
            }
        }
        v vVar = v.a;
        j.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i2, vVar);
        if (i2 <= 0) {
            return false;
        }
        int i5 = 0;
        do {
            t tVar3 = (t) objArrCopyOf[i5];
            if (t(tVar3) && k(tVar3, fVar)) {
                return true;
            }
            i5++;
        } while (i5 < i2);
        return false;
    }
}
