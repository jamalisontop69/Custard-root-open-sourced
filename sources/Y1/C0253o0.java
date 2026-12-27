package Y1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: renamed from: Y1.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0253o0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W1.r f3747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3748m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0253o0(W1.r rVar, Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3747l = rVar;
        this.f3748m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0253o0 c0253o0 = (C0253o0) l((InterfaceC0190y) obj, (p062w1.d) obj2);
        p050s1.m mVar = p050s1.m.a;
        c0253o0.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0253o0(this.f3747l, this.f3748m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        this.f3747l.getClass();
        if (W1.r.K()) {
            S1.a.R(this.f3748m);
        }
        return p050s1.m.a;
    }
}
