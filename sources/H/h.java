package H;

import C0.C0046j;
import C0.D;
import C0.E;
import C0.K;
import C0.u;
import C0.v;
import C0.w;
import C0.x;
import J.W0;
import M1.C0183q;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.I;
import p006c0.L;
import p006c0.M;
import p006c0.P;
import p030l.h0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K f1372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K f1373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f1374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W0 f1375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.e f1376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f1377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W0 f1378o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(K k2, K k3, float f2, h0 h0Var, E1.e eVar, boolean z2, h0 h0Var2) {
        super(2);
        this.f1372i = k2;
        this.f1373j = k3;
        this.f1374k = f2;
        this.f1375l = h0Var;
        this.f1376m = eVar;
        this.f1377n = z2;
        this.f1378o = h0Var2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        x xVar;
        w wVar;
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            K k2 = this.f1372i;
            D d2 = k2.a;
            K k3 = this.f1373j;
            D d3 = k3.a;
            N0.m mVar = E.f504d;
            N0.m mVar2 = d2.a;
            N0.m mVar3 = d3.a;
            boolean z2 = mVar2 instanceof N0.b;
            N0.m bVar = N0.l.a;
            float f2 = this.f1374k;
            if (!z2 && !(mVar3 instanceof N0.b)) {
                long jT = I.t(mVar2.a(), mVar3.a(), f2);
                if (jT != 16) {
                    bVar = new N0.c(jT);
                }
            } else if (z2 && (mVar3 instanceof N0.b)) {
                AbstractC0313o abstractC0313o = (AbstractC0313o) E.b(((N0.b) mVar2).a, ((N0.b) mVar3).a, f2);
                float fK = H1.a.K(((N0.b) mVar2).f2320b, ((N0.b) mVar3).f2320b, f2);
                if (abstractC0313o != null) {
                    if (abstractC0313o instanceof P) {
                        long jM = K1.j.M(fK, ((P) abstractC0313o).a);
                        if (jM != 16) {
                            bVar = new N0.c(jM);
                        }
                    } else {
                        if (!(abstractC0313o instanceof L)) {
                            throw new C0183q();
                        }
                        bVar = new N0.b((L) abstractC0313o, fK);
                    }
                }
            } else {
                bVar = (N0.m) E.b(mVar2, mVar3, f2);
            }
            N0.m mVar4 = bVar;
            H0.r rVar2 = (H0.r) E.b(d2.f492f, d3.f492f, f2);
            long jC = E.c(d2.f488b, d3.f488b, f2);
            H0.l lVar = d2.f489c;
            if (lVar == null) {
                lVar = H0.l.f1434j;
            }
            H0.l lVar2 = d3.f489c;
            if (lVar2 == null) {
                lVar2 = H0.l.f1434j;
            }
            H0.l lVar3 = new H0.l(K1.j.t(H1.a.L(f2, lVar.f1438h, lVar2.f1438h), 1, 1000));
            H0.j jVar = (H0.j) E.b(d2.f490d, d3.f490d, f2);
            H0.k kVar = (H0.k) E.b(d2.f491e, d3.f491e, f2);
            String str = (String) E.b(d2.f493g, d3.f493g, f2);
            long jC2 = E.c(d2.f494h, d3.f494h, f2);
            N0.a aVar = d2.f495i;
            float f3 = aVar != null ? aVar.a : 0.0f;
            N0.a aVar2 = d3.f495i;
            float fK2 = H1.a.K(f3, aVar2 != null ? aVar2.a : 0.0f, f2);
            N0.n nVar = N0.n.f2332c;
            N0.n nVar2 = d2.f496j;
            if (nVar2 == null) {
                nVar2 = nVar;
            }
            N0.n nVar3 = d3.f496j;
            if (nVar3 != null) {
                nVar = nVar3;
            }
            N0.n nVar4 = new N0.n(H1.a.K(nVar2.a, nVar.a, f2), H1.a.K(nVar2.f2333b, nVar.f2333b, f2));
            J0.b bVar2 = (J0.b) E.b(d2.f497k, d3.f497k, f2);
            long jT2 = I.t(d2.f498l, d3.f498l, f2);
            N0.j jVar2 = (N0.j) E.b(d2.f499m, d3.f499m, f2);
            M m2 = d2.f500n;
            if (m2 == null) {
                m2 = new M();
            }
            M m3 = d3.f500n;
            if (m3 == null) {
                m3 = new M();
            }
            long jT3 = I.t(m2.a, m3.a, f2);
            long j2 = m2.f4412b;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            long j3 = m3.f4412b;
            M m4 = new M(jT3, (((long) Float.floatToRawIntBits(H1.a.K(fIntBitsToFloat, Float.intBitsToFloat((int) (j3 >> 32)), f2))) << 32) | (((long) Float.floatToRawIntBits(H1.a.K(Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 & 4294967295L)), f2))) & 4294967295L), H1.a.K(m2.f4413c, m3.f4413c, f2));
            x xVar2 = d2.f501o;
            if (xVar2 == null && d3.f501o == null) {
                xVar = null;
            } else {
                if (xVar2 == null) {
                    xVar2 = x.a;
                }
                xVar = xVar2;
            }
            D d4 = new D(mVar4, jC, lVar3, jVar, kVar, rVar2, str, jC2, new N0.a(fK2), nVar4, bVar2, jT2, jVar2, m4, xVar, (p010e0.e) E.b(d2.p, d3.p, f2));
            int i2 = v.f591b;
            u uVar = k2.f526b;
            N0.i iVar = new N0.i(uVar.a);
            u uVar2 = k3.f526b;
            int i3 = ((N0.i) E.b(iVar, new N0.i(uVar2.a), f2)).a;
            int i4 = ((N0.k) E.b(new N0.k(uVar.f583b), new N0.k(uVar2.f583b), f2)).a;
            long jC3 = E.c(uVar.f584c, uVar2.f584c, f2);
            N0.o oVar = uVar.f585d;
            if (oVar == null) {
                oVar = N0.o.f2334c;
            }
            N0.o oVar2 = uVar2.f585d;
            if (oVar2 == null) {
                oVar2 = N0.o.f2334c;
            }
            N0.o oVar3 = new N0.o(E.c(oVar.a, oVar2.a, f2), E.c(oVar.f2335b, oVar2.f2335b, f2));
            w wVar2 = uVar.f586e;
            w wVar3 = uVar2.f586e;
            if (wVar2 == null && wVar3 == null) {
                wVar = null;
            } else {
                w wVar4 = w.f592c;
                if (wVar2 == null) {
                    wVar2 = wVar4;
                }
                if (wVar3 == null) {
                    wVar3 = wVar4;
                }
                boolean z3 = wVar2.a;
                boolean z4 = wVar3.a;
                if (z3 != z4) {
                    wVar2 = new w(((C0046j) E.b(new C0046j(wVar2.f593b), new C0046j(wVar3.f593b), f2)).a, ((Boolean) E.b(Boolean.valueOf(z3), Boolean.valueOf(z4), f2)).booleanValue());
                }
                wVar = wVar2;
            }
            K k4 = new K(d4, new u(i3, i4, jC3, oVar3, wVar, (N0.g) E.b(uVar.f587f, uVar2.f587f, f2), ((N0.e) E.b(new N0.e(uVar.f588g), new N0.e(uVar2.f588g), f2)).a, ((N0.d) E.b(new N0.d(uVar.f589h), new N0.d(uVar2.f589h), f2)).a, (N0.p) E.b(uVar.f590i, uVar2.f590i, f2)));
            if (this.f1377n) {
                k4 = K.a(k4, ((C0316s) this.f1378o.getValue()).a, 0L, null, null, 0L, 0L, null, null, 16777214);
            }
            q.b(((C0316s) this.f1375l.getValue()).a, k4, this.f1376m, rVar, 0);
        }
        return p050s1.m.a;
    }
}
