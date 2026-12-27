package V;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3035b;

    public d(float f2) {
        this.f3035b = f2;
    }

    @Override // V.c
    public final long a(long j2, long j3, O0.k kVar) {
        long jD = K1.j.d(((int) (j3 >> 32)) - ((int) (j2 >> 32)), ((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L)));
        float f2 = 1;
        return H1.a.b(Math.round((this.f3035b + f2) * (((int) (jD >> 32)) / 2.0f)), Math.round((f2 - 1.0f) * (((int) (jD & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Float.compare(this.f3035b, ((d) obj).f3035b) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f3035b) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f3035b + ", verticalBias=-1.0)";
    }
}
