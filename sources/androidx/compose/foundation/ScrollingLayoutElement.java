package androidx.compose.foundation;

import F1.j;
import V.n;
import p033m.n0;
import p033m.o0;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f4021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4023d = true;

    public ScrollingLayoutElement(n0 n0Var, boolean z2) {
        this.f4021b = n0Var;
        this.f4022c = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return j.a(this.f4021b, scrollingLayoutElement.f4021b) && this.f4022c == scrollingLayoutElement.f4022c && this.f4023d == scrollingLayoutElement.f4023d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4023d) + B.j.d(this.f4021b.hashCode() * 31, 31, this.f4022c);
    }

    @Override // p052t0.Q
    public final n j() {
        o0 o0Var = new o0();
        o0Var.f5535u = this.f4021b;
        o0Var.f5536v = this.f4022c;
        o0Var.f5537w = this.f4023d;
        return o0Var;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        o0 o0Var = (o0) nVar;
        o0Var.f5535u = this.f4021b;
        o0Var.f5536v = this.f4022c;
        o0Var.f5537w = this.f4023d;
    }
}
