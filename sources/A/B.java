package A;

import C.Y;
import J.C0114d;
import J.C0135n0;
import J.Z;
import p052t0.InterfaceC0539k;
import p052t0.InterfaceC0540l;
import p052t0.InterfaceC0544p;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final class B extends V.n implements InterfaceC0539k, InterfaceC0544p, InterfaceC0540l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0007h f3u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public T f4v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Y f5w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0135n0 f6x = C0114d.M(null, Z.f1892m);

    public B(C0007h c0007h, T t2, Y y2) {
        this.f3u = c0007h;
        this.f4v = t2;
        this.f5w = y2;
    }

    @Override // V.n
    public final void A0() {
        C0007h c0007h = this.f3u;
        if (c0007h.a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
        }
        c0007h.a = this;
    }

    @Override // V.n
    public final void B0() {
        this.f3u.k(this);
    }

    @Override // p052t0.InterfaceC0544p
    public final void a0(p052t0.Z z2) {
        this.f6x.setValue(z2);
    }
}
