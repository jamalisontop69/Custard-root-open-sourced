package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import V1.C0216h;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3567l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3567l = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        b1 b1Var = (b1) l((InterfaceC0190y) obj, (p062w1.d) obj2);
        p050s1.m mVar = p050s1.m.a;
        b1Var.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new b1(this.f3567l, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        if (!((Boolean) AbstractC0264u0.f3813d.getValue()).booleanValue()) {
            InterfaceC0119f0 interfaceC0119f0 = this.f3567l;
            if (!((Boolean) interfaceC0119f0.getValue()).booleanValue() && !((Boolean) AbstractC0264u0.f3814e.getValue()).booleanValue()) {
                interfaceC0119f0.setValue(Boolean.TRUE);
                AbstractC0264u0.a("tiramisu root console - commands run as uid 0 over adb", 1);
                AbstractC0264u0.a("", 1);
                AbstractC0264u0.d(new C0216h(9));
            }
        }
        return p050s1.m.a;
    }
}
