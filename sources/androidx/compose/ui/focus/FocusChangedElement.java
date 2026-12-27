package androidx.compose.ui.focus;

import E1.c;
import F1.j;
import V.n;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4163b;

    public FocusChangedElement(c cVar) {
        this.f4163b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && j.a(this.f4163b, ((FocusChangedElement) obj).f4163b);
    }

    public final int hashCode() {
        return this.f4163b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        p000a0.a aVar = new p000a0.a();
        aVar.f3934u = this.f4163b;
        return aVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((p000a0.a) nVar).f3934u = this.f4163b;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f4163b + ')';
    }
}
