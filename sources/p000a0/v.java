package p000a0;

import F1.j;
import java.util.Arrays;
import java.util.Comparator;
import p052t0.AbstractC0534f;
import p052t0.D;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparator {
    public static final v a = new v();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        t tVar = (t) obj;
        t tVar2 = (t) obj2;
        int i2 = 0;
        if (!d.t(tVar) || !d.t(tVar2)) {
            if (d.t(tVar)) {
                return -1;
            }
            return d.t(tVar2) ? 1 : 0;
        }
        D dT = AbstractC0534f.t(tVar);
        D dT2 = AbstractC0534f.t(tVar2);
        if (j.a(dT, dT2)) {
            return 0;
        }
        Object[] objArrCopyOf = new D[16];
        int i3 = 0;
        while (dT != null) {
            int i4 = i3 + 1;
            if (objArrCopyOf.length < i4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                j.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            if (i3 != 0) {
                k.W(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i3);
            }
            objArrCopyOf[0] = dT;
            i3++;
            dT = dT.t();
        }
        Object[] objArrCopyOf2 = new D[16];
        int i5 = 0;
        while (dT2 != null) {
            int i6 = i5 + 1;
            if (objArrCopyOf2.length < i6) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i6, objArrCopyOf2.length * 2));
                j.d(objArrCopyOf2, "copyOf(this, newSize)");
            }
            if (i5 != 0) {
                k.W(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i5);
            }
            objArrCopyOf2[0] = dT2;
            i5++;
            dT2 = dT2.t();
        }
        int iMin = Math.min(i3 - 1, i5 - 1);
        if (iMin >= 0) {
            while (j.a(objArrCopyOf[i2], objArrCopyOf2[i2])) {
                if (i2 != iMin) {
                    i2++;
                }
            }
            return j.f(((D) objArrCopyOf[i2]).u(), ((D) objArrCopyOf2[i2]).u());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }
}
