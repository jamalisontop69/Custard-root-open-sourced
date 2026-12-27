package Y1;

import J.InterfaceC0119f0;
import java.util.List;

/* JADX INFO: renamed from: Y1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0248m implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3716i;

    public /* synthetic */ C0248m(InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3715h = i2;
        this.f3716i = interfaceC0119f0;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        p050s1.m mVar = p050s1.m.a;
        InterfaceC0119f0 interfaceC0119f0 = this.f3716i;
        switch (this.f3715h) {
            case 0:
                J.r rVar = (J.r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue & 17) == 16 && rVar.A()) {
                    rVar.P();
                } else {
                    G.G0.b(S1.b.d(interfaceC0119f0) ? "pairing..." : "pair", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 0, 0, 131070);
                }
                break;
            case 1:
                J.r rVar2 = (J.r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue2 & 17) == 16 && rVar2.A()) {
                    rVar2.P();
                } else {
                    G.G0.b(((String) interfaceC0119f0.getValue()) != null ? "connected" : "connect", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                }
                break;
            case 2:
                J.r rVar3 = (J.r) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue3 & 17) == 16 && rVar3.A()) {
                    rVar3.P();
                } else {
                    List list = AbstractC0225a1.a;
                    G.G0.b(((Boolean) interfaceC0119f0.getValue()).booleanValue() ? "tap again to confirm" : "restore stock", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(G.N0.a)).f942n, rVar3, 0, 0, 65534);
                }
                break;
            case 3:
                J.r rVar4 = (J.r) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue4 & 17) == 16 && rVar4.A()) {
                    rVar4.P();
                } else {
                    List list2 = AbstractC0225a1.a;
                    G.G0.b(((String) interfaceC0119f0.getValue()) != null ? "turning on…" : "turn on custom systemux", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar4.l(G.N0.a)).f941m, rVar4, 0, 0, 65534);
                }
                break;
            default:
                J.r rVar5 = (J.r) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue5 & 17) == 16 && rVar5.A()) {
                    rVar5.P();
                } else {
                    float f2 = A1.a;
                    G.G0.b(((Boolean) interfaceC0119f0.getValue()).booleanValue() ? "Working…" : "Run", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar5, 0, 0, 131070);
                }
                break;
        }
        return mVar;
    }
}
