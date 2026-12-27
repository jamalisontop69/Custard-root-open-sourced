package p039o;

import E1.c;
import E1.e;
import E1.f;
import M1.InterfaceC0190y;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5821l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5822m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ F f5823n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f f5824o;
    public final /* synthetic */ c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Q f5825q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(F f2, f fVar, c cVar, Q q2, d dVar) {
        super(2, dVar);
        this.f5823n = f2;
        this.f5824o = fVar;
        this.p = cVar;
        this.f5825q = q2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((E0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        E0 e2 = new E0(this.f5823n, this.f5824o, this.p, this.f5825q, dVar);
        e2.f5822m = obj;
        return e2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5821l;
        if (i2 == 0) {
            h.R(obj);
            D0 d2 = new D0((InterfaceC0190y) this.f5822m, this.f5824o, this.p, this.f5825q, null);
            this.f5821l = 1;
            if (S1.a.q(this.f5823n, d2, this) == aVar) {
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
