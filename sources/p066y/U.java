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
public final class U extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7574l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f7575m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b0 f7576n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(F f2, b0 b0Var, d dVar) {
        super(2, dVar);
        this.f7575m = f2;
        this.f7576n = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((U) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new U(this.f7575m, this.f7576n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7574l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            this.f7574l = 1;
            Object objQ = S1.a.q(this.f7575m, new Y(this.f7576n, null), this);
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
