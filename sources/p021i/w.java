package p021i;

import F1.j;
import I1.d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public Object[] a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4955b;

    public final void a(Object obj) {
        int i2 = this.f4955b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i2, (objArr.length * 3) / 2));
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.a = objArrCopyOf;
        }
        Object[] objArr2 = this.a;
        int i3 = this.f4955b;
        objArr2[i3] = obj;
        this.f4955b = i3 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            int i2 = wVar.f4955b;
            int i3 = this.f4955b;
            if (i2 == i3) {
                Object[] objArr = this.a;
                Object[] objArr2 = wVar.a;
                d dVarT = K1.j.T(0, i3);
                int i4 = dVarT.f1720h;
                int i5 = dVarT.f1721i;
                if (i4 > i5) {
                    return true;
                }
                while (j.a(objArr[i4], objArr2[i4])) {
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
        Object[] objArr = this.a;
        int i2 = this.f4955b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.a;
        int i2 = this.f4955b;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                j.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        j.d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
