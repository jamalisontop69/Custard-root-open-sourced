package Q1;

import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2589l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2590m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0197f f2591n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        super(2, dVar);
        this.f2591n = interfaceC0197f;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((z) l(obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        z zVar = new z(this.f2591n, dVar);
        zVar.f2590m = obj;
        return zVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2589l;
        if (i2 == 0) {
            S0.h.R(obj);
            Object obj2 = this.f2590m;
            this.f2589l = 1;
            if (this.f2591n.a(obj2, this) == aVar) {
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
