package B;

import A.y;
import A0.p;
import A0.s;
import C0.AbstractC0044h;
import C0.AbstractC0049m;
import C0.C0041e;
import C0.C0043g;
import C0.D;
import C0.H;
import C0.K;
import C0.o;
import V.n;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.InterfaceC0315q;
import p006c0.InterfaceC0317t;
import p006c0.M;
import p046r0.AbstractC0505c;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p052t0.AbstractC0534f;
import p052t0.F;
import p052t0.InterfaceC0543o;
import p052t0.InterfaceC0550w;
import p052t0.m0;
import p053t1.t;
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements InterfaceC0550w, InterfaceC0543o, m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f229A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f230B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public List f231C;
    public E1.c D;
    public InterfaceC0317t E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public E1.c f232F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Map f233G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public d f234H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public g f235I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public f f236J;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0043g f237u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public K f238v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public H0.e f239w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public E1.c f240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f242z;

    public final void I0(boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z3 || z4 || z5) {
            d dVarJ0 = J0();
            C0043g c0043g = this.f237u;
            K k2 = this.f238v;
            H0.e eVar = this.f239w;
            int i2 = this.f241y;
            boolean z6 = this.f242z;
            int i3 = this.f229A;
            int i4 = this.f230B;
            List list = this.f231C;
            dVarJ0.a = c0043g;
            dVarJ0.f192b = k2;
            dVarJ0.f193c = eVar;
            dVarJ0.f194d = i2;
            dVarJ0.f195e = z6;
            dVarJ0.f196f = i3;
            dVarJ0.f197g = i4;
            dVarJ0.f198h = list;
            dVarJ0.f202l = null;
            dVarJ0.f204n = null;
            dVarJ0.p = -1;
            dVarJ0.f205o = -1;
        }
        if (this.f3055t) {
            if (z3 || (z2 && this.f235I != null)) {
                AbstractC0534f.o(this);
            }
            if (z3 || z4 || z5) {
                AbstractC0534f.n(this);
                AbstractC0534f.m(this);
            }
            if (z2) {
                AbstractC0534f.m(this);
            }
        }
    }

    public final d J0() {
        if (this.f234H == null) {
            this.f234H = new d(this.f237u, this.f238v, this.f239w, this.f241y, this.f242z, this.f229A, this.f230B, this.f231C);
        }
        d dVar = this.f234H;
        F1.j.b(dVar);
        return dVar;
    }

    public final d K0(O0.b bVar) {
        d dVar;
        f fVar = this.f236J;
        if (fVar != null && fVar.f223c && (dVar = fVar.f224d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarJ0 = J0();
        dVarJ0.c(bVar);
        return dVarJ0;
    }

    public final boolean L0(E1.c cVar, E1.c cVar2) {
        boolean z2;
        if (this.f240x != cVar) {
            this.f240x = cVar;
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.D != null) {
            this.D = null;
            z2 = true;
        }
        if (!F1.j.a(null, null)) {
            z2 = true;
        }
        if (this.f232F == cVar2) {
            return z2;
        }
        this.f232F = cVar2;
        return true;
    }

    public final boolean M0(K k2, int i2, int i3, boolean z2, H0.e eVar, int i4) {
        boolean z3 = !this.f238v.c(k2);
        this.f238v = k2;
        if (!F1.j.a(this.f231C, null)) {
            this.f231C = null;
            z3 = true;
        }
        if (this.f230B != i2) {
            this.f230B = i2;
            z3 = true;
        }
        if (this.f229A != i3) {
            this.f229A = i3;
            z3 = true;
        }
        if (this.f242z != z2) {
            this.f242z = z2;
            z3 = true;
        }
        if (!F1.j.a(this.f239w, eVar)) {
            this.f239w = eVar;
            z3 = true;
        }
        if (p031l0.c.t(this.f241y, i4)) {
            return z3;
        }
        this.f241y = i4;
        return true;
    }

    public final boolean N0(C0043g c0043g) {
        boolean z2 = true;
        boolean z3 = !F1.j.a(this.f237u.a, c0043g.a);
        boolean z4 = !this.f237u.a().equals(c0043g.a());
        List list = this.f237u.f545c;
        List list2 = t.f6911h;
        if (list == null) {
            list = list2;
        }
        List list3 = c0043g.f545c;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z5 = !list.equals(list2);
        boolean z6 = !F1.j.a(this.f237u.f546d, c0043g.f546d);
        if (!z3 && !z4 && !z5 && !z6) {
            z2 = false;
        }
        if (z2) {
            this.f237u = c0043g;
        }
        if (z3) {
            this.f236J = null;
        }
        return z2;
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return K0(interfaceC0517o).a(i2, interfaceC0517o.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        d dVarK0 = K0(j2);
        O0.k layoutDirection = j2.getLayoutDirection();
        boolean z2 = true;
        if (dVarK0.f197g > 1) {
            b bVar = dVarK0.f199i;
            K k2 = dVarK0.f192b;
            O0.b bVar2 = dVarK0.f201k;
            F1.j.b(bVar2);
            b bVarT = H1.a.t(bVar, layoutDirection, k2, bVar2, dVarK0.f193c);
            dVarK0.f199i = bVarT;
            j3 = bVarT.a(j3, dVarK0.f197g);
        }
        H h2 = dVarK0.f204n;
        if (h2 == null) {
            dVarK0.f204n = dVarK0.e(layoutDirection, j3, dVarK0.b(j3, layoutDirection));
        } else {
            o oVar = h2.f515b;
            if (oVar.a.b()) {
                dVarK0.f204n = dVarK0.e(layoutDirection, j3, dVarK0.b(j3, layoutDirection));
            } else {
                C0.G g3 = h2.a;
                if (layoutDirection != g3.f512h) {
                    dVarK0.f204n = dVarK0.e(layoutDirection, j3, dVarK0.b(j3, layoutDirection));
                } else {
                    long j4 = g3.f514j;
                    if (!O0.a.b(j3, j4) && (O0.a.h(j3) != O0.a.h(j4) || O0.a.g(j3) < oVar.f565e || oVar.f563c)) {
                        dVarK0.f204n = dVarK0.e(layoutDirection, j3, dVarK0.b(j3, layoutDirection));
                    } else {
                        H h3 = dVarK0.f204n;
                        F1.j.b(h3);
                        if (O0.a.b(j3, h3.a.f514j)) {
                            z2 = false;
                        } else {
                            H h4 = dVarK0.f204n;
                            F1.j.b(h4);
                            dVarK0.f204n = dVarK0.e(layoutDirection, j3, h4.f515b);
                        }
                    }
                }
            }
        }
        H h5 = dVarK0.f204n;
        if (h5 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        h5.f515b.a.b();
        if (z2) {
            AbstractC0534f.r(this, 2).W0();
            E1.c cVar = this.f240x;
            if (cVar != null) {
                cVar.k(h5);
            }
            Map linkedHashMap = this.f233G;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC0505c.a, Integer.valueOf(Math.round(h5.f517d)));
            linkedHashMap.put(AbstractC0505c.f6292b, Integer.valueOf(Math.round(h5.f518e)));
            this.f233G = linkedHashMap;
        }
        E1.c cVar2 = this.D;
        if (cVar2 != null) {
            cVar2.k(h5.f519f);
        }
        long j5 = h5.f516c;
        int i2 = (int) (j5 >> 32);
        int i3 = (int) (j5 & 4294967295L);
        int iMin = Math.min(i2, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iH = p031l0.c.h(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        P pE = g2.e(p031l0.c.a(iMin, iMin2, Math.min(iH, i3), i3 != Integer.MAX_VALUE ? Math.min(iH, i3) : Integer.MAX_VALUE));
        Map map = this.f233G;
        F1.j.b(map);
        return j2.x(i2, i3, map, new h(pE, 0));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return K0(interfaceC0517o).a(i2, interfaceC0517o.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        List list;
        if (this.f3055t) {
            InterfaceC0315q interfaceC0315qD = f2.f6678h.f4586i.d();
            H h2 = K0(f2).f204n;
            if (h2 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j2 = h2.f516c;
            float f3 = (int) (j2 >> 32);
            o oVar = h2.f515b;
            boolean z2 = ((f3 > oVar.f564d ? 1 : (f3 == oVar.f564d ? 0 : -1)) < 0 || oVar.f563c || (((float) ((int) (j2 & 4294967295L))) > oVar.f565e ? 1 : (((float) ((int) (j2 & 4294967295L))) == oVar.f565e ? 0 : -1)) < 0) && !p031l0.c.t(this.f241y, 3);
            if (z2) {
                p003b0.d dVarG = S0.h.g(0L, S1.b.y((int) (j2 >> 32), (int) (j2 & 4294967295L)));
                interfaceC0315qD.k();
                InterfaceC0315q.e(interfaceC0315qD, dVarG);
            }
            try {
                D d2 = this.f238v.a;
                N0.j jVar = d2.f499m;
                if (jVar == null) {
                    jVar = N0.j.f2329b;
                }
                N0.j jVar2 = jVar;
                M m2 = d2.f500n;
                if (m2 == null) {
                    m2 = M.f4411d;
                }
                M m3 = m2;
                p010e0.e eVar = d2.p;
                if (eVar == null) {
                    eVar = p010e0.g.a;
                }
                p010e0.e eVar2 = eVar;
                AbstractC0313o abstractC0313oB = d2.a.b();
                o oVar2 = h2.f515b;
                if (abstractC0313oB != null) {
                    o.h(oVar2, interfaceC0315qD, abstractC0313oB, this.f238v.a.a.c(), m3, jVar2, eVar2);
                } else {
                    InterfaceC0317t interfaceC0317t = this.E;
                    long jA = interfaceC0317t != null ? interfaceC0317t.a() : C0316s.f4449g;
                    if (jA == 16) {
                        jA = this.f238v.b() != 16 ? this.f238v.b() : C0316s.f4444b;
                    }
                    o.g(oVar2, interfaceC0315qD, jA, m3, jVar2, eVar2);
                }
                if (z2) {
                    interfaceC0315qD.c();
                }
                f fVar = this.f236J;
                if (fVar != null && fVar.f223c) {
                    list = this.f231C;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                C0043g c0043g = this.f237u;
                int length = c0043g.a.length();
                List list2 = c0043g.f546d;
                if (list2 == null) {
                    list = this.f231C;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0041e c0041e = (C0041e) list2.get(i2);
                    if (!(c0041e.a instanceof AbstractC0049m) || !AbstractC0044h.c(0, length, c0041e.f541b, c0041e.f542c)) {
                    }
                }
                list = this.f231C;
                if (list != null || list.isEmpty()) {
                    return;
                }
                f2.a();
            } catch (Throwable th) {
                if (z2) {
                    interfaceC0315qD.c();
                }
                throw th;
            }
        }
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return O.k(K0(interfaceC0517o).d(interfaceC0517o.getLayoutDirection()).a());
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return O.k(K0(interfaceC0517o).d(interfaceC0517o.getLayoutDirection()).c());
    }

    @Override // p052t0.m0
    public final void o(A0.i iVar) {
        int i2 = 2;
        g gVar = this.f235I;
        if (gVar == null) {
            gVar = new g(this, 0);
            this.f235I = gVar;
        }
        C0043g c0043g = this.f237u;
        J1.d[] dVarArr = s.a;
        iVar.c(p.f173u, S1.a.F(c0043g));
        f fVar = this.f236J;
        if (fVar != null) {
            C0043g c0043g2 = fVar.f222b;
            A0.t tVar = p.f174v;
            J1.d[] dVarArr2 = s.a;
            J1.d dVar = dVarArr2[14];
            tVar.a(iVar, c0043g2);
            boolean z2 = fVar.f223c;
            A0.t tVar2 = p.f175w;
            J1.d dVar2 = dVarArr2[15];
            tVar2.a(iVar, Boolean.valueOf(z2));
        }
        iVar.c(A0.h.f109j, new A0.a(null, new g(this, 1)));
        iVar.c(A0.h.f110k, new A0.a(null, new g(this, i2)));
        iVar.c(A0.h.f111l, new A0.a(null, new y(this, 2)));
        s.c(iVar, gVar);
    }

    @Override // p052t0.m0
    public final boolean w() {
        return true;
    }
}
