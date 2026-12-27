package G;

/* JADX INFO: renamed from: G.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0084l0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f1172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.a f1173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f1174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f1175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f1176n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0084l0(int i2, float f2, E1.a aVar, long j2, long j3, E1.c cVar) {
        super(1);
        this.f1171i = i2;
        this.f1172j = f2;
        this.f1173k = aVar;
        this.f1174l = j2;
        this.f1175m = j3;
        this.f1176n = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p010e0.d dVar = (p010e0.d) obj;
        float fB = p003b0.f.b(dVar.c());
        boolean zQ = p006c0.I.q(this.f1171i, 0);
        float fB0 = this.f1172j;
        if (!zQ && p003b0.f.b(dVar.c()) <= p003b0.f.d(dVar.c())) {
            fB0 += dVar.b0(fB);
        }
        float fB1 = fB0 / dVar.b0(p003b0.f.d(dVar.c()));
        float fFloatValue = ((Number) this.f1173k.b()).floatValue();
        float fMin = Math.min(fFloatValue, fB1) + fFloatValue;
        if (fMin <= 1.0f) {
            AbstractC0088n0.c(dVar, fMin, 1.0f, this.f1174l, fB, this.f1171i);
        }
        AbstractC0088n0.c(dVar, 0.0f, fFloatValue, this.f1175m, fB, this.f1171i);
        this.f1176n.k(dVar);
        return p050s1.m.a;
    }
}
