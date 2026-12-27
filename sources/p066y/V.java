package p066y;

import A0.r;
import C.B;
import C.f0;
import C0.C0037a;
import E1.e;
import F1.t;
import M1.InterfaceC0190y;
import S0.h;
import p037n0.F;
import p039o.A;
import p039o.C;
import p039o.C0477z;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f7578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b0 f7579n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(F f2, b0 b0Var, d dVar) {
        super(2, dVar);
        this.f7578m = f2;
        this.f7579n = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((V) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new V(this.f7578m, this.f7579n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7577l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            this.f7577l = 1;
            b0 b0Var = this.f7579n;
            B b2 = new B(b0Var, 1);
            X x2 = new X(b0Var, 0);
            X x3 = new X(b0Var, 1);
            C0037a c0037a = new C0037a(b0Var, 13);
            float f2 = C.a;
            Object objQ = S1.a.q(this.f7578m, new A(C0477z.f6098i, new t(), null, new f0(b2, 2), c0037a, x3, new r(x2, 3), null), this);
            if (objQ != aVar) {
                objQ = mVar;
            }
            if (objQ != aVar) {
                objQ = mVar;
            }
            if (objQ != aVar) {
                objQ = mVar;
            }
            if (objQ == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return mVar;
    }
}
