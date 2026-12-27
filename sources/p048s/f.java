package p048s;

import p052t0.D;
import p053t1.l;
import p054u.InterfaceC0571q;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0571q {
    public final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6362b;

    public f(x xVar, int i2) {
        this.a = xVar;
        this.f6362b = i2;
    }

    @Override // p054u.InterfaceC0571q
    public final int a() {
        return this.a.g().f6424m;
    }

    @Override // p054u.InterfaceC0571q
    public final int b() {
        return Math.min(a() - 1, ((p) l.p0(this.a.g().f6421j)).a + this.f6362b);
    }

    @Override // p054u.InterfaceC0571q
    public final int c() {
        return Math.max(0, this.a.f6467d.a() - this.f6362b);
    }

    @Override // p054u.InterfaceC0571q
    public final void d() {
        D d2 = this.a.f6474k;
        if (d2 != null) {
            d2.l();
        }
    }

    @Override // p054u.InterfaceC0571q
    public final boolean e() {
        return !this.a.g().f6421j.isEmpty();
    }
}
