package p008d0;

import E1.c;
import F1.k;
import K1.j;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f4545j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i2) {
        super(1);
        this.f4544i = i2;
        this.f4545j = qVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f4544i) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                q qVar = this.f4545j;
                return Double.valueOf(qVar.f4557n.a(j.r(dDoubleValue, qVar.f4548e, qVar.f4549f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                q qVar2 = this.f4545j;
                return Double.valueOf(j.r(qVar2.f4554k.a(dDoubleValue2), qVar2.f4548e, qVar2.f4549f));
        }
    }
}
