package C;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.W0;
import M1.InterfaceC0190y;
import android.graphics.Typeface;
import android.text.Spannable;
import p030l.C0376d;
import p030l.C0386n;
import p039o.C0436d0;
import p039o.C0454m0;
import p039o.C0466t;
import p066y.k0;

/* JADX INFO: loaded from: classes.dex */
public final class I extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f287k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(int i2, E1.c cVar, Object obj) {
        super(3);
        this.f285i = i2;
        this.f287k = cVar;
        this.f286j = obj;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        switch (this.f285i) {
            case 0:
                J.r rVar = (J.r) obj2;
                ((Number) obj3).intValue();
                rVar.U(759876635);
                Object objK = rVar.K();
                J.Z z2 = C0132m.a;
                if (objK == z2) {
                    objK = C0114d.D((E1.a) this.f286j);
                    rVar.e0(objK);
                }
                W0 w2 = (W0) objK;
                Object objK2 = rVar.K();
                if (objK2 == z2) {
                    objK2 = new C0376d(new p003b0.c(((p003b0.c) w2.getValue()).a), M.f298b, new p003b0.c(M.f299c), 8);
                    rVar.e0(objK2);
                }
                C0376d c0376d = (C0376d) objK2;
                p050s1.m mVar = p050s1.m.a;
                boolean zI = rVar.i(c0376d);
                Object objK3 = rVar.K();
                if (zI || objK3 == z2) {
                    objK3 = new L(w2, c0376d, null);
                    rVar.e0(objK3);
                }
                C0114d.e((E1.e) objK3, rVar, mVar);
                C0386n c0386n = c0376d.f5210c;
                boolean zG = rVar.g(c0386n);
                Object objK4 = rVar.K();
                if (zG || objK4 == z2) {
                    objK4 = new H(c0386n, 0);
                    rVar.e0(objK4);
                }
                V.o oVar = (V.o) ((E1.c) this.f287k).k((E1.a) objK4);
                rVar.r(false);
                return oVar;
            case 1:
                C0.D d2 = (C0.D) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                H0.r rVar2 = d2.f492f;
                H0.l lVar = d2.f489c;
                if (lVar == null) {
                    lVar = H0.l.f1434j;
                }
                H0.j jVar = d2.f490d;
                H0.j jVar2 = new H0.j(jVar != null ? jVar.a : 0);
                H0.k kVar = d2.f491e;
                ((Spannable) this.f286j).setSpan(new F0.b((Typeface) ((E1.g) this.f287k).f(rVar2, lVar, jVar2, new H0.k(kVar != null ? kVar.a : 1)), 1), iIntValue, iIntValue2, 33);
                return p050s1.m.a;
            case 2:
                J.r rVar3 = (J.r) obj2;
                ((Number) obj3).intValue();
                rVar3.U(-353972293);
                p033m.Q qA = ((p033m.P) this.f286j).a((p044q.j) this.f287k, rVar3);
                boolean zG2 = rVar3.g(qA);
                Object objK5 = rVar3.K();
                if (zG2 || objK5 == C0132m.a) {
                    objK5 = new p033m.T(qA);
                    rVar3.e0(objK5);
                }
                p033m.T t2 = (p033m.T) objK5;
                rVar3.r(false);
                return t2;
            case 3:
                J.r rVar4 = (J.r) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && rVar4.A()) {
                    rVar4.P();
                } else {
                    Object objK6 = rVar4.K();
                    if (objK6 == C0132m.a) {
                        objK6 = new p036n.j();
                        rVar4.e0(objK6);
                    }
                    p036n.j jVar3 = (p036n.j) objK6;
                    jVar3.a.clear();
                    ((E1.c) this.f287k).k(jVar3);
                    jVar3.a((p036n.c) this.f286j, rVar4, 0);
                }
                return p050s1.m.a;
            case 4:
                p037n0.s sVar = (p037n0.s) obj;
                p037n0.s sVar2 = (p037n0.s) obj2;
                long j2 = ((p003b0.c) obj3).a;
                C0454m0 c0454m0 = (C0454m0) this.f286j;
                if (((Boolean) c0454m0.f6027x.k(sVar)).booleanValue()) {
                    if (!c0454m0.f6015C) {
                        if (c0454m0.f6013A == null) {
                            c0454m0.f6013A = O1.j.a(Integer.MAX_VALUE, 6, null);
                        }
                        c0454m0.f6015C = true;
                        M1.A.p(c0454m0.w0(), null, null, new p039o.K(c0454m0, null), 3);
                    }
                    S1.a.n((p040o0.b) this.f287k, sVar);
                    long jG = p003b0.c.g(sVar2.f5717c, j2);
                    O1.g gVar = c0454m0.f6013A;
                    if (gVar != null) {
                        gVar.y(new C0466t(jG));
                    }
                }
                return p050s1.m.a;
            default:
                J.r rVar5 = (J.r) obj2;
                ((Number) obj3).intValue();
                rVar5.U(-102778667);
                Object objK7 = rVar5.K();
                J.Z z3 = C0132m.a;
                if (objK7 == z3) {
                    J.A a = new J.A(C0114d.z(rVar5));
                    rVar5.e0(a);
                    objK7 = a;
                }
                InterfaceC0190y interfaceC0190y = ((J.A) objK7).f1728h;
                Object objK8 = rVar5.K();
                if (objK8 == z3) {
                    objK8 = C0114d.M(null, J.Z.f1892m);
                    rVar5.e0(objK8);
                }
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK8;
                InterfaceC0119f0 interfaceC0119f0P = C0114d.P((E1.c) this.f287k, rVar5);
                p044q.j jVar4 = (p044q.j) this.f286j;
                boolean zG3 = rVar5.g(jVar4);
                Object objK9 = rVar5.K();
                if (zG3 || objK9 == z3) {
                    objK9 = new C0436d0(interfaceC0119f0, 15, jVar4);
                    rVar5.e0(objK9);
                }
                C0114d.c(jVar4, (E1.c) objK9, rVar5);
                V.l lVar2 = V.l.f3043b;
                boolean zI2 = rVar5.i(interfaceC0190y) | rVar5.g(jVar4) | rVar5.g(interfaceC0119f0P);
                Object objK10 = rVar5.K();
                if (zI2 || objK10 == z3) {
                    k0 k0Var = new k0((R1.d) interfaceC0190y, interfaceC0119f0, (p044q.j) this.f286j, interfaceC0119f0P, null);
                    rVar5.e0(k0Var);
                    objK10 = k0Var;
                }
                V.o oVarA = p037n0.z.a(lVar2, jVar4, (E1.e) objK10);
                rVar5.r(false);
                return oVarA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, int i2, Object obj2) {
        super(3);
        this.f285i = i2;
        this.f286j = obj;
        this.f287k = obj2;
    }
}
