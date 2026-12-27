package O0;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final long a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        if (a(j2, 0L)) {
            return "Unspecified";
        }
        if (a(j2, 4294967296L)) {
            return "Sp";
        }
        return a(j2, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.a == ((n) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
