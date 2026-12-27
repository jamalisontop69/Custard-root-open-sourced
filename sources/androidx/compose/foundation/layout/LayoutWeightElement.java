package androidx.compose.foundation.layout;

import V.n;
import p045r.H;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4050c;

    public LayoutWeightElement(float f2, boolean z2) {
        this.f4049b = f2;
        this.f4050c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.f4049b == layoutWeightElement.f4049b && this.f4050c == layoutWeightElement.f4050c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4050c) + (Float.hashCode(this.f4049b) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        H h2 = new H();
        h2.f6146u = this.f4049b;
        h2.f6147v = this.f4050c;
        return h2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        H h2 = (H) nVar;
        h2.f6146u = this.f4049b;
        h2.f6147v = this.f4050c;
    }
}
