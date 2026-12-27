package G;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class K extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p016g0.b f916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f920m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(p019h0.I i2, String str, V.o oVar, long j2, int i3) {
        super(2);
        this.f916i = i2;
        this.f917j = str;
        this.f918k = oVar;
        this.f919l = j2;
        this.f920m = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f920m | 1);
        String str = this.f917j;
        L.b((p019h0.I) this.f916i, str, this.f918k, this.f919l, (J.r) obj, iW);
        return p050s1.m.a;
    }
}
