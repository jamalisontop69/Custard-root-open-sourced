package T;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E1.c f2866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2867f;

    public f(int i2, l lVar, E1.c cVar) {
        super(i2, lVar);
        this.f2866e = cVar;
        this.f2867f = 1;
    }

    @Override // T.g
    public final void c() {
        if (this.f2869c) {
            return;
        }
        l();
        this.f2869c = true;
        synchronized (n.f2890b) {
            int i2 = this.f2870d;
            if (i2 >= 0) {
                n.u(i2);
                this.f2870d = -1;
            }
        }
    }

    @Override // T.g
    public final E1.c f() {
        return this.f2866e;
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
        this.f2867f++;
    }

    @Override // T.g
    public final void l() {
        int i2 = this.f2867f - 1;
        this.f2867f = i2;
        if (i2 == 0) {
            a();
        }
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
        n.d(this);
        return new e(this.f2868b, this.a, n.l(cVar, this.f2866e, true), this);
    }
}
