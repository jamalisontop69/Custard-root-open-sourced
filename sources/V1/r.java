package V1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W1.r f3149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3150m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(W1.r rVar, Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3149l = rVar;
        this.f3150m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        r rVar = (r) l((InterfaceC0190y) obj, (p062w1.d) obj2);
        p050s1.m mVar = p050s1.m.a;
        rVar.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new r(this.f3149l, this.f3150m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        if (this.f3149l.r() == W1.o.f3236j) {
            Context context = this.f3150m;
            if (S1.b.M(context).f3076b) {
                S0.h.E(context);
            }
        }
        return p050s1.m.a;
    }
}
