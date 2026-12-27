package G;

import A.C0002c;
import M1.InterfaceC0190y;

/* JADX INFO: renamed from: G.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091q extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p044q.j f1220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ T.q f1221n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0091q(p044q.j jVar, T.q qVar, p062w1.d dVar) {
        super(2, dVar);
        this.f1220m = jVar;
        this.f1221n = qVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0091q) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0091q(this.f1220m, this.f1221n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f1219l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
            return p050s1.m.a;
        }
        S0.h.R(obj);
        P1.w wVar = this.f1220m.a;
        C0002c c0002c = new C0002c(this.f1221n, 1);
        this.f1219l = 1;
        wVar.getClass();
        P1.w.m(wVar, c0002c, this);
        return aVar;
    }
}
