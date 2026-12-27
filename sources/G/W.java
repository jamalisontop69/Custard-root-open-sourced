package G;

/* JADX INFO: loaded from: classes.dex */
public final class W extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C.r f990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p044q.j f991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.e f993o;
    public final /* synthetic */ E1.e p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ E1.e f994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ E1.e f995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ E1.e f996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ E1.e f997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ E1.e f998u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B0 f999v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f1000w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(String str, boolean z2, boolean z3, C.r rVar, p044q.j jVar, boolean z4, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, E1.e eVar5, E1.e eVar6, E1.e eVar7, B0 b2, p006c0.N n2) {
        super(3);
        this.f987i = str;
        this.f988j = z2;
        this.f989k = z3;
        this.f990l = rVar;
        this.f991m = jVar;
        this.f992n = z4;
        this.f993o = eVar;
        this.p = eVar2;
        this.f994q = eVar3;
        this.f995r = eVar4;
        this.f996s = eVar5;
        this.f997t = eVar6;
        this.f998u = eVar7;
        this.f999v = b2;
        this.f1000w = n2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        E1.e eVar = (E1.e) obj;
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.i(eVar) ? 4 : 2;
        }
        int i2 = iIntValue;
        if ((i2 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            U u2 = U.a;
            p006c0.N n2 = this.f1000w;
            boolean z2 = this.f988j;
            boolean z3 = this.f992n;
            p044q.j jVar = this.f991m;
            B0 b2 = this.f999v;
            u2.b((i2 << 3) & 112, 14155776, this.f990l, eVar, this.f993o, this.p, this.f994q, this.f995r, this.f996s, this.f997t, this.f998u, R.f.b(2108828640, new V(z2, z3, jVar, b2, n2), rVar), b2, rVar, this.f987i, jVar, null, z2, this.f989k, z3);
        }
        return p050s1.m.a;
    }
}
