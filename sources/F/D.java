package F;

import M1.InterfaceC0190y;
import p030l.C0376d;
import p030l.InterfaceC0385m;
import p030l.n0;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0385m f675o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(F f2, float f3, n0 n0Var, p062w1.d dVar) {
        super(2, dVar);
        this.f673m = f2;
        this.f674n = f3;
        this.f675o = n0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new D(this.f673m, this.f674n, (n0) this.f675o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f672l;
        if (i2 == 0) {
            S0.h.R(obj);
            C0376d c0376d = (C0376d) this.f673m.f680c;
            Float f2 = new Float(this.f674n);
            this.f672l = 1;
            if (C0376d.c(c0376d, f2, this.f675o, null, this, 12) == aVar) {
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
