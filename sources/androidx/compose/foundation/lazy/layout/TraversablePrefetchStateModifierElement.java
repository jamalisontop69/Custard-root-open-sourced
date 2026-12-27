package androidx.compose.foundation.lazy.layout;

import F1.j;
import V.n;
import p052t0.Q;
import p054u.J;
import p054u.Y;

/* JADX INFO: loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f4080b;

    public TraversablePrefetchStateModifierElement(J j2) {
        this.f4080b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && j.a(this.f4080b, ((TraversablePrefetchStateModifierElement) obj).f4080b);
    }

    public final int hashCode() {
        return this.f4080b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        J j2 = this.f4080b;
        Y y2 = new Y();
        y2.f6982u = j2;
        return y2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((Y) nVar).f6982u = this.f4080b;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f4080b + ')';
    }
}
