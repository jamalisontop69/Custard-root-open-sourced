package Y1;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class U extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.a f3492m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(E1.a aVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3492m = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((U) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new U(this.f3492m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3491l;
        if (i2 == 0) {
            S0.h.R(obj);
            this.f3491l = 1;
            if (M1.A.e(850L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        this.f3492m.b();
        return p050s1.m.a;
    }
}
