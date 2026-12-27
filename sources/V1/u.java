package V1;

import G.p0;

/* JADX INFO: loaded from: classes.dex */
public final class u implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.a f3161i;

    public /* synthetic */ u(E1.a aVar, int i2) {
        this.f3160h = i2;
        this.f3161i = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3160h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    p0.f(this.f3161i, null, false, null, null, null, null, null, null, AbstractC0212d.a, rVar, 805306368, 510);
                }
                break;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    p0.f(this.f3161i, null, false, null, null, null, null, null, null, Y1.M.f3424h, rVar2, 805306368, 510);
                }
                break;
        }
        return p050s1.m.a;
    }
}
