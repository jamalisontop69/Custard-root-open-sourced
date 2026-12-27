package p053t1;

import B.j;
import S1.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f6919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6922k;

    public z(int i2, Object[] objArr) {
        this.f6919h = objArr;
        if (i2 < 0) {
            throw new IllegalArgumentException(j.f("ring buffer filled size should not be negative but it is ", i2).toString());
        }
        if (i2 <= objArr.length) {
            this.f6920i = objArr.length;
            this.f6922k = i2;
        } else {
            StringBuilder sbJ = j.j(i2, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbJ.append(objArr.length);
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
    }

    @Override // p053t1.b
    public final int a() {
        return this.f6922k;
    }

    public final void b(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(j.f("n shouldn't be negative but it is ", i2).toString());
        }
        if (i2 > this.f6922k) {
            StringBuilder sbJ = j.j(i2, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbJ.append(this.f6922k);
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
        if (i2 > 0) {
            int i3 = this.f6921j;
            int i4 = this.f6920i;
            int i5 = (i3 + i2) % i4;
            Object[] objArr = this.f6919h;
            if (i3 > i5) {
                k.a0(objArr, i3, i4);
                k.a0(objArr, 0, i5);
            } else {
                k.a0(objArr, i3, i5);
            }
            this.f6921j = i5;
            this.f6922k -= i2;
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(j.g("index: ", i2, ", size: ", iA));
        }
        return this.f6919h[(this.f6921j + i2) % this.f6920i];
    }

    @Override // p053t1.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new y(this);
    }

    @Override // p053t1.b, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // p053t1.b, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        F1.j.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f6922k;
        if (length < i2) {
            objArr = Arrays.copyOf(objArr, i2);
            F1.j.d(objArr, "copyOf(...)");
        }
        int i3 = this.f6922k;
        int i4 = this.f6921j;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            objArr2 = this.f6919h;
            if (i6 >= i3 || i4 >= this.f6920i) {
                break;
            }
            objArr[i6] = objArr2[i4];
            i6++;
            i4++;
        }
        while (i6 < i3) {
            objArr[i6] = objArr2[i5];
            i6++;
            i5++;
        }
        a.U(i3, objArr);
        return objArr;
    }
}
