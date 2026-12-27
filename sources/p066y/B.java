package p066y;

import C.Y;
import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p037n0.F;
import p039o.S0;
import p039o.U0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f7509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Y f7510n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(F f2, Y y2, d dVar) {
        super(2, dVar);
        this.f7509m = f2;
        this.f7510n = y2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((B) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new B(this.f7509m, this.f7510n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7508l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            C0641l c0641l = new C0641l(this.f7510n, 1);
            this.f7508l = 1;
            Object objD = A.d(new S0(this.f7509m, U0.a, null, null, c0641l, null), this);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD == aVar) {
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
