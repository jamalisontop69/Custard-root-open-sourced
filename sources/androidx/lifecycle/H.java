package androidx.lifecycle;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class H implements r, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f4250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4251j;

    public H(String str, G g2) {
        this.f4249h = str;
        this.f4250i = g2;
    }

    public final void a(v vVar, p041o1.e eVar) {
        F1.j.e(eVar, "registry");
        F1.j.e(vVar, "lifecycle");
        if (!(!this.f4251j)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f4251j = true;
        vVar.a(this);
        eVar.c(this.f4249h, this.f4250i.f4248e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        if (enumC0288n == EnumC0288n.ON_DESTROY) {
            this.f4251j = false;
            interfaceC0293t.c().f(this);
        }
    }
}
