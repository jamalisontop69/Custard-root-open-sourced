package p039o;

import E1.c;
import E1.e;
import F1.u;
import M1.A;
import M1.InterfaceC0190y;
import p037n0.D;
import p037n0.j;
import p037n0.s;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f5895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f5896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f5897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u f5898o;
    public final /* synthetic */ Q p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(InterfaceC0190y interfaceC0190y, c cVar, c cVar2, u uVar, Q q2, d dVar) {
        super(dVar);
        this.f5895l = interfaceC0190y;
        this.f5896m = cVar;
        this.f5897n = cVar2;
        this.f5898o = uVar;
        this.p = q2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((Q0) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        Q0 q0 = new Q0(this.f5895l, this.f5896m, this.f5897n, this.f5898o, this.p, dVar);
        q0.f5894k = obj;
        return q0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5893j;
        if (i2 == 0) {
            S0.h.R(obj);
            D d2 = (D) this.f5894k;
            this.f5893j = 1;
            obj = U0.d(d2, j.f5707i, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        s sVar = (s) obj;
        m mVar = m.a;
        InterfaceC0190y interfaceC0190y = this.f5895l;
        Q q2 = this.p;
        if (sVar != null) {
            sVar.a();
            A.p(interfaceC0190y, null, null, new O0(q2, null), 3);
            this.f5896m.k(new p003b0.c(sVar.f5717c));
            return mVar;
        }
        A.p(interfaceC0190y, null, null, new P0(q2, null), 3);
        c cVar = this.f5897n;
        if (cVar == null) {
            return null;
        }
        cVar.k(new p003b0.c(((s) this.f5898o.f805h).f5717c));
        return mVar;
    }
}
