package p066y;

import A.q;
import A.r;
import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f7630m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r rVar, d dVar) {
        super(2, dVar);
        this.f7630m = rVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((c0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new c0(this.f7630m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7629l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            this.f7629l = 1;
            r rVar = this.f7630m;
            rVar.getClass();
            Object objD = A.d(new q(rVar, null), this);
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
