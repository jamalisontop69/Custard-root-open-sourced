package p033m;

import C.d0;
import F1.u;
import V.n;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0539k;
import p052t0.b0;
import p054u.F;

/* JADX INFO: loaded from: classes.dex */
public final class J extends n implements InterfaceC0539k, b0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public F f5405u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5406v;

    @Override // V.n
    public final void C0() {
        F f2 = this.f5405u;
        if (f2 != null) {
            f2.c();
        }
        this.f5405u = null;
    }

    @Override // p052t0.b0
    public final void c0() {
        u uVar = new u();
        AbstractC0534f.q(this, new d0(uVar, 5, this));
        F f2 = (F) uVar.f805h;
        if (this.f5406v) {
            F f3 = this.f5405u;
            if (f3 != null) {
                f3.c();
            }
            if (f2 != null) {
                f2.b();
            } else {
                f2 = null;
            }
            this.f5405u = f2;
        }
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
