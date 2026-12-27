package G;

import M1.InterfaceC0190y;
import p030l.C0376d;
import p030l.InterfaceC0385m;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ L0 f894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f895n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(L0 l2, float f2, p062w1.d dVar) {
        super(2, dVar);
        this.f894m = l2;
        this.f895n = f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((H0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new H0(this.f894m, this.f895n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f893l;
        if (i2 == 0) {
            S0.h.R(obj);
            L0 l2 = this.f894m;
            C0376d c0376d = l2.f928y;
            if (c0376d != null) {
                Float f2 = new Float(this.f895n);
                InterfaceC0385m interfaceC0385m = l2.f926w ? androidx.compose.material3.a.f4147f : androidx.compose.material3.a.f4148g;
                this.f893l = 1;
                obj = C0376d.c(c0376d, f2, interfaceC0385m, null, this, 12);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return p050s1.m.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        S0.h.R(obj);
        return p050s1.m.a;
    }
}
