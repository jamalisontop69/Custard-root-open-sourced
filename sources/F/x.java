package F;

import C.K;
import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class x extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ y f755n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, p062w1.d dVar) {
        super(2, dVar);
        this.f755n = yVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((x) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        x xVar = new x(this.f755n, dVar);
        xVar.f754m = obj;
        return xVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f753l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
            return p050s1.m.a;
        }
        S0.h.R(obj);
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f754m;
        y yVar = this.f755n;
        P1.w wVar = yVar.f759u.a;
        K k2 = new K(yVar, 2, interfaceC0190y);
        this.f753l = 1;
        wVar.getClass();
        P1.w.m(wVar, k2, this);
        return aVar;
    }
}
