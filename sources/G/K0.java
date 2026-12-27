package G;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ L0 f922m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(L0 l2, p062w1.d dVar) {
        super(2, dVar);
        this.f922m = l2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((K0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new K0(this.f922m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f921l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
            return p050s1.m.a;
        }
        S0.h.R(obj);
        F1.s sVar = new F1.s();
        L0 l2 = this.f922m;
        P1.w wVar = l2.f924u.a;
        C.K k2 = new C.K(sVar, 3, l2);
        this.f921l = 1;
        wVar.getClass();
        P1.w.m(wVar, k2, this);
        return aVar;
    }
}
