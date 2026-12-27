package J;

/* JADX INFO: renamed from: J.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0152w0 {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0151w f2027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0112c f2028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1.e f2029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p021i.v f2031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p021i.y f2032g;

    public C0152w0(C0151w c0151w) {
        this.f2027b = c0151w;
    }

    public static boolean a(I i2, p021i.y yVar) {
        F1.j.c(i2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        Q0 q0 = i2.f1796j;
        if (q0 == null) {
            q0 = Z.f1892m;
        }
        return !q0.a(i2.h().f1785f, yVar.e(i2));
    }

    public final boolean b() {
        if (this.f2027b == null) {
            return false;
        }
        C0112c c0112c = this.f2028c;
        return c0112c != null ? c0112c.a() : false;
    }

    public final int c(Object obj) {
        int iQ;
        C0151w c0151w = this.f2027b;
        if (c0151w == null || (iQ = c0151w.q(this, obj)) == 0) {
            return 1;
        }
        return iQ;
    }

    public final void d() {
        C0151w c0151w = this.f2027b;
        if (c0151w != null) {
            c0151w.x();
        }
        this.f2027b = null;
        this.f2031f = null;
        this.f2032g = null;
    }

    public final void e(boolean z2) {
        if (z2) {
            this.a |= 32;
        } else {
            this.a &= -33;
        }
    }
}
