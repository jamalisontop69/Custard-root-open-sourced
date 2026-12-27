package R0;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f2624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k f2625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f2626o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z2, k kVar, long j2, p062w1.d dVar) {
        super(2, dVar);
        this.f2624m = z2;
        this.f2625n = kVar;
        this.f2626o = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((g) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new g(this.f2624m, this.f2625n, this.f2626o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2623l;
        if (i2 == 0) {
            S0.h.R(obj);
            boolean z2 = this.f2624m;
            k kVar = this.f2625n;
            if (z2) {
                p034m0.d dVar = kVar.f2639h;
                this.f2623l = 2;
                if (dVar.a(this.f2626o, 0L, this) == aVar) {
                    return aVar;
                }
            } else {
                p034m0.d dVar2 = kVar.f2639h;
                this.f2623l = 1;
                if (dVar2.a(0L, this.f2626o, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return p050s1.m.a;
    }
}
