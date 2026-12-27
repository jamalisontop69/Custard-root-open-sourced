package androidx.compose.ui.input.nestedscroll;

import A.y;
import F1.j;
import R0.l;
import V.n;
import p034m0.d;
import p034m0.g;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p034m0.a f4195b = l.a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4196c;

    public NestedScrollElement(d dVar) {
        this.f4196c = dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return j.a(nestedScrollElement.f4195b, this.f4195b) && j.a(nestedScrollElement.f4196c, this.f4196c);
    }

    public final int hashCode() {
        int iHashCode = this.f4195b.hashCode() * 31;
        d dVar = this.f4196c;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // p052t0.Q
    public final n j() {
        return new g(this.f4195b, this.f4196c);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        g gVar = (g) nVar;
        gVar.f5607u = this.f4195b;
        d dVar = gVar.f5608v;
        if (dVar.a == gVar) {
            dVar.a = null;
        }
        d dVar2 = this.f4196c;
        if (dVar2 == null) {
            gVar.f5608v = new d();
        } else if (!dVar2.equals(dVar)) {
            gVar.f5608v = dVar2;
        }
        if (gVar.f3055t) {
            d dVar3 = gVar.f5608v;
            dVar3.a = gVar;
            dVar3.f5595b = new y(gVar, 23);
            dVar3.f5596c = gVar.w0();
        }
    }
}
