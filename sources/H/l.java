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
public final class l extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W0 f1389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f1390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ K f1391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.e f1392m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(h0 h0Var, long j2, K k2, E1.e eVar, int i2) {
        super(2);
        this.f1388i = i2;
        this.f1389j = h0Var;
        this.f1390k = j2;
        this.f1391l = k2;
        this.f1392m = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1388i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.l lVar = V.l.f3043b;
                    W0 w2 = this.f1389j;
                    boolean zG = rVar.g(w2);
                    Object objK = rVar.K();
                    if (zG || objK == C0132m.a) {
                        objK = new j((h0) w2, 1);
                        rVar.e0(objK);
                    }
                    V.o oVarA = androidx.compose.ui.graphics.a.a(lVar, (E1.c) objK);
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
                    q.b(this.f1390k, this.f1391l, this.f1392m, rVar, 0);
                    rVar.r(true);
                }
                return p050s1.m.a;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    V.l lVar2 = V.l.f3043b;
                    W0 w3 = this.f1389j;
                    boolean zG2 = rVar2.g(w3);
                    Object objK2 = rVar2.K();
                    if (zG2 || objK2 == C0132m.a) {
                        objK2 = new j((h0) w3, 2);
                        rVar2.e0(objK2);
                    }
                    V.o oVarA2 = androidx.compose.ui.graphics.a.a(lVar2, (E1.c) objK2);
                    H hE2 = AbstractC0492o.e(V.b.f3021h, false);
                    int i3 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar2.n();
                    V.o oVarD2 = V.a.d(rVar2, oVarA2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    if (!(rVar2.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n2);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar2, hE2);
                    C0114d.T(C0537i.f6847d, rVar2, interfaceC0142r0N2);
                    C0536h c0536h2 = C0537i.f6849f;
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar2, i3, c0536h2);
                    }
                    C0114d.T(C0537i.f6846c, rVar2, oVarD2);
                    q.b(this.f1390k, this.f1391l, this.f1392m, rVar2, 0);
                    rVar2.r(true);
                }
                return p050s1.m.a;
        }
    }
}
