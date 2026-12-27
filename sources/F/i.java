package F;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f714n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, p062w1.d dVar) {
        super(dVar);
        this.f713m = pVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f712l = obj;
        this.f714n |= Integer.MIN_VALUE;
        return this.f713m.a(this);
    }
}
