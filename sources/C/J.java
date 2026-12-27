package C;

import M1.InterfaceC0190y;
import p030l.C0376d;

/* JADX INFO: loaded from: classes.dex */
public final class J extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0376d f289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f290n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C0376d c0376d, long j2, p062w1.d dVar) {
        super(2, dVar);
        this.f289m = c0376d;
        this.f290n = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((J) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new J(this.f289m, this.f290n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f288l;
        if (i2 == 0) {
            S0.h.R(obj);
            p003b0.c cVar = new p003b0.c(this.f290n);
            p030l.U u2 = M.f300d;
            this.f288l = 1;
            if (C0376d.c(this.f289m, cVar, u2, null, this, 12) == aVar) {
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
