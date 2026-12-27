package G;

import J.C0114d;

/* JADX INFO: renamed from: G.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0076h0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.o f1125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f1127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f1128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f1129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1130n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076h0(V.o oVar, long j2, float f2, long j3, int i2, int i3) {
        super(2);
        this.f1125i = oVar;
        this.f1126j = j2;
        this.f1127k = f2;
        this.f1128l = j3;
        this.f1129m = i2;
        this.f1130n = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f1130n | 1);
        long j2 = this.f1126j;
        float f2 = this.f1127k;
        AbstractC0088n0.a(this.f1125i, j2, f2, this.f1128l, this.f1129m, (J.r) obj, iW);
        return p050s1.m.a;
    }
}
