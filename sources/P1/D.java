package P1;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C.K f2443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2444m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C.K k2, p062w1.d dVar) {
        super(dVar);
        this.f2443l = k2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f2442k = obj;
        this.f2444m |= Integer.MIN_VALUE;
        return this.f2443l.b(0, this);
    }
}
