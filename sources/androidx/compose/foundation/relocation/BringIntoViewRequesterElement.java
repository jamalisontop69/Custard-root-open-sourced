package androidx.compose.foundation.relocation;

import F1.j;
import V.n;
import p052t0.Q;
import p057v.c;
import p057v.d;

/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewRequesterElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4093b;

    public BringIntoViewRequesterElement(c cVar) {
        this.f4093b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (j.a(this.f4093b, ((BringIntoViewRequesterElement) obj).f4093b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4093b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        d dVar = new d();
        dVar.f7451u = this.f4093b;
        return dVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        d dVar = (d) nVar;
        c cVar = dVar.f7451u;
        if (cVar instanceof c) {
            j.c(cVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            cVar.a.m(dVar);
        }
        c cVar2 = this.f4093b;
        if (cVar2 instanceof c) {
            cVar2.a.b(dVar);
        }
        dVar.f7451u = cVar2;
    }
}
