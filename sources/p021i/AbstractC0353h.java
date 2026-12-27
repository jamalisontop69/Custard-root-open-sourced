package p021i;

import p053t1.k;

/* JADX INFO: renamed from: i.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0353h {
    public static final float[] a;

    static {
        long[] jArr = E.a;
        int iF = E.f(0);
        int iMax = iF > 0 ? Math.max(7, E.e(iF)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.b0(jArr);
        }
        int i2 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j2)) | j2;
        float[] fArr = new float[iMax];
        a = new float[0];
    }
}
