package p069z;

import E1.e;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f7866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f7867n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(2, dVar);
        this.f7867n = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((b) l((F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        b bVar = new b(this.f7867n, dVar);
        bVar.f7866m = obj;
        return bVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7865l;
        if (i2 == 0) {
            h.R(obj);
            F f2 = (F) this.f7866m;
            a aVar2 = new a(this.f7867n, null);
            this.f7865l = 1;
            if (S1.a.q(f2, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return m.a;
    }
}
