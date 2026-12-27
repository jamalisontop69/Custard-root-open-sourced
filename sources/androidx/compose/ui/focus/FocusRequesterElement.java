package androidx.compose.ui.focus;

import F1.j;
import V.n;
import p000a0.p;
import p000a0.r;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f4166b;

    public FocusRequesterElement(p pVar) {
        this.f4166b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && j.a(this.f4166b, ((FocusRequesterElement) obj).f4166b);
    }

    public final int hashCode() {
        return this.f4166b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        r rVar = new r();
        rVar.f3965u = this.f4166b;
        return rVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        r rVar = (r) nVar;
        rVar.f3965u.a.m(rVar);
        p pVar = this.f4166b;
        rVar.f3965u = pVar;
        pVar.a.b(rVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f4166b + ')';
    }
}
