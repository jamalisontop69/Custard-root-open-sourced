package J;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class W implements E0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E1.e f1884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final R1.d f1885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M1.p0 f1886j;

    public W(p062w1.i iVar, E1.e eVar) {
        this.f1884h = eVar;
        this.f1885i = M1.A.a(iVar);
    }

    @Override // J.E0
    public final void b() {
        M1.p0 p0Var = this.f1886j;
        if (p0Var != null) {
            p0Var.G(new Y());
        }
        this.f1886j = null;
    }

    @Override // J.E0
    public final void c() {
        M1.p0 p0Var = this.f1886j;
        if (p0Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            p0Var.a(cancellationException);
        }
        this.f1886j = M1.A.p(this.f1885i, null, null, this.f1884h, 3);
    }

    @Override // J.E0
    public final void d() {
        M1.p0 p0Var = this.f1886j;
        if (p0Var != null) {
            p0Var.G(new Y());
        }
        this.f1886j = null;
    }
}
