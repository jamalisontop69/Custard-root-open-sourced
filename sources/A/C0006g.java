package A;

import M1.C0183q;
import p055u0.T;

/* JADX INFO: renamed from: A.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006g extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f68l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f69m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f70n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0007h f71o;
    public final /* synthetic */ B p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0006g(C0000a c0000a, C0007h c0007h, B b2, p062w1.d dVar) {
        super(2, dVar);
        this.f70n = c0000a;
        this.f71o = c0007h;
        this.p = b2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((C0006g) l((T) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0006g c0006g = new C0006g((C0000a) this.f70n, this.f71o, this.p, dVar);
        c0006g.f69m = obj;
        return c0006g;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f68l;
        if (i2 == 0) {
            S0.h.R(obj);
            C0005f c0005f = new C0005f((T) this.f69m, (C0000a) this.f70n, this.f71o, this.p, null);
            this.f68l = 1;
            if (M1.A.d(c0005f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        throw new C0183q();
    }
}
