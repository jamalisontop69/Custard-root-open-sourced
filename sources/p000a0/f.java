package p000a0;

import E1.a;
import E1.c;
import M1.c0;
import p021i.B;
import p021i.G;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f3936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f3937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f3938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f3939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f3940f;

    public f(c0 c0Var, e eVar) {
        this.a = c0Var;
        this.f3936b = eVar;
        int i2 = G.a;
        this.f3937c = new B();
        this.f3938d = new B();
        this.f3939e = new B();
        this.f3940f = new B();
    }

    public final boolean a() {
        return this.f3937c.h() || this.f3939e.h() || this.f3938d.h();
    }

    public final void b(B b2, Object obj) {
        if (b2.a(obj) && this.f3937c.f4888d + this.f3938d.f4888d + this.f3939e.f4888d == 1) {
            this.a.k(new e(0, this, f.class, "invalidateNodes", "invalidateNodes()V", 0, 0));
        }
    }
}
