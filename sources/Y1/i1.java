package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3669m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3670n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3671o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, p062w1.d dVar) {
        super(2, dVar);
        this.f3669m = context;
        this.f3670n = interfaceC0119f0;
        this.f3671o = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((i1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new i1(this.f3669m, this.f3670n, this.f3671o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3668l;
        if (i2 == 0) {
            S0.h.R(obj);
            this.f3668l = 1;
            if (A1.f(this.f3669m, this.f3670n, this.f3671o, this) == aVar) {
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
