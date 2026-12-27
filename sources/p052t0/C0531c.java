package p052t0;

import A0.t;
import C.C0023l;
import F1.j;
import J.C0149v;
import S0.h;
import S1.b;
import V.m;
import V.n;
import Z.a;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000a0.c;
import p000a0.q;
import p027k.C0367m;
import p037n0.i;
import p037n0.v;
import p045r.C0502z;
import p045r.E;
import p045r.S;
import p045r.V;
import p045r.Y;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.InterfaceC0521t;
import p046r0.J;
import p046r0.r;
import p048s.s;
import p049s0.d;
import p049s0.e;
import p049s0.f;
import p049s0.g;
import p054u.C0558d;
import p055u0.C0618u;
import p062w1.k;

/* JADX INFO: renamed from: t0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0531c extends n implements InterfaceC0550w, InterfaceC0543o, m0, k0, d, f, i0, InterfaceC0549v, InterfaceC0544p, c, p000a0.n, q, g0, a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public m f6813u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p049s0.a f6814v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashSet f6815w;

    @Override // V.n
    public final void A0() {
        I0(true);
    }

    @Override // V.n
    public final void B0() {
        J0();
    }

    public final void I0(boolean z2) {
        if (!this.f3055t) {
            b.Y("initializeModifier called on unattached node");
            throw null;
        }
        m mVar = this.f6813u;
        if ((this.f3046j & 32) != 0) {
            if (mVar instanceof E) {
                C0530b c0530b = new C0530b(this, 0);
                L.d dVar = ((C0618u) AbstractC0534f.u(this)).f7407x0;
                if (!dVar.h(c0530b)) {
                    dVar.b(c0530b);
                }
            }
            if (mVar instanceof e) {
                e eVar = (e) mVar;
                p049s0.a aVar = this.f6814v;
                if (aVar == null || !aVar.s(eVar.getKey())) {
                    p049s0.a aVar2 = new p049s0.a();
                    aVar2.f6489e = eVar;
                    this.f6814v = aVar2;
                    if (AbstractC0534f.d(this)) {
                        p049s0.c modifierLocalManager = ((C0618u) AbstractC0534f.u(this)).getModifierLocalManager();
                        g key = eVar.getKey();
                        modifierLocalManager.f6491b.b(this);
                        modifierLocalManager.f6492c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f6489e = eVar;
                    p049s0.c modifierLocalManager2 = ((C0618u) AbstractC0534f.u(this)).getModifierLocalManager();
                    g key2 = eVar.getKey();
                    modifierLocalManager2.f6491b.b(this);
                    modifierLocalManager2.f6492c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f3046j & 4) != 0 && !z2) {
            AbstractC0534f.r(this, 2).W0();
        }
        if ((this.f3046j & 2) != 0) {
            if (AbstractC0534f.d(this)) {
                Z z3 = this.f3051o;
                j.b(z3);
                ((C0552y) z3).q1(this);
                e0 e0Var = z3.f6801L;
                if (e0Var != null) {
                    e0Var.invalidate();
                }
            }
            if (!z2) {
                AbstractC0534f.r(this, 2).W0();
                AbstractC0534f.t(this).B();
            }
        }
        if (mVar instanceof s) {
            ((s) mVar).j(AbstractC0534f.t(this));
        }
        if ((this.f3046j & 256) != 0 && (mVar instanceof C0558d) && AbstractC0534f.d(this)) {
            AbstractC0534f.t(this).B();
        }
        int i2 = this.f3046j;
        if ((i2 & 16) != 0 && (mVar instanceof v)) {
            ((v) mVar).f5743e.f403i = this.f3051o;
        }
        if ((i2 & 8) != 0) {
            ((C0618u) AbstractC0534f.u(this)).B();
        }
    }

    public final void J0() {
        if (!this.f3055t) {
            b.Y("unInitializeModifier called on unattached node");
            throw null;
        }
        m mVar = this.f6813u;
        if ((this.f3046j & 32) != 0) {
            if (mVar instanceof e) {
                p049s0.c modifierLocalManager = ((C0618u) AbstractC0534f.u(this)).getModifierLocalManager();
                g key = ((e) mVar).getKey();
                modifierLocalManager.f6493d.b(AbstractC0534f.t(this));
                modifierLocalManager.f6494e.b(key);
                modifierLocalManager.a();
            }
            if (mVar instanceof E) {
                E e2 = (E) mVar;
                e2.getClass();
                V v2 = (V) Y.a.a.b();
                V v3 = e2.f6138b;
                e2.f6139c.setValue(new C0502z(v3, v2));
                e2.f6140d.setValue(new S(v2, v3));
            }
        }
        if ((this.f3046j & 8) != 0) {
            ((C0618u) AbstractC0534f.u(this)).B();
        }
    }

    public final void K0() {
        if (this.f3055t) {
            this.f6815w.clear();
            ((C0618u) AbstractC0534f.u(this)).getSnapshotObserver().a(this, C0533e.f6819j, new C0530b(this, 1));
        }
    }

    @Override // p052t0.i0
    public final Object L(Object obj) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (C0367m) mVar;
    }

    @Override // p052t0.InterfaceC0549v
    public final void M(r rVar) {
    }

    @Override // p052t0.InterfaceC0543o
    public final void N() {
        AbstractC0534f.m(this);
    }

    @Override // p052t0.k0
    public final boolean R() {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((v) mVar).f5743e.getClass();
        return true;
    }

    @Override // p052t0.k0
    public final void T() {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((v) mVar).f5743e.getClass();
    }

    @Override // p000a0.c
    public final void V(p000a0.s sVar) {
        b.Y("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // p052t0.InterfaceC0549v
    public final void X(long j2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [V.n] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // p049s0.d, p049s0.f
    public final Object a(g gVar) {
        C0149v c0149v;
        this.f6815w.add(gVar);
        n nVar = this.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(this);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 32) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof d) {
                                d dVar2 = (d) F2;
                                if (dVar2.r().s(gVar)) {
                                    return dVar2.r().x(gVar);
                                }
                            } else if ((F2.f3046j & 32) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) F2).f6854v;
                                int i2 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 32) != 0) {
                                        i2++;
                                        dVar = dVar;
                                        if (i2 == 1) {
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
                                if (i2 == 1) {
                                }
                            }
                            F2 = AbstractC0534f.f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return gVar.a.b();
    }

    @Override // p052t0.InterfaceC0544p
    public final void a0(Z z2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C0558d c0558d = (C0558d) mVar;
        if (c0558d.f6994b) {
            return;
        }
        c0558d.f6994b = true;
        k kVar = c0558d.f6995c;
        if (kVar != null) {
            kVar.d(p050s1.m.a);
        }
        c0558d.f6995c = null;
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0521t) mVar).b(interfaceC0517o, g2, i2);
    }

    @Override // Z.a
    public final long c() {
        return K1.j.S(AbstractC0534f.r(this, 128).f6276j);
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0521t) mVar).d(j2, g2, j3);
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0521t) mVar).e(interfaceC0517o, g2, i2);
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((Z.e) mVar).f(f2);
    }

    @Override // Z.a
    public final O0.b g() {
        return AbstractC0534f.t(this).f6667y;
    }

    @Override // Z.a
    public final O0.k getLayoutDirection() {
        return AbstractC0534f.t(this).f6668z;
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0521t) mVar).h(interfaceC0517o, g2, i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0521t) mVar).i(interfaceC0517o, g2, i2);
    }

    @Override // p052t0.k0
    public final void i0(i iVar, p037n0.j jVar, long j2) {
        boolean z2;
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        C0023l c0023l = ((v) mVar).f5743e;
        c0023l.getClass();
        List list = iVar.a;
        v vVar = (v) c0023l.f404j;
        if (vVar.f5742d) {
            z2 = true;
            break;
        }
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z2 = false;
                break;
            }
            p037n0.s sVar = (p037n0.s) list.get(i2);
            if (p037n0.q.a(sVar) || p037n0.q.c(sVar)) {
                z2 = true;
                break;
            }
            i2++;
        }
        int i3 = c0023l.f402h;
        p037n0.j jVar2 = p037n0.j.f5708j;
        if (i3 != 3) {
            if (jVar == p037n0.j.f5706h && z2) {
                c0023l.e(iVar);
            }
            if (jVar == jVar2 && !z2) {
                c0023l.e(iVar);
            }
        }
        if (jVar == jVar2) {
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (!p037n0.q.c((p037n0.s) list.get(i4))) {
                    return;
                }
            }
            c0023l.f402h = 1;
            vVar.f5742d = false;
        }
    }

    @Override // p052t0.g0
    public final boolean k() {
        return this.f3055t;
    }

    @Override // p000a0.n
    public final void k0(p000a0.k kVar) {
        b.Y("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // p052t0.m0
    public final void o(A0.i iVar) {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) mVar;
        A0.i iVar2 = new A0.i();
        iVar2.f126i = appendedSemanticsElement.f4214b;
        appendedSemanticsElement.f4215c.k(iVar2);
        j.c(iVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (iVar2.f126i) {
            iVar.f126i = true;
        }
        if (iVar2.f127j) {
            iVar.f127j = true;
        }
        for (Map.Entry entry : iVar2.f125h.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = iVar.f125h;
            if (!linkedHashMap.containsKey(tVar)) {
                linkedHashMap.put(tVar, value);
            } else if (value instanceof A0.a) {
                Object obj = linkedHashMap.get(tVar);
                j.c(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                A0.a aVar = (A0.a) obj;
                String str = aVar.a;
                if (str == null) {
                    str = ((A0.a) value).a;
                }
                p050s1.c cVar = aVar.f90b;
                if (cVar == null) {
                    cVar = ((A0.a) value).f90b;
                }
                linkedHashMap.put(tVar, new A0.a(str, cVar));
            }
        }
    }

    @Override // p049s0.d
    public final h r() {
        p049s0.a aVar = this.f6814v;
        return aVar != null ? aVar : p049s0.b.f6490e;
    }

    @Override // p052t0.k0
    public final void t() {
        m mVar = this.f6813u;
        j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        C0023l c0023l = ((v) mVar).f5743e;
        if (c0023l.f402h == 2) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            v vVar = (v) c0023l.f404j;
            vVar.j().k(motionEventObtain);
            motionEventObtain.recycle();
            c0023l.f402h = 1;
            vVar.f5742d = false;
        }
    }

    public final String toString() {
        return this.f6813u.toString();
    }
}
