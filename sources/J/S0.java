package J;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1862l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f1863m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.e f1864n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f1865o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(E1.e eVar, InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f1864n = eVar;
        this.f1865o = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((S0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        S0 s2 = new S0(this.f1864n, this.f1865o, dVar);
        s2.f1863m = obj;
        return s2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f1862l;
        if (i2 == 0) {
            S0.h.R(obj);
            C0144s0 c0144s0 = new C0144s0(this.f1865o, ((InterfaceC0190y) this.f1863m).z());
            this.f1862l = 1;
            if (this.f1864n.i(c0144s0, this) == aVar) {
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
