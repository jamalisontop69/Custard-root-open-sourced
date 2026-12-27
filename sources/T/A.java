package T;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f2840o;
    public final boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public E1.c f2842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public E1.c f2843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f2844t;

    public A(c cVar, E1.c cVar2, E1.c cVar3, boolean z2, boolean z3) {
        E1.c cVarI;
        E1.c cVarX;
        super(0, l.f2882l, n.l(cVar2, (cVar == null || (cVarX = cVar.f()) == null) ? ((C0208b) n.f2897i.get()).f2854e : cVarX, z2), n.b(cVar3, (cVar == null || (cVarI = cVar.i()) == null) ? ((C0208b) n.f2897i.get()).f2855f : cVarI));
        this.f2840o = cVar;
        this.p = z2;
        this.f2841q = z3;
        this.f2842r = this.f2854e;
        this.f2843s = this.f2855f;
        this.f2844t = C0114d.A();
    }

    @Override // T.c
    public final void A(p021i.B b2) {
        r.g();
        throw null;
    }

    @Override // T.c
    public final c B(E1.c cVar, E1.c cVar2) {
        E1.c cVarL = n.l(cVar, this.f2842r, true);
        E1.c cVarB = n.b(cVar2, this.f2843s);
        return !this.p ? new A(C().B(null, cVarB), cVarL, cVarB, false, true) : C().B(cVarL, cVarB);
    }

    public final c C() {
        c cVar = this.f2840o;
        return cVar == null ? (c) n.f2897i.get() : cVar;
    }

    @Override // T.c, T.g
    public final void c() {
        c cVar;
        this.f2869c = true;
        if (!this.f2841q || (cVar = this.f2840o) == null) {
            return;
        }
        cVar.c();
    }

    @Override // T.g
    public final int d() {
        return C().d();
    }

    @Override // T.g
    public final l e() {
        return C().e();
    }

    @Override // T.c, T.g
    public final E1.c f() {
        return this.f2842r;
    }

    @Override // T.c, T.g
    public final boolean g() {
        return C().g();
    }

    @Override // T.c, T.g
    public final int h() {
        return C().h();
    }

    @Override // T.c, T.g
    public final E1.c i() {
        return this.f2843s;
    }

    @Override // T.c, T.g
    public final void k() {
        r.g();
        throw null;
    }

    @Override // T.c, T.g
    public final void l() {
        r.g();
        throw null;
    }

    @Override // T.c, T.g
    public final void m() {
        C().m();
    }

    @Override // T.c, T.g
    public final void n(v vVar) {
        C().n(vVar);
    }

    @Override // T.g
    public final void q(int i2) {
        r.g();
        throw null;
    }

    @Override // T.g
    public final void r(l lVar) {
        r.g();
        throw null;
    }

    @Override // T.c, T.g
    public final void s(int i2) {
        C().s(i2);
    }

    @Override // T.c, T.g
    public final g t(E1.c cVar) {
        E1.c cVarL = n.l(cVar, this.f2842r, true);
        return !this.p ? n.h(C().t(null), cVarL, true) : C().t(cVarL);
    }

    @Override // T.c
    public final r v() {
        return C().v();
    }

    @Override // T.c
    public final p021i.B w() {
        return C().w();
    }

    @Override // T.c
    /* JADX INFO: renamed from: x */
    public final E1.c f() {
        return this.f2842r;
    }
}
