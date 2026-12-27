package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3443n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3444o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, p062w1.d dVar) {
        super(2, dVar);
        this.f3442m = context;
        this.f3443n = interfaceC0119f0;
        this.f3444o = interfaceC0119f1;
        this.p = interfaceC0119f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((P0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new P0(this.f3442m, this.f3443n, this.f3444o, this.p, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3441l;
        if (i2 == 0) {
            S0.h.R(obj);
            this.f3441l = 1;
            if (AbstractC0225a1.d(this.f3442m, this.f3443n, this.f3444o, this.p, this) == aVar) {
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
