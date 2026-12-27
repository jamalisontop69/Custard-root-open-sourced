package androidx.compose.foundation.layout;

import F1.j;
import V.n;
import p045r.J;
import p045r.K;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f4055b;

    public PaddingValuesElement(J j2) {
        this.f4055b = j2;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return j.a(this.f4055b, paddingValuesElement.f4055b);
    }

    public final int hashCode() {
        return this.f4055b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        K k2 = new K();
        k2.f6156u = this.f4055b;
        return k2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((K) nVar).f6156u = this.f4055b;
    }
}
