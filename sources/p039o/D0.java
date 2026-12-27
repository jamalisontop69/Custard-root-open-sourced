package p039o;

import E1.c;
import E1.e;
import E1.f;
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
public final class D0 extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f5815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f5816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f5817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Q f5818o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(InterfaceC0190y interfaceC0190y, f fVar, c cVar, Q q2, d dVar) {
        super(dVar);
        this.f5815l = interfaceC0190y;
        this.f5816m = fVar;
        this.f5817n = cVar;
        this.f5818o = q2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D0) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        D0 d2 = new D0(this.f5815l, this.f5816m, this.f5817n, this.f5818o, dVar);
        d2.f5814k = obj;
        return d2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        D d2;
        s sVar;
        c cVar;
        a aVar = a.f7495h;
        int i2 = this.f5813j;
        InterfaceC0190y interfaceC0190y = this.f5815l;
        Q q2 = this.f5818o;
        if (i2 != 0) {
            if (i2 == 1) {
                d2 = (D) this.f5814k;
                S0.h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            sVar = (s) obj;
            if (sVar == null) {
                A.p(interfaceC0190y, null, null, new B0(q2, null), 3);
            } else {
                sVar.a();
                A.p(interfaceC0190y, null, null, new C0(q2, null), 3);
                cVar = this.f5817n;
                if (cVar != null) {
                    cVar.k(new p003b0.c(sVar.f5717c));
                }
            }
            return m.a;
        }
        S0.h.R(obj);
        d2 = (D) this.f5814k;
        A.p(interfaceC0190y, null, null, new z0(q2, null), 3);
        this.f5814k = d2;
        this.f5813j = 1;
        obj = U0.b(d2, (3 & 1) != 0, j.f5707i, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        C0471v0 c0471v0 = U0.a;
        f fVar = this.f5816m;
        if (fVar != c0471v0) {
            A.p(interfaceC0190y, null, null, new A0(fVar, q2, sVar2, null), 3);
        }
        this.f5814k = null;
        this.f5813j = 2;
        obj = U0.d(d2, j.f5707i, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar == null) {
            A.p(interfaceC0190y, null, null, new B0(q2, null), 3);
        } else {
            sVar.a();
            A.p(interfaceC0190y, null, null, new C0(q2, null), 3);
            cVar = this.f5817n;
            if (cVar != null) {
                cVar.k(new p003b0.c(sVar.f5717c));
            }
        }
        return m.a;
    }
}
