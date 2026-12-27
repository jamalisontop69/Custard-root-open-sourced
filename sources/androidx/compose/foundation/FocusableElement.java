package androidx.compose.foundation;

import V.n;
import p033m.I;
import p044q.j;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4003b;

    public FocusableElement(j jVar) {
        this.f4003b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return F1.j.a(this.f4003b, ((FocusableElement) obj).f4003b);
        }
        return false;
    }

    public final int hashCode() {
        j jVar = this.f4003b;
        if (jVar != null) {
            return jVar.hashCode();
        }
        return 0;
    }

    @Override // p052t0.Q
    public final n j() {
        return new I(this.f4003b);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((I) nVar).L0(this.f4003b);
    }
}
