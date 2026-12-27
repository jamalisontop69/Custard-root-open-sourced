package C;

import J.C0114d;

/* JADX INFO: renamed from: C.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016e extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0025n f371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N0.h f373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V.o f376n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f377o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0016e(InterfaceC0025n interfaceC0025n, boolean z2, N0.h hVar, boolean z3, long j2, V.o oVar, int i2) {
        super(2);
        this.f371i = interfaceC0025n;
        this.f372j = z2;
        this.f373k = hVar;
        this.f374l = z3;
        this.f375m = j2;
        this.f376n = oVar;
        this.f377o = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f377o | 1);
        N0.h hVar = this.f373k;
        boolean z2 = this.f374l;
        K1.j.e(this.f371i, this.f372j, hVar, z2, this.f375m, this.f376n, (J.r) obj, iW);
        return p050s1.m.a;
    }
}
