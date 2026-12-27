package A;

import J.C0111b0;
import J.C0114d;
import M1.C0183q;
import M1.InterfaceC0190y;

/* JADX INFO: renamed from: A.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0003d extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f60l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0007h f61m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f62n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0003d(C0007h c0007h, z zVar, p062w1.d dVar) {
        super(2, dVar);
        this.f61m = c0007h;
        this.f62n = zVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0003d) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0003d(this.f61m, this.f62n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f60l;
        if (i2 == 0) {
            S0.h.R(obj);
            C0001b c0001b = C0001b.f54j;
            this.f60l = 1;
            if (C0114d.G(v()).A(new C0111b0(0, c0001b), this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
                throw new C0183q();
            }
            S0.h.R(obj);
        }
        P1.r rVarI = this.f61m.i();
        if (rVarI == null) {
            return p050s1.m.a;
        }
        C0002c c0002c = new C0002c(this.f62n, 0);
        this.f60l = 2;
        P1.w.m((P1.w) rVarI, c0002c, this);
        return aVar;
    }
}
