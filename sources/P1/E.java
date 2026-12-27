package P1;

import M1.C0183q;

/* JADX INFO: loaded from: classes.dex */
public final class E extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2446m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ I f2447n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Q1.y yVar, p062w1.d dVar) {
        super(2, dVar);
        this.f2447n = yVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((E) l((InterfaceC0197f) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        E e2 = new E((Q1.y) this.f2447n, dVar);
        e2.f2446m = obj;
        return e2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2445l;
        if (i2 == 0) {
            S0.h.R(obj);
            C.K k2 = new C.K(new F1.q(), 5, (InterfaceC0197f) this.f2446m);
            this.f2445l = 1;
            if (this.f2447n.g(k2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        throw new C0183q();
    }
}
