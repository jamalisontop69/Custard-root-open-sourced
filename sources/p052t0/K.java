package p052t0;

import A.y;
import F1.j;
import p031l0.c;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    public final D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6724b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6737o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6738q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public I f6740s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6725c = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final J f6739r = new J(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6741t = c.b(0, 0, 15);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y f6742u = new y(this, 28);

    public K(D d2) {
        this.a = d2;
    }

    public final Z a() {
        return (Z) this.a.D.f1998d;
    }

    public final void b(int i2) {
        int i3 = this.f6736n;
        this.f6736n = i2;
        if ((i3 == 0) != (i2 == 0)) {
            D dT = this.a.t();
            K k2 = dT != null ? dT.E : null;
            if (k2 != null) {
                if (i2 == 0) {
                    k2.b(k2.f6736n - 1);
                } else {
                    k2.b(k2.f6736n + 1);
                }
            }
        }
    }

    public final void c(int i2) {
        int i3 = this.f6738q;
        this.f6738q = i2;
        if ((i3 == 0) != (i2 == 0)) {
            D dT = this.a.t();
            K k2 = dT != null ? dT.E : null;
            if (k2 != null) {
                if (i2 == 0) {
                    k2.c(k2.f6738q - 1);
                } else {
                    k2.c(k2.f6738q + 1);
                }
            }
        }
    }

    public final void d(boolean z2) {
        if (this.f6735m != z2) {
            this.f6735m = z2;
            if (z2 && !this.f6734l) {
                b(this.f6736n + 1);
            } else {
                if (z2 || this.f6734l) {
                    return;
                }
                b(this.f6736n - 1);
            }
        }
    }

    public final void e(boolean z2) {
        if (this.f6734l != z2) {
            this.f6734l = z2;
            if (z2 && !this.f6735m) {
                b(this.f6736n + 1);
            } else {
                if (z2 || this.f6735m) {
                    return;
                }
                b(this.f6736n - 1);
            }
        }
    }

    public final void f(boolean z2) {
        if (this.p != z2) {
            this.p = z2;
            if (z2 && !this.f6737o) {
                c(this.f6738q + 1);
            } else {
                if (z2 || this.f6737o) {
                    return;
                }
                c(this.f6738q - 1);
            }
        }
    }

    public final void g(boolean z2) {
        if (this.f6737o != z2) {
            this.f6737o = z2;
            if (z2 && !this.p) {
                c(this.f6738q + 1);
            } else {
                if (z2 || this.p) {
                    return;
                }
                c(this.f6738q - 1);
            }
        }
    }

    public final void h() {
        J j2 = this.f6739r;
        Object obj = j2.f6721x;
        D d2 = this.a;
        K k2 = j2.f6710N;
        if ((obj != null || k2.a().N() != null) && j2.f6720w) {
            j2.f6720w = false;
            j2.f6721x = k2.a().N();
            D dT = d2.t();
            if (dT != null) {
                D.S(dT, false, 7);
            }
        }
        I i2 = this.f6740s;
        if (i2 != null) {
            Object obj2 = i2.f6685C;
            K k3 = i2.E;
            if (obj2 == null) {
                N nO0 = k3.a().O0();
                j.b(nO0);
                if (nO0.f6749s.N() == null) {
                    return;
                }
            }
            if (i2.f6684B) {
                i2.f6684B = false;
                N nO1 = k3.a().O0();
                j.b(nO1);
                i2.f6685C = nO1.f6749s.N();
                if (AbstractC0534f.p(d2)) {
                    D dT2 = d2.t();
                    if (dT2 != null) {
                        D.S(dT2, false, 7);
                        return;
                    }
                    return;
                }
                D dT3 = d2.t();
                if (dT3 != null) {
                    D.Q(dT3, false, 7);
                }
            }
        }
    }
}
