package H;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class n extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f1412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1413k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(long j2, E1.e eVar, int i2) {
        super(2);
        this.f1411i = j2;
        this.f1412j = eVar;
        this.f1413k = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f1413k | 1);
        q.c(this.f1411i, this.f1412j, (J.r) obj, iW);
        return p050s1.m.a;
    }
}
