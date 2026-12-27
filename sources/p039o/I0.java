package p039o;

import E1.e;
import p037n0.D;
import p037n0.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5851k;

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((I0) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        I0 i2 = new I0(dVar);
        i2.f5851k = obj;
        return i2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5850j;
        if (i2 == 0) {
            S0.h.R(obj);
            D d2 = (D) this.f5851k;
            this.f5850j = 1;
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
        return obj;
    }
}
