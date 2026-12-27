package J;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.c f1788m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(E1.c cVar, p062w1.d dVar) {
        super(2, dVar);
        this.f1788m = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((G0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new G0(this.f1788m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f1787l;
        if (i2 == 0) {
            S0.h.R(obj);
            this.f1787l = 1;
            if (M1.A.e(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return this.f1788m.k(new Long(System.nanoTime()));
    }
}
