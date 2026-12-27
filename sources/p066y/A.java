package p066y;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class A extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f7506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b0 f7507n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(F f2, b0 b0Var, d dVar) {
        super(2, dVar);
        this.f7506m = f2;
        this.f7507n = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((A) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new A(this.f7506m, this.f7507n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7505l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            this.f7505l = 1;
            Object objD = M1.A.d(new W(this.f7506m, this.f7507n, null), this);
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
