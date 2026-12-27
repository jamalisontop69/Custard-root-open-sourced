package Y1;

import J.InterfaceC0119f0;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f3697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3700k;

    public k1(long j2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2) {
        this.f3697h = j2;
        this.f3698i = interfaceC0119f0;
        this.f3699j = interfaceC0119f1;
        this.f3700k = interfaceC0119f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        String str;
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            if (A1.c(this.f3698i)) {
                str = ((Boolean) this.f3699j.getValue()).booleanValue() ? "enabling" : "disabling";
            } else {
                InterfaceC0119f0 interfaceC0119f0 = this.f3700k;
                if (F1.j.a((Boolean) interfaceC0119f0.getValue(), Boolean.TRUE)) {
                    str = "on";
                } else {
                    str = F1.j.a((Boolean) interfaceC0119f0.getValue(), Boolean.FALSE) ? "off" : "checking";
                }
            }
            G.G0.b(str, androidx.compose.foundation.layout.c.h(V.l.f3043b, 8, 2), this.f3697h, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f943o, rVar, 196656, 0, 65496);
        }
        return p050s1.m.a;
    }
}
