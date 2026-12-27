package androidx.compose.ui.input.rotary;

import E1.c;
import F1.j;
import V.n;
import p052t0.Q;
import p055u0.C0605n;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4203b = C0605n.f7294l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return j.a(this.f4203b, ((RotaryInputElement) obj).f4203b) && j.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        c cVar = this.f4203b;
        return (cVar == null ? 0 : cVar.hashCode()) * 31;
    }

    @Override // p052t0.Q
    public final n j() {
        p042p0.a aVar = new p042p0.a();
        aVar.f6114u = this.f4203b;
        aVar.f6115v = null;
        return aVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        p042p0.a aVar = (p042p0.a) nVar;
        aVar.f6114u = this.f4203b;
        aVar.f6115v = null;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.f4203b + ", onPreRotaryScrollEvent=null)";
    }
}
