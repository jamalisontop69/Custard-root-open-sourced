package T;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class B extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f2845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E1.c f2848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2849i;

    public B(g gVar, E1.c cVar, boolean z2) {
        E1.c cVarF;
        super(0, l.f2882l);
        this.f2845e = gVar;
        this.f2846f = false;
        this.f2847g = z2;
        this.f2848h = n.l(cVar, (gVar == null || (cVarF = gVar.f()) == null) ? ((C0208b) n.f2897i.get()).f2854e : cVarF, false);
        this.f2849i = C0114d.A();
    }

    @Override // T.g
    public final void c() {
        g gVar;
        this.f2869c = true;
        if (!this.f2847g || (gVar = this.f2845e) == null) {
            return;
        }
        gVar.c();
    }

    @Override // T.g
    public final int d() {
        return u().d();
    }

    @Override // T.g
    public final l e() {
        return u().e();
    }

    @Override // T.g
    public final E1.c f() {
        return this.f2848h;
    }

    @Override // T.g
    public final boolean g() {
        return u().g();
    }

    @Override // T.g
    public final E1.c i() {
        return null;
    }

    @Override // T.g
    public final void k() {
        r.g();
        throw null;
    }

    @Override // T.g
    public final void l() {
        r.g();
        throw null;
    }

    @Override // T.g
    public final void m() {
        u().m();
    }

    @Override // T.g
    public final void n(v vVar) {
        u().n(vVar);
    }

    @Override // T.g
    public final g t(E1.c cVar) {
        E1.c cVarL = n.l(cVar, this.f2848h, true);
        return !this.f2846f ? n.h(u().t(null), cVarL, true) : u().t(cVarL);
    }

    public final g u() {
        g gVar = this.f2845e;
        return gVar == null ? (g) n.f2897i.get() : gVar;
    }
}
