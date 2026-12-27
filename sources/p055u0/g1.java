package p055u0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i1 f7255m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(i1 i1Var, d dVar) {
        super(2, dVar);
        this.f7255m = i1Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((g1) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new g1(this.f7255m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        a aVar = a.f7495h;
        int i2 = this.f7254l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            C0618u c0618u = this.f7255m.f7278h;
            this.f7254l = 1;
            Object objA = c0618u.f7400u.a(this);
            if (objA != aVar) {
                objA = mVar;
            }
            if (objA == aVar) {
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
