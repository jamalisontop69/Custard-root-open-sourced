package G;

import J.C0114d;
import p019h0.C0341f;

/* JADX INFO: loaded from: classes.dex */
public final class J extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0341f f906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f911n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C0341f c0341f, String str, V.o oVar, long j2, int i2, int i3) {
        super(2);
        this.f906i = c0341f;
        this.f907j = str;
        this.f908k = oVar;
        this.f909l = j2;
        this.f910m = i2;
        this.f911n = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f910m | 1);
        V.o oVar = this.f908k;
        long j2 = this.f909l;
        L.a(this.f906i, this.f907j, oVar, j2, (J.r) obj, iW, this.f911n);
        return p050s1.m.a;
    }
}
