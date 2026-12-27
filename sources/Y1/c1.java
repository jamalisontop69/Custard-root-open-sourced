package Y1;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p033m.n0 f3577m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(p033m.n0 n0Var, p062w1.d dVar) {
        super(2, dVar);
        this.f3577m = n0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((c1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new c1(this.f3577m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3576l;
        if (i2 == 0) {
            S0.h.R(obj);
            p033m.n0 n0Var = this.f3577m;
            int iG = n0Var.f5522d.g();
            this.f3576l = 1;
            if (S1.b.T(n0Var, iG - n0Var.a.g(), this) == aVar) {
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
