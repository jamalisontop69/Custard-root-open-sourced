package T;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E1.c f2864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2865f;

    public e(int i2, l lVar, E1.c cVar, g gVar) {
        super(i2, lVar);
        this.f2864e = cVar;
        this.f2865f = gVar;
        gVar.k();
    }

    @Override // T.g
    public final void c() {
        if (this.f2869c) {
            return;
        }
        int i2 = this.f2868b;
        g gVar = this.f2865f;
        if (i2 != gVar.d()) {
            a();
        }
        gVar.l();
        this.f2869c = true;
        synchronized (n.f2890b) {
            int i3 = this.f2870d;
            if (i3 >= 0) {
                n.u(i3);
                this.f2870d = -1;
            }
        }
    }

    @Override // T.g
    public final E1.c f() {
        return this.f2864e;
    }

    @Override // T.g
    public final boolean g() {
        return true;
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
    }

    @Override // T.g
    public final void n(v vVar) {
        I0.n nVar = n.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // T.g
    public final g t(E1.c cVar) {
        return new e(this.f2868b, this.a, n.l(cVar, this.f2864e, true), this.f2865f);
    }
}
