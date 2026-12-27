package p053t1;

import F1.j;
import I1.d;
import S0.h;
import S1.a;
import V1.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends h {
    public static List T(Object[] objArr) {
        j.e(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        j.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static void U(char[] cArr, char[] cArr2, int i2, int i3, int i4) {
        j.e(cArr, "<this>");
        j.e(cArr2, "destination");
        System.arraycopy(cArr, i3, cArr2, i2, i4 - i3);
    }

    public static void V(int[] iArr, int[] iArr2, int i2, int i3, int i4) {
        j.e(iArr, "<this>");
        j.e(iArr2, "destination");
        System.arraycopy(iArr, i3, iArr2, i2, i4 - i3);
    }

    public static void W(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        j.e(objArr, "<this>");
        j.e(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static /* synthetic */ void X(int[] iArr, int[] iArr2, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        V(iArr, iArr2, i2, 0, i3);
    }

    public static /* synthetic */ void Y(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        W(objArr, objArr2, 0, i2, i3);
    }

    public static Object[] Z(Object[] objArr, int i2, int i3) {
        j.e(objArr, "<this>");
        int length = objArr.length;
        if (i3 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
            j.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + length + ").");
    }

    public static void a0(Object[] objArr, int i2, int i3) {
        j.e(objArr, "<this>");
        Arrays.fill(objArr, i2, i3, (Object) null);
    }

    public static void b0(long[] jArr) {
        int length = jArr.length;
        j.e(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static d c0(int[] iArr) {
        return new d(0, iArr.length - 1, 1);
    }

    public static int d0(Object[] objArr, Object obj) {
        j.e(objArr, "<this>");
        int i2 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i2 < length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i2 < length2) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static String e0(byte[] bArr, C c2) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (byte b2 : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) c2.k(Byte.valueOf(b2)));
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        j.d(string, "toString(...)");
        return string;
    }

    public static final void f0(Object[] objArr, LinkedHashSet linkedHashSet) {
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
    }

    public static List g0(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new i(objArr, false)) : a.F(objArr[0]);
        }
        return t.f6911h;
    }
}
