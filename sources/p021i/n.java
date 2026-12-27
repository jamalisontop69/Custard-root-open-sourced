package p021i;

import F1.j;
import java.util.ConcurrentModificationException;
import p024j.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f4919b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4920c = new Object();

    public static final void a(C0352g c0352g, int i2) {
        j.e(c0352g, "<this>");
        c0352g.f4912h = new int[i2];
        c0352g.f4913i = new Object[i2];
    }

    public static final int b(C0352g c0352g, Object obj, int i2) {
        j.e(c0352g, "<this>");
        int i3 = c0352g.f4914j;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = a.a(c0352g.f4912h, c0352g.f4914j, i2);
            if (iA < 0 || j.a(obj, c0352g.f4913i[iA])) {
                return iA;
            }
            int i4 = iA + 1;
            while (i4 < i3 && c0352g.f4912h[i4] == i2) {
                if (j.a(obj, c0352g.f4913i[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iA - 1; i5 >= 0 && c0352g.f4912h[i5] == i2; i5--) {
                if (j.a(obj, c0352g.f4913i[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
