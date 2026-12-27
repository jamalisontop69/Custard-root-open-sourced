package G;

import J.W0;

/* JADX INFO: renamed from: G.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0074g0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p010e0.h f1116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ W0 f1117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W0 f1118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ W0 f1119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W0 f1120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f1121o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0074g0(long j2, p010e0.h hVar, p030l.H h2, p030l.H h3, p030l.H h4, p030l.H h5, float f2, long j3) {
        super(1);
        this.f1115i = j2;
        this.f1116j = hVar;
        this.f1117k = h2;
        this.f1118l = h3;
        this.f1119m = h4;
        this.f1120n = h5;
        this.f1121o = f2;
        this.p = j3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        float f2;
        p010e0.d dVar = (p010e0.d) obj;
        AbstractC0088n0.d(dVar, 0.0f, 360.0f, this.f1115i, this.f1116j);
        float fFloatValue = (((Number) this.f1117k.getValue()).floatValue() * 216.0f) % 360.0f;
        float fFloatValue2 = ((Number) this.f1118l.getValue()).floatValue();
        W0 w2 = this.f1119m;
        float fAbs = Math.abs(fFloatValue2 - ((Number) w2.getValue()).floatValue());
        float fFloatValue3 = ((Number) w2.getValue()).floatValue() + ((Number) this.f1120n.getValue()).floatValue() + (fFloatValue - 90.0f);
        p010e0.h hVar = this.f1116j;
        if (p006c0.I.q(hVar.f4590c, 0)) {
            f2 = 0.0f;
        } else {
            f2 = ((this.f1121o / (AbstractC0088n0.f1210e / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC0088n0.d(dVar, f2 + fFloatValue3, Math.max(fAbs, 0.1f), this.p, hVar);
        return p050s1.m.a;
    }
}
