package p063x;

import O0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final float a;

    public b(float f2) {
        this.a = f2;
    }

    @Override // p063x.a
    public final float a(long j2, O0.b bVar) {
        return bVar.t0(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && e.a(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
