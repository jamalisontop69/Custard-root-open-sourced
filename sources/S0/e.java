package S0;

import J.InterfaceC0119f0;
import J.W0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W0 f2775j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(InterfaceC0119f0 interfaceC0119f0, int i2) {
        super(2);
        this.f2774i = i2;
        this.f2775j = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        p050s1.m mVar = p050s1.m.a;
        W0 w2 = this.f2775j;
        int i2 = 0;
        switch (this.f2774i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    ((E1.e) w2.getValue()).i(rVar, 0);
                }
                break;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    h.i(A0.j.a(V.l.f3043b, false, d.f2767j), R.f.b(-533674951, new e((InterfaceC0119f0) w2, i2), rVar2), rVar2, 48);
                }
                break;
            default:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    J.B b2 = o.a;
                    ((E1.e) w2.getValue()).i(rVar3, 0);
                }
                break;
        }
        return mVar;
    }
}
