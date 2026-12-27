package androidx.compose.foundation.layout;

import F1.j;
import V.e;
import V.n;
import p045r.C;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class HorizontalAlignElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4047b;

    public HorizontalAlignElement(e eVar) {
        this.f4047b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return j.a(this.f4047b, horizontalAlignElement.f4047b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4047b.a);
    }

    @Override // p052t0.Q
    public final n j() {
        C c2 = new C();
        c2.f6131u = this.f4047b;
        return c2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((C) nVar).f6131u = this.f4047b;
    }
}
