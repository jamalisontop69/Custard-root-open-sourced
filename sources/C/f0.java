package C;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.W0;
import p030l.C0388p;
import p055u0.AbstractC0596i0;
import p066y.q0;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f385j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(Object obj, int i2) {
        super(3);
        this.f384i = i2;
        this.f385j = obj;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        p053t1.u uVar = p053t1.u.f6912h;
        int i2 = 1;
        J.Z z2 = C0132m.a;
        int i3 = 0;
        Object obj4 = this.f385j;
        switch (this.f384i) {
            case 0:
                V.o oVar = (V.o) obj;
                J.r rVar = (J.r) obj2;
                ((Number) obj3).intValue();
                rVar.U(1980580247);
                O0.b bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
                Object objK = rVar.K();
                if (objK == z2) {
                    objK = C0114d.M(new O0.j(0L), J.Z.f1892m);
                    rVar.e0(objK);
                }
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
                Y y2 = (Y) obj4;
                boolean zI = rVar.i(y2);
                Object objK2 = rVar.K();
                if (zI || objK2 == z2) {
                    objK2 = new d0(y2, 0, interfaceC0119f0);
                    rVar.e0(objK2);
                }
                E1.a aVar = (E1.a) objK2;
                boolean zG = rVar.g(bVar);
                Object objK3 = rVar.K();
                if (zG || objK3 == z2) {
                    objK3 = new e0(bVar, interfaceC0119f0, i2);
                    rVar.e0(objK3);
                }
                C0388p c0388p = M.a;
                V.o oVarB = V.a.b(oVar, new I(aVar, i3, (E1.c) objK3));
                rVar.r(false);
                return oVarB;
            case 1:
                p046r0.P pE = ((p046r0.G) obj2).e(((O0.a) obj3).a);
                return ((p046r0.J) obj).x(pE.f6274h, pE.f6275i, uVar, new C0034x(pE, 17, (p027k.w) obj4));
            case 2:
                long j2 = ((p003b0.c) obj3).a;
                ((E1.c) obj4).k(new p003b0.c(((p037n0.s) obj2).f5717c));
                return p050s1.m.a;
            case 3:
                long j3 = ((O0.a) obj3).a;
                long j4 = ((q0) obj4).f7781f;
                p046r0.P pE2 = ((p046r0.G) obj2).e(O0.a.a(j3, K1.j.t((int) (j4 >> 32), O0.a.j(j3), O0.a.h(j3)), 0, K1.j.t((int) (j4 & 4294967295L), O0.a.i(j3), O0.a.g(j3)), 0, 10));
                return ((p046r0.J) obj).x(pE2.f6274h, pE2.f6275i, uVar, new B.h(pE2, 11));
            default:
                J.r rVar2 = (J.r) obj2;
                ((Number) obj3).intValue();
                rVar2.U(1582736677);
                O0.b bVar2 = (O0.b) rVar2.l(AbstractC0596i0.f7264f);
                H0.e eVar = (H0.e) rVar2.l(AbstractC0596i0.f7267i);
                O0.k kVar = (O0.k) rVar2.l(AbstractC0596i0.f7270l);
                C0.K k2 = (C0.K) obj4;
                boolean zG2 = rVar2.g(k2) | rVar2.g(kVar);
                Object objK4 = rVar2.K();
                if (zG2 || objK4 == z2) {
                    objK4 = K1.j.Q(k2, kVar);
                    rVar2.e0(objK4);
                }
                C0.K k3 = (C0.K) objK4;
                boolean zG3 = rVar2.g(eVar) | rVar2.g(k3);
                Object objK5 = rVar2.K();
                if (zG3 || objK5 == z2) {
                    C0.D d2 = k3.a;
                    H0.r rVar3 = d2.f492f;
                    H0.l lVar = d2.f489c;
                    if (lVar == null) {
                        lVar = H0.l.f1434j;
                    }
                    H0.j jVar = d2.f490d;
                    int i4 = jVar != null ? jVar.a : 0;
                    H0.k kVar2 = d2.f491e;
                    objK5 = ((H0.f) eVar).b(rVar3, lVar, i4, kVar2 != null ? kVar2.a : 1);
                    rVar2.e0(objK5);
                }
                W0 w2 = (W0) objK5;
                Object objK6 = rVar2.K();
                Object obj5 = objK6;
                if (objK6 == z2) {
                    Object value = w2.getValue();
                    q0 q0Var = new q0();
                    q0Var.a = kVar;
                    q0Var.f7777b = bVar2;
                    q0Var.f7778c = eVar;
                    q0Var.f7779d = k2;
                    q0Var.f7780e = value;
                    q0Var.f7781f = p066y.e0.a(k2, bVar2, eVar, p066y.e0.a, 1);
                    rVar2.e0(q0Var);
                    obj5 = q0Var;
                }
                q0 q0Var2 = (q0) obj5;
                Object value2 = w2.getValue();
                if (kVar != q0Var2.a || !F1.j.a(bVar2, q0Var2.f7777b) || !F1.j.a(eVar, q0Var2.f7778c) || !F1.j.a(k3, q0Var2.f7779d) || !F1.j.a(value2, q0Var2.f7780e)) {
                    q0Var2.a = kVar;
                    q0Var2.f7777b = bVar2;
                    q0Var2.f7778c = eVar;
                    q0Var2.f7779d = k3;
                    q0Var2.f7780e = value2;
                    q0Var2.f7781f = p066y.e0.a(k3, bVar2, eVar, p066y.e0.a, 1);
                }
                V.l lVar2 = V.l.f3043b;
                boolean zI2 = rVar2.i(q0Var2);
                Object objK7 = rVar2.K();
                if (zI2 || objK7 == z2) {
                    objK7 = new f0(q0Var2, 3);
                    rVar2.e0(objK7);
                }
                V.o oVarB2 = androidx.compose.ui.layout.a.b(lVar2, (E1.f) objK7);
                rVar2.r(false);
                return oVarB2;
        }
    }
}
