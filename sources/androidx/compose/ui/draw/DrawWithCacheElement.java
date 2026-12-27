package androidx.compose.ui.draw;

import E1.c;
import F1.j;
import V.n;
import Z.b;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4150b;

    public DrawWithCacheElement(c cVar) {
        this.f4150b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && j.a(this.f4150b, ((DrawWithCacheElement) obj).f4150b);
    }

    public final int hashCode() {
        return this.f4150b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        return new b(new Z.c(), this.f4150b);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        b bVar = (b) nVar;
        bVar.f3903w = this.f4150b;
        bVar.I0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f4150b + ')';
    }
}
