package C;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f273n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E1.c cVar, p062w1.d dVar) {
        super(2, dVar);
        this.f273n = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((p037n0.F) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        D d2 = new D(this.f273n, dVar);
        d2.f272m = obj;
        return d2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f271l;
        if (i2 == 0) {
            S0.h.R(obj);
            p037n0.F f2 = (p037n0.F) this.f272m;
            C c2 = new C(this.f273n, null);
            this.f271l = 1;
            if (f2.I0(c2, this) == aVar) {
                return aVar;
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
