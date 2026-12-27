package G;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class S extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ U f949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p044q.j f952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ V.o f953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B0 f954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f955o;
    public final /* synthetic */ float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f957r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f958s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(U u2, boolean z2, boolean z3, p044q.j jVar, V.o oVar, B0 b2, p006c0.N n2, float f2, float f3, int i2, int i3) {
        super(2);
        this.f949i = u2;
        this.f950j = z2;
        this.f951k = z3;
        this.f952l = jVar;
        this.f953m = oVar;
        this.f954n = b2;
        this.f955o = n2;
        this.p = f2;
        this.f956q = f3;
        this.f957r = i2;
        this.f958s = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f957r | 1);
        float f2 = this.p;
        float f3 = this.f956q;
        this.f949i.a(this.f950j, this.f951k, this.f952l, this.f953m, this.f954n, this.f955o, f2, f3, (J.r) obj, iW, this.f958s);
        return p050s1.m.a;
    }
}
