package androidx.compose.foundation.layout;

import F1.j;
import V.g;
import V.n;
import p045r.C0489l;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.c f4044b;

    public BoxChildDataElement(g gVar) {
        this.f4044b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return j.a(this.f4044b, boxChildDataElement.f4044b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f4044b.hashCode() * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        C0489l c0489l = new C0489l();
        c0489l.f6213u = this.f4044b;
        c0489l.f6214v = false;
        return c0489l;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        C0489l c0489l = (C0489l) nVar;
        c0489l.f6213u = this.f4044b;
        c0489l.f6214v = false;
    }
}
