package p036n;

import A.I;
import E1.c;
import E1.e;
import S1.b;
import p037n0.D;
import p037n0.j;
import p037n0.s;
import p039o.U0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f5638l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(I i2, d dVar) {
        super(dVar);
        this.f5638l = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((f) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        f fVar = new f((I) this.f5638l, dVar);
        fVar.f5637k = obj;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        D d2;
        s sVar;
        a aVar = a.f7495h;
        int i2 = this.f5636j;
        if (i2 != 0) {
            if (i2 == 1) {
                d2 = (D) this.f5637k;
                S0.h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            sVar = (s) obj;
            if (sVar != null) {
                sVar.a();
            }
            return m.a;
        }
        S0.h.R(obj);
        d2 = (D) this.f5637k;
        this.f5637k = d2;
        this.f5636j = 1;
        obj = b.A(d2, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        this.f5638l.k(new p003b0.c(sVar2.f5717c));
        this.f5637k = null;
        this.f5636j = 2;
        obj = U0.d(d2, j.f5707i, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar != null) {
            sVar.a();
        }
        return m.a;
    }
}
