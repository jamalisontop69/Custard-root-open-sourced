package T;

/* JADX INFO: renamed from: T.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0207a extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f2851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.c f2852k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0207a(E1.c cVar, E1.c cVar2, int i2) {
        super(1);
        this.f2850i = i2;
        this.f2851j = cVar;
        this.f2852k = cVar2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        int i2;
        switch (this.f2850i) {
            case 0:
                l lVar = (l) obj;
                synchronized (n.f2890b) {
                    i2 = n.f2892d;
                    n.f2892d = i2 + 1;
                }
                return new c(i2, lVar, this.f2851j, this.f2852k);
            case 1:
                this.f2851j.k(obj);
                this.f2852k.k(obj);
                return p050s1.m.a;
            default:
                this.f2851j.k(obj);
                this.f2852k.k(obj);
                return p050s1.m.a;
        }
    }
}
