package androidx.compose.ui.layout;

import E1.c;
import K1.j;
import V.n;
import p046r0.M;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4207b;

    public OnSizeChangedModifier(c cVar) {
        this.f4207b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f4207b == ((OnSizeChangedModifier) obj).f4207b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4207b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        c cVar = this.f4207b;
        M m2 = new M();
        m2.f6272u = cVar;
        m2.f6273v = j.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return m2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        M m2 = (M) nVar;
        m2.f6272u = this.f4207b;
        m2.f6273v = j.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
