package Y1;

import G.AbstractC0088n0;
import G.AbstractC0098y;
import G.C0096w;
import J.InterfaceC0119f0;
import p045r.AbstractC0480c;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3714j;

    public l1(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2) {
        this.f3712h = interfaceC0119f0;
        this.f3713i = interfaceC0119f1;
        this.f3714j = interfaceC0119f2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e((p045r.P) obj, "$this$Button");
        if ((iIntValue & 17) == 16 && rVar.A()) {
            rVar.P();
        } else {
            boolean zC = A1.c(this.f3712h);
            V.l lVar = V.l.f3043b;
            if (zC) {
                rVar.U(1395948850);
                AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar, 16), ((C0096w) rVar.l(AbstractC0098y.a)).f1294s, 2, 0L, 0, rVar, 390);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(8));
                G.G0.b(((Boolean) this.f3713i.getValue()).booleanValue() ? "turning on" : "turning off", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f941m, rVar, 0, 0, 65534);
                rVar.r(false);
            } else if (F1.j.a((Boolean) this.f3714j.getValue(), Boolean.TRUE)) {
                rVar.U(1396473990);
                G.L.a(H1.a.z(), null, androidx.compose.foundation.layout.d.g(lVar, 16), 0L, rVar, 432, 8);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(6));
                G.G0.b("turn off", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f941m, rVar, 6, 0, 65534);
                rVar.r(false);
            } else {
                rVar.U(1396907463);
                G.L.a(H1.a.z(), null, androidx.compose.foundation.layout.d.g(lVar, 16), 0L, rVar, 432, 8);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(6));
                G.G0.b("turn on", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f941m, rVar, 6, 0, 65534);
                rVar.r(false);
            }
        }
        return p050s1.m.a;
    }
}
