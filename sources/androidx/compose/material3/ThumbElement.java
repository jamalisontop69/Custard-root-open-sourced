package androidx.compose.material3;

import G.L0;
import V.n;
import p030l.AbstractC0377e;
import p044q.j;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class ThumbElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4142c;

    public ThumbElement(j jVar, boolean z2) {
        this.f4141b = jVar;
        this.f4142c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return F1.j.a(this.f4141b, thumbElement.f4141b) && this.f4142c == thumbElement.f4142c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4142c) + (this.f4141b.hashCode() * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        L0 l2 = new L0();
        l2.f924u = this.f4141b;
        l2.f925v = this.f4142c;
        l2.f929z = Float.NaN;
        l2.f923A = Float.NaN;
        return l2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        L0 l2 = (L0) nVar;
        l2.f924u = this.f4141b;
        boolean z2 = l2.f925v;
        boolean z3 = this.f4142c;
        if (z2 != z3) {
            AbstractC0534f.n(l2);
        }
        l2.f925v = z3;
        if (l2.f928y == null && !Float.isNaN(l2.f923A)) {
            l2.f928y = AbstractC0377e.a(l2.f923A);
        }
        if (l2.f927x != null || Float.isNaN(l2.f929z)) {
            return;
        }
        l2.f927x = AbstractC0377e.a(l2.f929z);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f4141b + ", checked=" + this.f4142c + ')';
    }
}
