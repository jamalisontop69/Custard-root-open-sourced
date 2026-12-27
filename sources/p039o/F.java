package p039o;

import C.C0034x;
import C.I;
import E1.e;
import G.C0081k;
import M1.A;
import S0.h;
import p040o0.b;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5828n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(C0454m0 c0454m0, d dVar) {
        super(2, dVar);
        this.f5828n = c0454m0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((F) l((p037n0.F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        F f2 = new F(this.f5828n, dVar);
        f2.f5827m = obj;
        return f2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5826l;
        if (i2 == 0) {
            h.R(obj);
            p037n0.F f2 = (p037n0.F) this.f5827m;
            b bVar = new b();
            C0454m0 c0454m0 = this.f5828n;
            D d2 = new D(c0454m0, f2, new I(c0454m0, 4, bVar), new C0034x(bVar, 29, c0454m0), new E(c0454m0, 0), new E(c0454m0, 1), new C0081k(bVar, 4, c0454m0), null);
            this.f5826l = 1;
            if (A.d(d2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return m.a;
    }
}
