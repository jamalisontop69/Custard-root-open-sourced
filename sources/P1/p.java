package P1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0196e f2506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f2507o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(InterfaceC0196e interfaceC0196e, K k2, Float f2, p062w1.d dVar) {
        super(2, dVar);
        this.f2506n = interfaceC0196e;
        this.f2507o = k2;
        this.p = f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((p) l((z) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        p pVar = new p(this.f2506n, (K) this.f2507o, (Float) this.p, dVar);
        pVar.f2505m = obj;
        return pVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2504l;
        if (i2 == 0) {
            S0.h.R(obj);
            int iOrdinal = ((z) this.f2505m).ordinal();
            r rVar = this.f2507o;
            if (iOrdinal == 0) {
                this.f2504l = 1;
                if (this.f2506n.g(rVar, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 2) {
                R1.t tVar = x.a;
                Object obj2 = this.p;
                if (obj2 == tVar) {
                    rVar.c();
                } else {
                    rVar.e(obj2);
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return p050s1.m.a;
    }
}
