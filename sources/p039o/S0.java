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
public final class S0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ F f5915n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f f5916o;
    public final /* synthetic */ c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f5917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ c f5918r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(F f2, f fVar, c cVar, c cVar2, c cVar3, d dVar) {
        super(2, dVar);
        this.f5915n = f2;
        this.f5916o = fVar;
        this.p = cVar;
        this.f5917q = cVar2;
        this.f5918r = cVar3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((S0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        S0 s2 = new S0(this.f5915n, this.f5916o, this.p, this.f5917q, this.f5918r, dVar);
        s2.f5914m = obj;
        return s2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5913l;
        if (i2 == 0) {
            h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f5914m;
            F f2 = this.f5915n;
            Q q2 = new Q(f2);
            R0 r2 = new R0(interfaceC0190y, this.f5916o, this.p, this.f5917q, this.f5918r, q2, null);
            this.f5913l = 1;
            if (S1.a.q(f2, r2, this) == aVar) {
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
