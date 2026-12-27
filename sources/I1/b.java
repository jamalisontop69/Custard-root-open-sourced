package I1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1722j;

    public b(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1720h = i2;
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                int i6 = i2 % i4;
                int i7 = ((i5 < 0 ? i5 + i4 : i5) - (i6 < 0 ? i6 + i4 : i6)) % i4;
                i3 -= i7 < 0 ? i7 + i4 : i7;
            }
        } else {
            if (i4 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                int i10 = i3 % i8;
                int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                i3 += i11 < 0 ? i11 + i8 : i11;
            }
        }
        this.f1721i = i3;
        this.f1722j = i4;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f1720h != bVar.f1720h || this.f1721i != bVar.f1721i || this.f1722j != bVar.f1722j) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f1722j + (((this.f1720h * 31) + this.f1721i) * 31);
    }

    public boolean isEmpty() {
        int i2 = this.f1722j;
        int i3 = this.f1721i;
        int i4 = this.f1720h;
        if (i2 > 0) {
            if (i4 <= i3) {
                return false;
            }
        } else if (i4 >= i3) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f1720h, this.f1721i, this.f1722j);
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.f1721i;
        int i3 = this.f1720h;
        int i4 = this.f1722j;
        if (i4 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            i4 = -i4;
        }
        sb.append(i4);
        return sb.toString();
    }
}
