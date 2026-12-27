package androidx.compose.foundation.text.handwriting;

import F1.j;
import V.n;
import p052t0.Q;
import p069z.c;

/* JADX INFO: loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.a f4115b;

    public StylusHandwritingElementWithNegativePadding(E1.a aVar) {
        this.f4115b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && j.a(this.f4115b, ((StylusHandwritingElementWithNegativePadding) obj).f4115b);
    }

    public final int hashCode() {
        return this.f4115b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        return new c(this.f4115b);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((c) nVar).f7868w = this.f4115b;
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f4115b + ')';
    }
}
