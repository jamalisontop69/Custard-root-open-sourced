package H;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import p045r.AbstractC0492o;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p066y.AbstractC0633d;

/* JADX INFO: loaded from: classes.dex */
public final class i extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1381k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i2, long j2, Object obj) {
        super(2);
        this.f1379i = i2;
        this.f1380j = j2;
        this.f1381k = obj;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1379i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    q.c(this.f1380j, (E1.e) this.f1381k, rVar, 0);
                }
                return p050s1.m.a;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    q.c(this.f1380j, (E1.e) this.f1381k, rVar2, 0);
                }
                return p050s1.m.a;
            default:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    long j2 = this.f1380j;
                    if (j2 != 9205357640488583168L) {
                        rVar3.U(1828881000);
                        V.o oVarF = androidx.compose.foundation.layout.d.f((V.o) this.f1381k, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), 0.0f, 0.0f, 12);
                        H hE = AbstractC0492o.e(V.b.f3022i, false);
                        int i2 = rVar3.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N = rVar3.n();
                        V.o oVarD = V.a.d(rVar3, oVarF);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n = C0537i.f6845b;
                        if (!(rVar3.a instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar3.Y();
                        if (rVar3.f1963O) {
                            rVar3.m(c0542n);
                        } else {
                            rVar3.h0();
                        }
                        C0114d.T(C0537i.f6848e, rVar3, hE);
                        C0114d.T(C0537i.f6847d, rVar3, interfaceC0142r0N);
                        C0536h c0536h = C0537i.f6849f;
                        if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i2))) {
                            B.j.m(i2, rVar3, i2, c0536h);
                        }
                        C0114d.T(C0537i.f6846c, rVar3, oVarD);
                        AbstractC0633d.b(null, rVar3, 0, 1);
                        rVar3.r(true);
                        rVar3.r(false);
                    } else {
                        rVar3.U(1829217412);
                        AbstractC0633d.b((V.o) this.f1381k, rVar3, 0, 0);
                        rVar3.r(false);
                    }
                }
                return p050s1.m.a;
        }
    }
}
