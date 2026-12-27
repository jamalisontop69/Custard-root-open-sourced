package G;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class G extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.o f886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f889l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(V.o oVar, float f2, long j2, int i2) {
        super(2);
        this.f886i = oVar;
        this.f887j = f2;
        this.f888k = j2;
        this.f889l = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f889l | 1);
        long j2 = this.f888k;
        p0.c(this.f886i, this.f887j, j2, (J.r) obj, iW);
        return p050s1.m.a;
    }
}
