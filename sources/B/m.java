package B;

import A.y;
import A0.p;
import A0.s;
import C0.C0038b;
import C0.C0043g;
import C0.D;
import C0.K;
import C0.t;
import D0.B;
import V.n;
import java.util.LinkedHashMap;
import java.util.Map;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.InterfaceC0315q;
import p006c0.InterfaceC0317t;
import p006c0.M;
import p046r0.AbstractC0505c;
import p046r0.C0516n;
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
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n implements InterfaceC0550w, InterfaceC0543o, m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f248A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0317t f249B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Map f250C;
    public e D;
    public l E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public k f251F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f252u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public K f253v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public H0.e f254w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f255x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f256y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f257z;

    public final e I0() {
        if (this.D == null) {
            this.D = new e(this.f252u, this.f253v, this.f254w, this.f255x, this.f256y, this.f257z, this.f248A);
        }
        e eVar = this.D;
        F1.j.b(eVar);
        return eVar;
    }

    public final e J0(O0.b bVar) {
        e eVar;
        k kVar = this.f251F;
        if (kVar != null && kVar.f244c && (eVar = kVar.f245d) != null) {
            eVar.c(bVar);
            return eVar;
        }
        e eVarI0 = I0();
        eVarI0.c(bVar);
        return eVarI0;
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return J0(interfaceC0517o).a(i2, interfaceC0517o.getLayoutDirection());
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        long jA;
        boolean z2;
        t tVar;
        e eVarJ0 = J0(j2);
        O0.k layoutDirection = j2.getLayoutDirection();
        if (eVarJ0.f211g > 1) {
            b bVar = eVarJ0.f217m;
            K k2 = eVarJ0.f206b;
            O0.b bVar2 = eVarJ0.f213i;
            F1.j.b(bVar2);
            b bVarT = H1.a.t(bVar, layoutDirection, k2, bVar2, eVarJ0.f207c);
            eVarJ0.f217m = bVarT;
            jA = bVarT.a(j3, eVarJ0.f211g);
        } else {
            jA = j3;
        }
        C0038b c0038b = eVarJ0.f214j;
        if (c0038b == null || (tVar = eVarJ0.f218n) == null || tVar.b() || layoutDirection != eVarJ0.f219o || (!O0.a.b(jA, eVarJ0.p) && (O0.a.h(jA) != O0.a.h(eVarJ0.p) || O0.a.g(jA) < c0038b.b() || c0038b.f532d.f617d))) {
            C0038b c0038bB = eVarJ0.b(jA, layoutDirection);
            eVarJ0.p = jA;
            long jK = p031l0.c.k(jA, K1.j.d(O.k(c0038bB.d()), O.k(c0038bB.b())));
            eVarJ0.f216l = jK;
            eVarJ0.f215k = !p031l0.c.t(eVarJ0.f208d, 3) && (((float) ((int) (jK >> 32))) < c0038bB.d() || ((float) ((int) (jK & 4294967295L))) < c0038bB.b());
            eVarJ0.f214j = c0038bB;
            z2 = true;
        } else {
            if (!O0.a.b(jA, eVarJ0.p)) {
                C0038b c0038b2 = eVarJ0.f214j;
                F1.j.b(c0038b2);
                long jK2 = p031l0.c.k(jA, K1.j.d(O.k(Math.min(c0038b2.a.f2113i.b(), c0038b2.d())), O.k(c0038b2.b())));
                eVarJ0.f216l = jK2;
                eVarJ0.f215k = !p031l0.c.t(eVarJ0.f208d, 3) && (((float) ((int) (jK2 >> 32))) < c0038b2.d() || ((float) ((int) (jK2 & 4294967295L))) < c0038b2.b());
                eVarJ0.p = jA;
            }
            z2 = false;
        }
        t tVar2 = eVarJ0.f218n;
        if (tVar2 != null) {
            tVar2.b();
        }
        C0038b c0038b3 = eVarJ0.f214j;
        F1.j.b(c0038b3);
        long j4 = eVarJ0.f216l;
        if (z2) {
            AbstractC0534f.r(this, 2).W0();
            Map linkedHashMap = this.f250C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            C0516n c0516n = AbstractC0505c.a;
            B b2 = c0038b3.f532d;
            linkedHashMap.put(c0516n, Integer.valueOf(Math.round(b2.d(0))));
            linkedHashMap.put(AbstractC0505c.f6292b, Integer.valueOf(Math.round(b2.d(b2.f620g - 1))));
            this.f250C = linkedHashMap;
        }
        int i2 = (int) (j4 >> 32);
        int i3 = (int) (j4 & 4294967295L);
        int iMin = Math.min(i2, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iH = p031l0.c.h(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        P pE = g2.e(p031l0.c.a(iMin, iMin2, Math.min(iH, i3), i3 != Integer.MAX_VALUE ? Math.min(iH, i3) : Integer.MAX_VALUE));
        Map map = this.f250C;
        F1.j.b(map);
        return j2.x(i2, i3, map, new h(pE, 1));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return J0(interfaceC0517o).a(i2, interfaceC0517o.getLayoutDirection());
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        if (this.f3055t) {
            e eVarJ0 = J0(f2);
            C0038b c0038b = eVarJ0.f214j;
            if (c0038b == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.D + ", textSubstitution=" + this.f251F + ')').toString());
            }
            InterfaceC0315q interfaceC0315qD = f2.f6678h.f4586i.d();
            boolean z2 = eVarJ0.f215k;
            if (z2) {
                long j2 = eVarJ0.f216l;
                interfaceC0315qD.k();
                interfaceC0315qD.p(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L), 1);
            }
            try {
                D d2 = this.f253v.a;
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
                if (abstractC0313oB != null) {
                    c0038b.g(interfaceC0315qD, abstractC0313oB, this.f253v.a.a.c(), m3, jVar2, eVar2, 3);
                } else {
                    InterfaceC0317t interfaceC0317t = this.f249B;
                    long jA = interfaceC0317t != null ? interfaceC0317t.a() : C0316s.f4449g;
                    if (jA == 16) {
                        jA = this.f253v.b() != 16 ? this.f253v.b() : C0316s.f4444b;
                    }
                    c0038b.f(interfaceC0315qD, jA, m3, jVar2, eVar2, 3);
                }
            } finally {
                if (z2) {
                    interfaceC0315qD.c();
                }
            }
        }
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return O.k(J0(interfaceC0517o).d(interfaceC0517o.getLayoutDirection()).a());
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return O.k(J0(interfaceC0517o).d(interfaceC0517o.getLayoutDirection()).c());
    }

    @Override // p052t0.m0
    public final void o(A0.i iVar) {
        l lVar = this.E;
        if (lVar == null) {
            lVar = new l(this, 0);
            this.E = lVar;
        }
        C0043g c0043g = new C0043g(this.f252u, null, 6);
        J1.d[] dVarArr = s.a;
        iVar.c(p.f173u, S1.a.F(c0043g));
        k kVar = this.f251F;
        if (kVar != null) {
            boolean z2 = kVar.f244c;
            A0.t tVar = p.f175w;
            J1.d[] dVarArr2 = s.a;
            J1.d dVar = dVarArr2[15];
            tVar.a(iVar, Boolean.valueOf(z2));
            C0043g c0043g2 = new C0043g(kVar.f243b, null, 6);
            A0.t tVar2 = p.f174v;
            J1.d dVar2 = dVarArr2[14];
            tVar2.a(iVar, c0043g2);
        }
        iVar.c(A0.h.f109j, new A0.a(null, new l(this, 1)));
        iVar.c(A0.h.f110k, new A0.a(null, new l(this, 2)));
        iVar.c(A0.h.f111l, new A0.a(null, new y(this, 3)));
        s.c(iVar, lVar);
    }
}
