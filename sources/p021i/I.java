package p021i;

import F1.j;
import java.util.Arrays;
import p024j.a;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ int[] f4894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object[] f4895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ int f4896j;

    public I() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f4894h = new int[i5];
        this.f4895i = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final I clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        j.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        I i2 = (I) objClone;
        i2.f4894h = (int[]) this.f4894h.clone();
        i2.f4895i = (Object[]) this.f4895i.clone();
        return i2;
    }

    public final boolean b(int i2) {
        return a.a(this.f4894h, this.f4896j, i2) >= 0;
    }

    public final Object c(int i2) {
        Object obj;
        int iA = a.a(this.f4894h, this.f4896j, i2);
        if (iA < 0 || (obj = this.f4895i[iA]) == n.f4920c) {
            return null;
        }
        return obj;
    }

    public final void d(int i2, Object obj) {
        int iA = a.a(this.f4894h, this.f4896j, i2);
        if (iA >= 0) {
            this.f4895i[iA] = obj;
            return;
        }
        int i3 = ~iA;
        int i4 = this.f4896j;
        if (i3 < i4) {
            Object[] objArr = this.f4895i;
            if (objArr[i3] == n.f4920c) {
                this.f4894h[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f4894h.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f4894h, i8);
            j.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f4894h = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4895i, i8);
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f4895i = objArrCopyOf;
        }
        int i9 = this.f4896j;
        if (i9 - i3 != 0) {
            int[] iArr = this.f4894h;
            int i10 = i3 + 1;
            k.V(iArr, iArr, i10, i3, i9);
            Object[] objArr2 = this.f4895i;
            k.W(objArr2, objArr2, i10, i3, this.f4896j);
        }
        this.f4894h[i3] = i2;
        this.f4895i[i3] = obj;
        this.f4896j++;
    }

    public final String toString() {
        int i2 = this.f4896j;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.f4896j;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f4894h[i4]);
            sb.append('=');
            Object obj = this.f4895i[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.d(string, "buffer.toString()");
        return string;
    }
}
