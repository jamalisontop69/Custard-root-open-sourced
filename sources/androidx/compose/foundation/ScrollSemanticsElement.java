package androidx.compose.foundation;

import F1.j;
import V.n;
import p033m.k0;
import p033m.n0;
import p039o.C0453m;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f4016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0453m f4018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4020f = true;

    public ScrollSemanticsElement(n0 n0Var, boolean z2, C0453m c0453m, boolean z3) {
        this.f4016b = n0Var;
        this.f4017c = z2;
        this.f4018d = c0453m;
        this.f4019e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return j.a(this.f4016b, scrollSemanticsElement.f4016b) && this.f4017c == scrollSemanticsElement.f4017c && j.a(this.f4018d, scrollSemanticsElement.f4018d) && this.f4019e == scrollSemanticsElement.f4019e && this.f4020f == scrollSemanticsElement.f4020f;
    }

    public final int hashCode() {
        int iD = B.j.d(this.f4016b.hashCode() * 31, 31, this.f4017c);
        C0453m c0453m = this.f4018d;
        return Boolean.hashCode(this.f4020f) + B.j.d((iD + (c0453m == null ? 0 : c0453m.hashCode())) * 31, 31, this.f4019e);
    }

    @Override // p052t0.Q
    public final n j() {
        k0 k0Var = new k0();
        k0Var.f5502u = this.f4016b;
        k0Var.f5503v = this.f4017c;
        k0Var.f5504w = this.f4020f;
        return k0Var;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        k0 k0Var = (k0) nVar;
        k0Var.f5502u = this.f4016b;
        k0Var.f5503v = this.f4017c;
        k0Var.f5504w = this.f4020f;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f4016b + ", reverseScrolling=" + this.f4017c + ", flingBehavior=" + this.f4018d + ", isScrollable=" + this.f4019e + ", isVertical=" + this.f4020f + ')';
    }
}
