package p036n;

import A.I;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5634m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o f5635n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, d dVar) {
        super(2, dVar);
        this.f5635n = oVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((e) l((F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        e eVar = new e(this.f5635n, dVar);
        eVar.f5634m = obj;
        return eVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5633l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            F f2 = (F) this.f5634m;
            I i3 = new I(this.f5635n, 22);
            this.f5633l = 1;
            Object objQ = S1.a.q(f2, new f(i3, null), this);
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
