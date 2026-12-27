package P1;

/* JADX INFO: renamed from: P1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0202k extends p068y1.i implements E1.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ InterfaceC0197f f2490m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f2491n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.e f2492o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0202k(p pVar, p062w1.d dVar) {
        super(3, dVar);
        this.f2492o = pVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        C0202k c0202k = new C0202k((p) this.f2492o, (p062w1.d) obj3);
        c0202k.f2490m = (InterfaceC0197f) obj;
        c0202k.f2491n = obj2;
        return c0202k.o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0197f interfaceC0197f;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2489l;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0197f = this.f2490m;
                S0.h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return p050s1.m.a;
        }
        S0.h.R(obj);
        interfaceC0197f = this.f2490m;
        Object obj2 = this.f2491n;
        this.f2490m = interfaceC0197f;
        this.f2489l = 1;
        obj = this.f2492o.i(obj2, this);
        if (obj == aVar) {
            return aVar;
        }
        this.f2490m = null;
        this.f2489l = 2;
        if (interfaceC0197f.a(obj, this) == aVar) {
            return aVar;
        }
        return p050s1.m.a;
    }
}
