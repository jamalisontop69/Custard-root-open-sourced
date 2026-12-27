package J;

/* JADX INFO: loaded from: classes.dex */
public final class J implements E0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E1.c f1811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K f1812i;

    public J(E1.c cVar) {
        this.f1811h = cVar;
    }

    @Override // J.E0
    public final void b() {
        K k2 = this.f1812i;
        if (k2 != null) {
            k2.a();
        }
        this.f1812i = null;
    }

    @Override // J.E0
    public final void c() {
        this.f1812i = (K) this.f1811h.k(C0114d.f1907h);
    }

    @Override // J.E0
    public final void d() {
    }
}
