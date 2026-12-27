package O0;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.a == ((f) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j2 = this.a;
        if (j2 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(Float.intBitsToFloat((int) (j2 >> 32)))) + ", " + ((Object) e.b(Float.intBitsToFloat((int) (j2 & 4294967295L)))) + ')';
    }
}
