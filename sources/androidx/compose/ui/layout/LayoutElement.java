package androidx.compose.ui.layout;

import E1.f;
import F1.j;
import V.n;
import p046r0.C0522u;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4204b;

    public LayoutElement(f fVar) {
        this.f4204b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && j.a(this.f4204b, ((LayoutElement) obj).f4204b);
    }

    public final int hashCode() {
        return this.f4204b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        C0522u c0522u = new C0522u();
        c0522u.f6315u = this.f4204b;
        return c0522u;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((C0522u) nVar).f6315u = this.f4204b;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f4204b + ')';
    }
}
