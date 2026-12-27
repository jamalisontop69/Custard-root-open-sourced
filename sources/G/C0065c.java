package G;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: G.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0065c extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f1064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.e f1065k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0065c(E1.e eVar, E1.e eVar2, int i2) {
        super(2);
        this.f1063i = i2;
        this.f1064j = eVar;
        this.f1065k = eVar2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = 1;
        p050s1.m mVar = p050s1.m.a;
        E1.e eVar = this.f1064j;
        E1.e eVar2 = this.f1065k;
        switch (this.f1063i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.f(V.l.f3043b, AbstractC0085m.f1182g).g(new HorizontalAlignElement(eVar == null ? V.b.f3031s : V.b.f3032t));
                    p046r0.H hE = AbstractC0492o.e(V.b.f3021h, false);
                    int i3 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarG);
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar, i3, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    eVar2.i(rVar, 0);
                    rVar.r(true);
                }
                return mVar;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    rVar2.U(1497073862);
                    if (eVar != null) {
                        eVar.i(rVar2, 0);
                    }
                    rVar2.r(false);
                    eVar2.i(rVar2, 0);
                }
                return mVar;
            default:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    float f2 = AbstractC0085m.a;
                    AbstractC0085m.b(R.f.b(1887135077, new C0065c(eVar, (R.a) eVar2, i2), rVar3), rVar3, 438);
                }
                return mVar;
        }
    }
}
