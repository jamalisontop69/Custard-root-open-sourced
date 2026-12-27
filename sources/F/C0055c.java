package F;

import M1.InterfaceC0190y;
import p052t0.AbstractC0534f;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0055c extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0056d f700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p044q.l f701o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0055c(p pVar, C0056d c0056d, p044q.l lVar, p062w1.d dVar) {
        super(2, dVar);
        this.f699m = pVar;
        this.f700n = c0056d;
        this.f701o = lVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0055c) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0055c(this.f699m, this.f700n, this.f701o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f698l;
        p044q.l lVar = this.f701o;
        C0056d c0056d = this.f700n;
        try {
            if (i2 == 0) {
                S0.h.R(obj);
                p pVar = this.f699m;
                this.f698l = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            c0056d.E.g(lVar);
            AbstractC0534f.m(c0056d);
            return p050s1.m.a;
        } catch (Throwable th) {
            c0056d.E.g(lVar);
            AbstractC0534f.m(c0056d);
            throw th;
        }
    }
}
