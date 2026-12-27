package androidx.compose.foundation.selection;

import A0.f;
import V.n;
import p033m.V;
import p044q.j;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class SelectableElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f4096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f4098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E1.a f4099g;

    public SelectableElement(boolean z2, j jVar, V v2, boolean z3, f fVar, E1.a aVar) {
        this.f4094b = z2;
        this.f4095c = jVar;
        this.f4096d = v2;
        this.f4097e = z3;
        this.f4098f = fVar;
        this.f4099g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.f4094b == selectableElement.f4094b && F1.j.a(this.f4095c, selectableElement.f4095c) && F1.j.a(this.f4096d, selectableElement.f4096d) && this.f4097e == selectableElement.f4097e && F1.j.a(this.f4098f, selectableElement.f4098f) && this.f4099g == selectableElement.f4099g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f4094b) * 31;
        j jVar = this.f4095c;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        V v2 = this.f4096d;
        int iD = B.j.d((iHashCode2 + (v2 != null ? v2.hashCode() : 0)) * 31, 31, this.f4097e);
        f fVar = this.f4098f;
        return this.f4099g.hashCode() + ((iD + (fVar != null ? Integer.hashCode(fVar.a) : 0)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        p060w.b bVar = new p060w.b(this.f4095c, this.f4096d, this.f4097e, null, this.f4098f, this.f4099g);
        bVar.f7470O = this.f4094b;
        return bVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        p060w.b bVar = (p060w.b) nVar;
        boolean z2 = bVar.f7470O;
        boolean z3 = this.f4094b;
        if (z2 != z3) {
            bVar.f7470O = z3;
            AbstractC0534f.o(bVar);
        }
        bVar.O0(this.f4095c, this.f4096d, this.f4097e, null, this.f4098f, this.f4099g);
    }
}
