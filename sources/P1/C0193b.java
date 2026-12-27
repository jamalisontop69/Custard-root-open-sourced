package P1;

/* JADX INFO: renamed from: P1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0193b extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0194c f2468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2469m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0193b(C0194c c0194c, p062w1.d dVar) {
        super(dVar);
        this.f2468l = c0194c;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f2467k = obj;
        this.f2469m |= Integer.MIN_VALUE;
        return this.f2468l.a(null, this);
    }
}
