package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;

/* JADX INFO: renamed from: Y1.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0237g0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0119f0 f3642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3644n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0237g0(InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3644n = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0237g0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0237g0(this.f3644n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        InterfaceC0119f0 interfaceC0119f0;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3643m;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0119f0 interfaceC0119f1 = this.f3644n;
            this.f3642l = interfaceC0119f1;
            this.f3643m = 1;
            Object objW = M1.A.w(M1.G.f2211b, new C0243j0(null), this);
            if (objW == aVar) {
                return aVar;
            }
            obj = objW;
            interfaceC0119f0 = interfaceC0119f1;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0119f0 = this.f3642l;
            S0.h.R(obj);
        }
        Boolean bool = (Boolean) obj;
        bool.getClass();
        interfaceC0119f0.setValue(bool);
        return p050s1.m.a;
    }
}
