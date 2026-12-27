package C;

import p052t0.AbstractC0534f;
import p055u0.M0;

/* JADX INFO: renamed from: C.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036z extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ A.F f446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p066y.b0 f447o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0036z(A.F f2, p066y.b0 b0Var, p062w1.d dVar) {
        super(2, dVar);
        this.f446n = f2;
        this.f447o = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0036z) l((p037n0.F) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0036z c0036z = new C0036z(this.f446n, this.f447o, dVar);
        c0036z.f445m = obj;
        return c0036z;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f444l;
        if (i2 == 0) {
            S0.h.R(obj);
            p037n0.F f2 = (p037n0.F) this.f445m;
            f2.getClass();
            M0 m2 = AbstractC0534f.t(f2).f6637A;
            C0023l c0023l = new C0023l();
            c0023l.f403i = m2;
            C0035y c0035y = new C0035y(this.f446n, c0023l, this.f447o, null);
            this.f444l = 1;
            if (S1.a.q(f2, c0035y, this) == aVar) {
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
