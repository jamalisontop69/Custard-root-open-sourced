package G;

import p030l.C0376d;
import p052t0.InterfaceC0550w;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends V.n implements InterfaceC0550w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f923A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p044q.j f924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f925v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f926w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0376d f927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0376d f928y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f929z;

    @Override // V.n
    public final void A0() {
        M1.A.p(w0(), null, null, new K0(this, null), 3);
    }

    @Override // p052t0.InterfaceC0550w
    public final p046r0.I d(p046r0.J j2, p046r0.G g2, long j3) {
        float f2;
        boolean z2 = false;
        boolean z3 = (g2.f(O0.a.h(j3)) == 0 || g2.R(O0.a.g(j3)) == 0) ? false : true;
        if (this.f926w) {
            f2 = I.l.a;
        } else {
            f2 = (z3 || this.f925v) ? androidx.compose.material3.a.a : androidx.compose.material3.a.f4143b;
        }
        float fT0 = j2.t0(f2);
        C0376d c0376d = this.f928y;
        int iFloatValue = (int) (c0376d != null ? ((Number) c0376d.d()).floatValue() : fT0);
        if (iFloatValue >= 0 && iFloatValue >= 0) {
            z2 = true;
        }
        if (!z2) {
            p031l0.c.R("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
            throw null;
        }
        p046r0.P pE = g2.e(p031l0.c.p(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fT1 = j2.t0((androidx.compose.material3.a.f4145d - j2.b0(fT0)) / 2.0f);
        float fT2 = j2.t0((androidx.compose.material3.a.f4144c - androidx.compose.material3.a.a) - androidx.compose.material3.a.f4146e);
        boolean z4 = this.f926w;
        if (z4 && this.f925v) {
            fT1 = fT2 - j2.t0(I.l.f1556e);
        } else if (z4 && !this.f925v) {
            fT1 = j2.t0(I.l.f1556e);
        } else if (this.f925v) {
            fT1 = fT2;
        }
        C0376d c0376d2 = this.f928y;
        Float f3 = c0376d2 != null ? (Float) c0376d2.f5212e.getValue() : null;
        if (f3 == null || f3.floatValue() != fT0) {
            M1.A.p(w0(), null, null, new H0(this, fT0, null), 3);
        }
        C0376d c0376d3 = this.f927x;
        Float f4 = c0376d3 != null ? (Float) c0376d3.f5212e.getValue() : null;
        if (f4 == null || f4.floatValue() != fT1) {
            M1.A.p(w0(), null, null, new I0(this, fT1, null), 3);
        }
        if (Float.isNaN(this.f923A) && Float.isNaN(this.f929z)) {
            this.f923A = fT0;
            this.f929z = fT1;
        }
        return j2.x(iFloatValue, iFloatValue, p053t1.u.f6912h, new J0(pE, this, fT1));
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
