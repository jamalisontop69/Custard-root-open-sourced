package C;

import J.T0;
import J.W0;
import M1.InterfaceC0190y;
import p030l.C0376d;

/* JADX INFO: loaded from: classes.dex */
public final class L extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W0 f296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0376d f297o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(W0 w2, C0376d c0376d, p062w1.d dVar) {
        super(2, dVar);
        this.f296n = w2;
        this.f297o = c0376d;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((L) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        L l2 = new L(this.f296n, this.f297o, dVar);
        l2.f295m = obj;
        return l2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f294l;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f295m;
            A.F f2 = new A.F(new T0(new H(this.f296n, 1), null), 9);
            K k2 = new K(this.f297o, 0, interfaceC0190y);
            this.f294l = 1;
            if (f2.g(k2, this) == aVar) {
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
