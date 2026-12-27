package p055u0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i1 f7253m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i1 i1Var, d dVar) {
        super(2, dVar);
        this.f7253m = i1Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((f1) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new f1(this.f7253m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        a aVar = a.f7495h;
        int i2 = this.f7252l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            C0618u c0618u = this.f7253m.f7278h;
            this.f7252l = 1;
            Object objE = c0618u.f7398t.e(this);
            if (objE != aVar) {
                objE = mVar;
            }
            if (objE == aVar) {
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
