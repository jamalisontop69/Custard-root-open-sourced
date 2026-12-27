package V1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import t1ramisu.app.MainActivity;

/* JADX INFO: renamed from: V1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0219k extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f3125l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3126m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0219k(MainActivity mainActivity, InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3125l = mainActivity;
        this.f3126m = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0219k c0219k = (C0219k) l((InterfaceC0190y) obj, (p062w1.d) obj2);
        p050s1.m mVar = p050s1.m.a;
        c0219k.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0219k(this.f3125l, this.f3126m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        if (((Boolean) this.f3125l.f6923z.getValue()).booleanValue()) {
            this.f3126m.setValue(Boolean.FALSE);
        }
        return p050s1.m.a;
    }
}
