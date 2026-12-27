package p051t;

import p052t0.D;
import p053t1.l;
import p054u.InterfaceC0571q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0571q {
    public final x a;

    public d(x xVar) {
        this.a = xVar;
    }

    @Override // p054u.InterfaceC0571q
    public final int a() {
        return this.a.g().f6567j;
    }

    @Override // p054u.InterfaceC0571q
    public final int b() {
        return ((o) l.p0(this.a.g().f6564g)).a;
    }

    @Override // p054u.InterfaceC0571q
    public final int c() {
        return this.a.f6617b.a();
    }

    @Override // p054u.InterfaceC0571q
    public final void d() {
        D d2 = this.a.f6623h;
        if (d2 != null) {
            d2.l();
        }
    }

    @Override // p054u.InterfaceC0571q
    public final boolean e() {
        return !this.a.g().f6564g.isEmpty();
    }
}
