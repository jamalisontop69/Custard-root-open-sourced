package p027k;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5020c;

    public K(float f2, float f3, long j2) {
        this.a = f2;
        this.f5019b = f3;
        this.f5020c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k2 = (K) obj;
        return Float.compare(this.a, k2.a) == 0 && Float.compare(this.f5019b, k2.f5019b) == 0 && this.f5020c == k2.f5020c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5020c) + j.a(this.f5019b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.f5019b + ", duration=" + this.f5020c + ')';
    }
}
