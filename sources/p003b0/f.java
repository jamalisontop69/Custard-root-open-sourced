package p003b0;

import S0.h;
import S1.a;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final long a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static final float b(long j2) {
        if (j2 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j2 & 4294967295L));
        }
        a.V();
        throw null;
    }

    public static final float c(long j2) {
        if (j2 != 9205357640488583168L) {
            return Math.min(Float.intBitsToFloat((int) ((j2 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j2 & 2147483647L)));
        }
        a.V();
        throw null;
    }

    public static final float d(long j2) {
        if (j2 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j2 >> 32));
        }
        a.V();
        throw null;
    }

    public static final boolean e(long j2) {
        if (j2 != 9205357640488583168L) {
            long j3 = j2 & (~((((-9223372034707292160L) & j2) >>> 31) * ((long) (-1))));
            return ((j3 & 4294967295L) & (j3 >>> 32)) == 0;
        }
        a.V();
        throw null;
    }

    public static String f(long j2) {
        if (j2 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + h.S(d(j2)) + ", " + h.S(b(j2)) + ')';
    }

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
        return f(this.a);
    }
}
