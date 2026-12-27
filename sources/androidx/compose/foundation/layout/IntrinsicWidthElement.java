package androidx.compose.foundation.layout;

import V.n;
import p030l.AbstractC0382j;
import p045r.G;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4048b = 2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.f4048b == intrinsicWidthElement.f4048b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC0382j.c(this.f4048b) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        G g2 = new G();
        g2.f6144u = this.f4048b;
        g2.f6145v = true;
        return g2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        G g2 = (G) nVar;
        g2.f6144u = this.f4048b;
        g2.f6145v = true;
    }
}
