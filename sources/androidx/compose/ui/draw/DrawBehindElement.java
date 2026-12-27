package androidx.compose.ui.draw;

import E1.c;
import F1.j;
import V.n;
import Z.d;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4149b;

    public DrawBehindElement(c cVar) {
        this.f4149b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && j.a(this.f4149b, ((DrawBehindElement) obj).f4149b);
    }

    public final int hashCode() {
        return this.f4149b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        d dVar = new d();
        dVar.f3906u = this.f4149b;
        return dVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((d) nVar).f3906u = this.f4149b;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f4149b + ')';
    }
}
