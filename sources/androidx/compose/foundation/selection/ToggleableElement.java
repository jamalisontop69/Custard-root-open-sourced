package androidx.compose.foundation.selection;

import A0.f;
import V.n;
import p033m.V;
import p044q.j;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class ToggleableElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f4102d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f4104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E1.c f4105g;

    public ToggleableElement(boolean z2, j jVar, boolean z3, f fVar, E1.c cVar) {
        this.f4100b = z2;
        this.f4101c = jVar;
        this.f4103e = z3;
        this.f4104f = fVar;
        this.f4105g = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.f4100b == toggleableElement.f4100b && F1.j.a(this.f4101c, toggleableElement.f4101c) && F1.j.a(this.f4102d, toggleableElement.f4102d) && this.f4103e == toggleableElement.f4103e && F1.j.a(this.f4104f, toggleableElement.f4104f) && this.f4105g == toggleableElement.f4105g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f4100b) * 31;
        j jVar = this.f4101c;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        V v2 = this.f4102d;
        int iD = B.j.d((iHashCode2 + (v2 != null ? v2.hashCode() : 0)) * 31, 31, this.f4103e);
        f fVar = this.f4104f;
        return this.f4105g.hashCode() + ((iD + (fVar != null ? Integer.hashCode(fVar.a) : 0)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new p060w.c(this.f4100b, this.f4101c, this.f4103e, this.f4104f, this.f4105g);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        p060w.c cVar = (p060w.c) nVar;
        boolean z2 = cVar.f7471O;
        boolean z3 = this.f4100b;
        if (z2 != z3) {
            cVar.f7471O = z3;
            AbstractC0534f.o(cVar);
        }
        cVar.f7472P = this.f4105g;
        cVar.O0(this.f4101c, this.f4102d, this.f4103e, null, this.f4104f, cVar.f7473Q);
    }
}
