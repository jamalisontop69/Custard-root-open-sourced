package p021i;

import F1.j;
import I1.d;
import java.util.Arrays;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4926b;

    public p(int i2) {
        this.a = i2 == 0 ? k.a : new int[i2];
    }

    public final void a(int i2) {
        b(this.f4926b + 1);
        int[] iArr = this.a;
        int i3 = this.f4926b;
        iArr[i3] = i2;
        this.f4926b = i3 + 1;
    }

    public final void b(int i2) {
        int[] iArr = this.a;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            j.d(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
        }
    }

    public final int c(int i2) {
        if (i2 >= 0 && i2 < this.f4926b) {
            return this.a[i2];
        }
        StringBuilder sbJ = B.j.j(i2, "Index ", " must be in 0..");
        sbJ.append(this.f4926b - 1);
        throw new IndexOutOfBoundsException(sbJ.toString());
    }

    public final int d(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f4926b)) {
            StringBuilder sbJ = B.j.j(i2, "Index ", " must be in 0..");
            sbJ.append(this.f4926b - 1);
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        int[] iArr = this.a;
        int i4 = iArr[i2];
        if (i2 != i3 - 1) {
            k.V(iArr, iArr, i2, i2 + 1, i3);
        }
        this.f4926b--;
        return i4;
    }

    public final void e(int i2, int i3) {
        if (i2 < 0 || i2 >= this.f4926b) {
            StringBuilder sbJ = B.j.j(i2, "set index ", " must be between 0 .. ");
            sbJ.append(this.f4926b - 1);
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        int[] iArr = this.a;
        int i4 = iArr[i2];
        iArr[i2] = i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            int i2 = pVar.f4926b;
            int i3 = this.f4926b;
            if (i2 == i3) {
                int[] iArr = this.a;
                int[] iArr2 = pVar.a;
                d dVarT = K1.j.T(0, i3);
                int i4 = dVarT.f1720h;
                int i5 = dVarT.f1721i;
                if (i4 > i5) {
                    return true;
                }
                while (iArr[i4] == iArr2[i4]) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i2 = this.f4926b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += Integer.hashCode(iArr[i3]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.a;
        int i2 = this.f4926b;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                j.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i4);
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        j.d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public /* synthetic */ p() {
        this(16);
    }
}
