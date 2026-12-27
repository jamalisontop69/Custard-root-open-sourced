package androidx.compose.ui.layout;

import F1.j;
import V.n;
import p046r0.C0520s;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class LayoutIdElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4205b;

    public LayoutIdElement(String str) {
        this.f4205b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && j.a(this.f4205b, ((LayoutIdElement) obj).f4205b);
    }

    public final int hashCode() {
        return this.f4205b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        C0520s c0520s = new C0520s();
        c0520s.f6314u = this.f4205b;
        return c0520s;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((C0520s) nVar).f6314u = this.f4205b;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f4205b + ')';
    }
}
