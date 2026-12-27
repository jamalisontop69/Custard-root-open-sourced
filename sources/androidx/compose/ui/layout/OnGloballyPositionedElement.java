package androidx.compose.ui.layout;

import E1.c;
import V.n;
import p046r0.L;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4206b;

    public OnGloballyPositionedElement(c cVar) {
        this.f4206b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f4206b == ((OnGloballyPositionedElement) obj).f4206b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4206b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        L l2 = new L();
        l2.f6271u = this.f4206b;
        return l2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((L) nVar).f6271u = this.f4206b;
    }
}
