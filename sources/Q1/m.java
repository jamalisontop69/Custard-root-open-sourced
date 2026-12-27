package Q1;

import M1.InterfaceC0190y;
import P1.InterfaceC0196e;
import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ n f2573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0197f f2574o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        super(2, dVar);
        this.f2573n = nVar;
        this.f2574o = interfaceC0197f;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((m) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        m mVar = new m(this.f2573n, this.f2574o, dVar);
        mVar.f2572m = obj;
        return mVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2571l;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f2572m;
            F1.u uVar = new F1.u();
            n nVar = this.f2573n;
            InterfaceC0196e interfaceC0196e = nVar.f2556k;
            l lVar = new l(uVar, interfaceC0190y, nVar, this.f2574o, 0);
            this.f2571l = 1;
            if (interfaceC0196e.g(lVar, this) == aVar) {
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
