package p052t0;

import F1.j;
import p046r0.I;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I f6851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M f6852i;

    public j0(I i2, M m2) {
        this.f6851h = i2;
        this.f6852i = m2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return j.a(this.f6851h, j0Var.f6851h) && j.a(this.f6852i, j0Var.f6852i);
    }

    public final int hashCode() {
        return this.f6852i.hashCode() + (this.f6851h.hashCode() * 31);
    }

    @Override // p052t0.g0
    public final boolean k() {
        return this.f6852i.w0().M();
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f6851h + ", placeable=" + this.f6852i + ')';
    }
}
