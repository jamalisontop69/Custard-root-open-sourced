package A;

import M1.C0183q;
import M1.InterfaceC0190y;
import p055u0.B0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f0l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B f1m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.e f2n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b2, C0006g c0006g, p062w1.d dVar) {
        super(2, dVar);
        this.f1m = b2;
        this.f2n = c0006g;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((A) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new A(this.f1m, (C0006g) this.f2n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f0l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
            throw new C0183q();
        }
        S0.h.R(obj);
        this.f0l = 1;
        B0.a(this.f1m, (C0006g) this.f2n, this);
        return aVar;
    }
}
