package androidx.compose.ui.draw;

import E1.c;
import F1.j;
import V.n;
import Z.g;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithContentElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4151b;

    public DrawWithContentElement(c cVar) {
        this.f4151b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && j.a(this.f4151b, ((DrawWithContentElement) obj).f4151b);
    }

    public final int hashCode() {
        return this.f4151b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        g gVar = new g();
        gVar.f3908u = this.f4151b;
        return gVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((g) nVar).f3908u = this.f4151b;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f4151b + ')';
    }
}
