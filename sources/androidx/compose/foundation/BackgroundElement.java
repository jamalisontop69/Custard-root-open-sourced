package androidx.compose.foundation;

import F1.j;
import V.n;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.N;
import p033m.C0412o;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0313o f3991c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3992d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f3993e;

    public BackgroundElement(long j2, N n2) {
        this.f3990b = j2;
        this.f3993e = n2;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C0316s.c(this.f3990b, backgroundElement.f3990b) && j.a(this.f3991c, backgroundElement.f3991c) && this.f3992d == backgroundElement.f3992d && j.a(this.f3993e, backgroundElement.f3993e);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        int iHashCode = Long.hashCode(this.f3990b) * 31;
        AbstractC0313o abstractC0313o = this.f3991c;
        return this.f3993e.hashCode() + B.j.a(this.f3992d, (iHashCode + (abstractC0313o != null ? abstractC0313o.hashCode() : 0)) * 31, 31);
    }

    @Override // p052t0.Q
    public final n j() {
        C0412o c0412o = new C0412o();
        c0412o.f5529u = this.f3990b;
        c0412o.f5530v = this.f3991c;
        c0412o.f5531w = this.f3992d;
        c0412o.f5532x = this.f3993e;
        c0412o.f5533y = 9205357640488583168L;
        return c0412o;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        C0412o c0412o = (C0412o) nVar;
        c0412o.f5529u = this.f3990b;
        c0412o.f5530v = this.f3991c;
        c0412o.f5531w = this.f3992d;
        c0412o.f5532x = this.f3993e;
    }
}
