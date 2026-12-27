package G;

/* JADX INFO: renamed from: G.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0077i extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.e f1131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f1132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.e f1133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f1134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f1135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f1136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f1137o;
    public final /* synthetic */ long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f1138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ E1.e f1139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ E1.e f1140s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0077i(E1.e eVar, E1.e eVar2, E1.e eVar3, p006c0.N n2, long j2, float f2, long j3, long j4, long j5, E1.e eVar4, R.a aVar) {
        super(2);
        this.f1131i = eVar;
        this.f1132j = eVar2;
        this.f1133k = eVar3;
        this.f1134l = n2;
        this.f1135m = j2;
        this.f1136n = f2;
        this.f1137o = j3;
        this.p = j4;
        this.f1138q = j5;
        this.f1139r = eVar4;
        this.f1140s = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = 2;
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            R.a aVarB = R.f.b(1163543932, new C0065c(this.f1139r, (R.a) this.f1140s, i2), rVar);
            int i3 = I.c.a;
            AbstractC0085m.a(aVarB, null, this.f1131i, this.f1132j, this.f1133k, this.f1134l, this.f1135m, this.f1136n, AbstractC0098y.c(26, rVar), this.f1137o, this.p, this.f1138q, rVar, 6, 0);
        }
        return p050s1.m.a;
    }
}
