package S0;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class n extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B f2796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.a f2797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C f2798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.e f2799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2801n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(B b2, E1.a aVar, C c2, R.a aVar2, int i2, int i3) {
        super(2);
        this.f2796i = b2;
        this.f2797j = aVar;
        this.f2798k = c2;
        this.f2799l = aVar2;
        this.f2800m = i2;
        this.f2801n = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f2800m | 1);
        int i2 = this.f2801n;
        R.a aVar = (R.a) this.f2799l;
        o.a(this.f2796i, this.f2797j, this.f2798k, aVar, (J.r) obj, iW, i2);
        return p050s1.m.a;
    }
}
