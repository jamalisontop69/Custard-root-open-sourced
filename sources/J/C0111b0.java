package J;

/* JADX INFO: renamed from: J.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0111b0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f1900j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0111b0(int i2, E1.c cVar) {
        super(1);
        this.f1899i = i2;
        this.f1900j = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        int i2;
        switch (this.f1899i) {
            case 0:
                return this.f1900j.k(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 1:
                T.l lVar = (T.l) obj;
                synchronized (T.n.f2890b) {
                    i2 = T.n.f2892d;
                    T.n.f2892d = i2 + 1;
                }
                return new T.f(i2, lVar, this.f1900j);
            case 2:
                T.g gVar = (T.g) this.f1900j.k((T.l) obj);
                synchronized (T.n.f2890b) {
                    T.n.f2891c = T.n.f2891c.e(gVar.d());
                }
                return gVar;
            case 3:
                p052t0.F f2 = (p052t0.F) obj;
                this.f1900j.k(f2);
                f2.a();
                return p050s1.m.a;
            case 4:
                return new O0.h(H1.a.b(((Number) this.f1900j.k(Integer.valueOf((int) (((O0.j) obj).a >> 32)))).intValue(), 0));
            case 5:
                return new O0.h(H1.a.b(((Number) this.f1900j.k(Integer.valueOf((int) (((O0.j) obj).a >> 32)))).intValue(), 0));
            default:
                return this.f1900j.k(Long.valueOf(((Number) obj).longValue()));
        }
    }
}
