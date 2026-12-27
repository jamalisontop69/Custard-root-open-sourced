package p003b0;

import S0.h;
import S1.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final long a = b.m(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4361b = 0;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static final float b(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static final float c(long j2) {
        return Float.intBitsToFloat((int) (j2 & 4294967295L));
    }

    public static String d(long j2) {
        if (b(j2) == c(j2)) {
            return "CornerRadius.circular(" + h.S(b(j2)) + ')';
        }
        return "CornerRadius.elliptical(" + h.S(b(j2)) + ", " + h.S(c(j2)) + ')';
    }
}
