package Y1;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import p019h0.C0341f;
import p045r.AbstractC0488k;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f3504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3506j;

    public V0(long j2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1) {
        this.f3504h = j2;
        this.f3505i = interfaceC0119f0;
        this.f3506j = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            V.l lVar = V.l.f3043b;
            float f2 = 8;
            V.o oVarH = androidx.compose.foundation.layout.c.h(lVar, 10, f2);
            p045r.O oA = p045r.N.a(AbstractC0488k.g(f2), V.b.f3030r, rVar, 54);
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarH);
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
            C0114d.T(C0537i.f6848e, rVar, oA);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar, i2, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            C0341f c0341fD = ((Boolean) this.f3505i.getValue()).booleanValue() ? K1.j.D() : K1.j.C();
            V.o oVarG = androidx.compose.foundation.layout.d.g(lVar, 16);
            long j2 = this.f3504h;
            G.L.a(c0341fD, null, oVarG, j2, rVar, 432, 0);
            String str = (String) this.f3506j.getValue();
            if (str == null) {
                str = "";
            }
            G.G0.b(str, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f940l, rVar, 0, 0, 65530);
            rVar.r(true);
        }
        return p050s1.m.a;
    }
}
