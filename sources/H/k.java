package H;

import C0.K;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.W0;
import p030l.h0;
import p045r.AbstractC0492o;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W0 f1384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f1386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.e f1387l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h0 h0Var, long j2, K k2, E1.e eVar) {
        super(3);
        this.f1384i = h0Var;
        this.f1385j = j2;
        this.f1386k = k2;
        this.f1387l = eVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        V.o oVar = (V.o) obj;
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.g(oVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            W0 w2 = this.f1384i;
            boolean zG = rVar.g(w2);
            Object objK = rVar.K();
            if (zG || objK == C0132m.a) {
                objK = new j((h0) w2, 0);
                rVar.e0(objK);
            }
            V.o oVarA = androidx.compose.ui.graphics.a.a(oVar, (E1.c) objK);
            H hE = AbstractC0492o.e(V.b.f3021h, false);
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarA);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, hE);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar, i2, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            q.b(this.f1385j, this.f1386k, this.f1387l, rVar, 0);
            rVar.r(true);
        }
        return p050s1.m.a;
    }
}
