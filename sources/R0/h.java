package R0;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k f2628m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f2629n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, long j2, p062w1.d dVar) {
        super(2, dVar);
        this.f2628m = kVar;
        this.f2629n = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((h) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new h(this.f2628m, this.f2629n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2627l;
        if (i2 == 0) {
            S0.h.R(obj);
            p034m0.d dVar = this.f2628m.f2639h;
            this.f2627l = 1;
            if (dVar.b(this.f2629n, this) == aVar) {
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
