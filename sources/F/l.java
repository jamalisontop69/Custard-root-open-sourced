package F;

import M1.InterfaceC0190y;
import p030l.AbstractC0377e;
import p030l.C0376d;
import p030l.n0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f720m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, p062w1.d dVar) {
        super(2, dVar);
        this.f720m = pVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((l) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new l(this.f720m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f719l;
        if (i2 == 0) {
            S0.h.R(obj);
            C0376d c0376d = this.f720m.f733h;
            Float f2 = new Float(1.0f);
            n0 n0VarM = AbstractC0377e.m(225, 0, p030l.B.f5101b, 2);
            this.f719l = 1;
            if (C0376d.c(c0376d, f2, n0VarM, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return p050s1.m.a;
    }
}
