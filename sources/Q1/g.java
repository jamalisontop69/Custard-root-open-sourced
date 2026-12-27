package Q1;

import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f2552n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, p062w1.d dVar) {
        super(2, dVar);
        this.f2552n = hVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((g) l((InterfaceC0197f) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        g gVar = new g(this.f2552n, dVar);
        gVar.f2551m = obj;
        return gVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2550l;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0197f interfaceC0197f = (InterfaceC0197f) this.f2551m;
            this.f2550l = 1;
            if (this.f2552n.d(interfaceC0197f, this) == aVar) {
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
