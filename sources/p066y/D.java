package p066y;

import C.Y;
import E1.e;
import M1.A;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f7516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b0 f7517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Y f7518o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(b0 b0Var, Y y2, d dVar) {
        super(2, dVar);
        this.f7517n = b0Var;
        this.f7518o = y2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        D d2 = new D(this.f7517n, this.f7518o, dVar);
        d2.f7516m = obj;
        return d2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7515l;
        if (i2 == 0) {
            h.R(obj);
            C c2 = new C((F) this.f7516m, this.f7517n, this.f7518o, null);
            this.f7515l = 1;
            if (A.d(c2, this) == aVar) {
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
