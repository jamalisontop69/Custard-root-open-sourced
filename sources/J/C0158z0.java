package J;

import M1.InterfaceC0190y;

/* JADX INFO: renamed from: J.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0158z0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.f f2044n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0109a0 f2045o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0158z0(C0 c2, InterfaceC0109a0 interfaceC0109a0, p062w1.d dVar) {
        super(2, dVar);
        this.f2044n = c2;
        this.f2045o = interfaceC0109a0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0158z0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0158z0 c0158z0 = new C0158z0((C0) this.f2044n, this.f2045o, dVar);
        c0158z0.f2043m = obj;
        return c0158z0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2042l;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f2043m;
            this.f2042l = 1;
            if (this.f2044n.g(interfaceC0190y, this.f2045o, this) == aVar) {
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
