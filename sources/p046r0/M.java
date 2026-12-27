package p046r0;

import E1.c;
import O0.j;
import V.n;
import p052t0.InterfaceC0549v;

/* JADX INFO: loaded from: classes.dex */
public final class M extends n implements InterfaceC0549v {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f6272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f6273v;

    @Override // p052t0.InterfaceC0549v
    public final void X(long j2) {
        if (j.a(this.f6273v, j2)) {
            return;
        }
        this.f6272u.k(new j(j2));
        this.f6273v = j2;
    }

    @Override // V.n
    public final boolean x0() {
        return true;
    }
}
