package p054u;

import J.C0114d;
import J.C0129k0;
import J.C0135n0;
import J.Z;

/* JADX INFO: loaded from: classes.dex */
public final class F {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f6940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0129k0 f6941c = C0114d.L(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0129k0 f6942d = C0114d.L(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f6943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f6944f;

    public F(Object obj, G g2) {
        this.a = obj;
        this.f6940b = g2;
        Z z2 = Z.f1892m;
        this.f6943e = C0114d.M(null, z2);
        this.f6944f = C0114d.M(null, z2);
    }

    public final int a() {
        return this.f6942d.g();
    }

    public final F b() {
        C0129k0 c0129k0 = this.f6942d;
        if (c0129k0.g() == 0) {
            this.f6940b.f6945h.add(this);
            F f2 = (F) this.f6944f.getValue();
            if (f2 != null) {
                f2.b();
            } else {
                f2 = null;
            }
            this.f6943e.setValue(f2);
        }
        c0129k0.h(c0129k0.g() + 1);
        return this;
    }

    public final void c() {
        C0129k0 c0129k0 = this.f6942d;
        if (c0129k0.g() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        c0129k0.h(c0129k0.g() - 1);
        if (c0129k0.g() == 0) {
            this.f6940b.f6945h.remove(this);
            C0135n0 c0135n0 = this.f6943e;
            F f2 = (F) c0135n0.getValue();
            if (f2 != null) {
                f2.c();
            }
            c0135n0.setValue(null);
        }
    }
}
