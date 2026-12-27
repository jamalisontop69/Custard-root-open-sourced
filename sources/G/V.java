package G;

/* JADX INFO: loaded from: classes.dex */
public final class V extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p044q.j f984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B0 f985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f986m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(boolean z2, boolean z3, p044q.j jVar, B0 b2, p006c0.N n2) {
        super(2);
        this.f982i = z2;
        this.f983j = z3;
        this.f984k = jVar;
        this.f985l = b2;
        this.f986m = n2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            U.a.a(this.f982i, this.f983j, this.f984k, null, this.f985l, this.f986m, 0.0f, 0.0f, rVar, 100663296, 200);
        }
        return p050s1.m.a;
    }
}
