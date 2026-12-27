package androidx.compose.ui.graphics;

import E1.c;
import F1.j;
import V.n;
import p006c0.C0312n;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4177b;

    public BlockGraphicsLayerElement(c cVar) {
        this.f4177b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && j.a(this.f4177b, ((BlockGraphicsLayerElement) obj).f4177b);
    }

    public final int hashCode() {
        return this.f4177b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        return new C0312n(this.f4177b);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        C0312n c0312n = (C0312n) nVar;
        c0312n.f4442u = this.f4177b;
        Z z2 = AbstractC0534f.r(c0312n, 2).f6805u;
        if (z2 != null) {
            z2.m1(c0312n.f4442u, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f4177b + ')';
    }
}
