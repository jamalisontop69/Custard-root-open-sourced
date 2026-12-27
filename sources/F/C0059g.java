package F;

import C.K;
import M1.InterfaceC0190y;

/* JADX INFO: renamed from: F.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0059g extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p044q.j f706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v f707o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059g(p044q.j jVar, C0053a c0053a, p062w1.d dVar) {
        super(2, dVar);
        this.f706n = jVar;
        this.f707o = c0053a;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0059g) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0059g c0059g = new C0059g(this.f706n, (C0053a) this.f707o, dVar);
        c0059g.f705m = obj;
        return c0059g;
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f704l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
            return p050s1.m.a;
        }
        S0.h.R(obj);
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f705m;
        P1.w wVar = this.f706n.a;
        K k2 = new K((C0053a) this.f707o, 1, interfaceC0190y);
        this.f704l = 1;
        wVar.getClass();
        P1.w.m(wVar, k2, this);
        return aVar;
    }
}
