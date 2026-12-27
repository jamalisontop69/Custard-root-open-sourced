package p053t1;

import S1.a;
import S1.b;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[] f6906k = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f6908i = f6906k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6909j;

    @Override // p053t1.g
    public final int a() {
        return this.f6909j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        int length2;
        int i3 = this.f6909j;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        if (i2 == i3) {
            c(obj);
            return;
        }
        if (i2 == 0) {
            j();
            e(this.f6909j + 1);
            int length3 = this.f6907h;
            if (length3 == 0) {
                Object[] objArr = this.f6908i;
                F1.j.e(objArr, "<this>");
                length3 = objArr.length;
            }
            int i4 = length3 - 1;
            this.f6907h = i4;
            this.f6908i[i4] = obj;
            this.f6909j++;
            return;
        }
        j();
        e(this.f6909j + 1);
        int i5 = i(this.f6907h + i2);
        int i6 = this.f6909j;
        if (i2 < ((i6 + 1) >> 1)) {
            if (i5 == 0) {
                Object[] objArr2 = this.f6908i;
                F1.j.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i5 - 1;
            }
            int i7 = this.f6907h;
            if (i7 == 0) {
                Object[] objArr3 = this.f6908i;
                F1.j.e(objArr3, "<this>");
                length2 = objArr3.length - 1;
            } else {
                length2 = i7 - 1;
            }
            int i8 = this.f6907h;
            if (length >= i8) {
                Object[] objArr4 = this.f6908i;
                objArr4[length2] = objArr4[i8];
                k.W(objArr4, objArr4, i8, i8 + 1, length + 1);
            } else {
                Object[] objArr5 = this.f6908i;
                k.W(objArr5, objArr5, i8 - 1, i8, objArr5.length);
                Object[] objArr6 = this.f6908i;
                objArr6[objArr6.length - 1] = objArr6[0];
                k.W(objArr6, objArr6, 0, 1, length + 1);
            }
            this.f6908i[length] = obj;
            this.f6907h = length2;
        } else {
            int i9 = i(i6 + this.f6907h);
            if (i5 < i9) {
                Object[] objArr7 = this.f6908i;
                k.W(objArr7, objArr7, i5 + 1, i5, i9);
            } else {
                Object[] objArr8 = this.f6908i;
                k.W(objArr8, objArr8, 1, 0, i9);
                Object[] objArr9 = this.f6908i;
                objArr9[0] = objArr9[objArr9.length - 1];
                k.W(objArr9, objArr9, i5 + 1, i5, objArr9.length - 1);
            }
            this.f6908i[i5] = obj;
        }
        this.f6909j++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        F1.j.e(collection, "elements");
        int i3 = this.f6909j;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.f6909j) {
            return addAll(collection);
        }
        j();
        e(collection.size() + this.f6909j);
        int i4 = i(this.f6909j + this.f6907h);
        int i5 = i(this.f6907h + i2);
        int size = collection.size();
        if (i2 < ((this.f6909j + 1) >> 1)) {
            int i6 = this.f6907h;
            int length = i6 - size;
            if (i5 < i6) {
                Object[] objArr = this.f6908i;
                k.W(objArr, objArr, length, i6, objArr.length);
                if (size >= i5) {
                    Object[] objArr2 = this.f6908i;
                    k.W(objArr2, objArr2, objArr2.length - size, 0, i5);
                } else {
                    Object[] objArr3 = this.f6908i;
                    k.W(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f6908i;
                    k.W(objArr4, objArr4, 0, size, i5);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f6908i;
                k.W(objArr5, objArr5, length, i6, i5);
            } else {
                Object[] objArr6 = this.f6908i;
                length += objArr6.length;
                int i7 = i5 - i6;
                int length2 = objArr6.length - length;
                if (length2 >= i7) {
                    k.W(objArr6, objArr6, length, i6, i5);
                } else {
                    k.W(objArr6, objArr6, length, i6, i6 + length2);
                    Object[] objArr7 = this.f6908i;
                    k.W(objArr7, objArr7, 0, this.f6907h + length2, i5);
                }
            }
            this.f6907h = length;
            d(g(i5 - size), collection);
        } else {
            int i8 = i5 + size;
            if (i5 < i4) {
                int i9 = size + i4;
                Object[] objArr8 = this.f6908i;
                if (i9 <= objArr8.length) {
                    k.W(objArr8, objArr8, i8, i5, i4);
                } else if (i8 >= objArr8.length) {
                    k.W(objArr8, objArr8, i8 - objArr8.length, i5, i4);
                } else {
                    int length3 = i4 - (i9 - objArr8.length);
                    k.W(objArr8, objArr8, 0, length3, i4);
                    Object[] objArr9 = this.f6908i;
                    k.W(objArr9, objArr9, i8, i5, length3);
                }
            } else {
                Object[] objArr10 = this.f6908i;
                k.W(objArr10, objArr10, size, 0, i4);
                Object[] objArr11 = this.f6908i;
                if (i8 >= objArr11.length) {
                    k.W(objArr11, objArr11, i8 - objArr11.length, i5, objArr11.length);
                } else {
                    k.W(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f6908i;
                    k.W(objArr12, objArr12, i8, i5, objArr12.length - size);
                }
            }
            d(i5, collection);
        }
        return true;
    }

    @Override // p053t1.g
    public final Object b(int i2) {
        int i3 = this.f6909j;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        if (i2 == m.Z(this)) {
            if (isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            j();
            int i4 = i(m.Z(this) + this.f6907h);
            Object[] objArr = this.f6908i;
            Object obj = objArr[i4];
            objArr[i4] = null;
            this.f6909j--;
            return obj;
        }
        if (i2 == 0) {
            return k();
        }
        j();
        int i5 = i(this.f6907h + i2);
        Object[] objArr2 = this.f6908i;
        Object obj2 = objArr2[i5];
        if (i2 < (this.f6909j >> 1)) {
            int i6 = this.f6907h;
            if (i5 >= i6) {
                k.W(objArr2, objArr2, i6 + 1, i6, i5);
            } else {
                k.W(objArr2, objArr2, 1, 0, i5);
                Object[] objArr3 = this.f6908i;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i7 = this.f6907h;
                k.W(objArr3, objArr3, i7 + 1, i7, objArr3.length - 1);
            }
            Object[] objArr4 = this.f6908i;
            int i8 = this.f6907h;
            objArr4[i8] = null;
            this.f6907h = f(i8);
        } else {
            int i9 = i(m.Z(this) + this.f6907h);
            if (i5 <= i9) {
                Object[] objArr5 = this.f6908i;
                k.W(objArr5, objArr5, i5, i5 + 1, i9 + 1);
            } else {
                Object[] objArr6 = this.f6908i;
                k.W(objArr6, objArr6, i5, i5 + 1, objArr6.length);
                Object[] objArr7 = this.f6908i;
                objArr7[objArr7.length - 1] = objArr7[0];
                k.W(objArr7, objArr7, 0, 1, i9 + 1);
            }
            this.f6908i[i9] = null;
        }
        this.f6909j--;
        return obj2;
    }

    public final void c(Object obj) {
        j();
        e(a() + 1);
        this.f6908i[i(a() + this.f6907h)] = obj;
        this.f6909j = a() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            j();
            h(this.f6907h, i(a() + this.f6907h));
        }
        this.f6907h = 0;
        this.f6909j = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f6908i.length;
        while (i2 < length && it.hasNext()) {
            this.f6908i[i2] = it.next();
            i2++;
        }
        int i3 = this.f6907h;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f6908i[i4] = it.next();
        }
        this.f6909j = collection.size() + a();
    }

    public final void e(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f6908i;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f6906k) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f6908i = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        k.W(objArr, objArr2, 0, this.f6907h, objArr.length);
        Object[] objArr3 = this.f6908i;
        int length2 = objArr3.length;
        int i4 = this.f6907h;
        k.W(objArr3, objArr2, length2 - i4, 0, i4);
        this.f6907h = 0;
        this.f6908i = objArr2;
    }

    public final int f(int i2) {
        Object[] objArr = this.f6908i;
        F1.j.e(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f6908i[this.f6907h];
    }

    public final int g(int i2) {
        return i2 < 0 ? i2 + this.f6908i.length : i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", iA));
        }
        return this.f6908i[i(this.f6907h + i2)];
    }

    public final void h(int i2, int i3) {
        if (i2 < i3) {
            k.a0(this.f6908i, i2, i3);
            return;
        }
        Object[] objArr = this.f6908i;
        k.a0(objArr, i2, objArr.length);
        k.a0(this.f6908i, 0, i3);
    }

    public final int i(int i2) {
        Object[] objArr = this.f6908i;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int i3 = i(a() + this.f6907h);
        int length = this.f6907h;
        if (length < i3) {
            while (length < i3) {
                if (F1.j.a(obj, this.f6908i[length])) {
                    i2 = this.f6907h;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < i3) {
            return -1;
        }
        int length2 = this.f6908i.length;
        while (length < length2) {
            if (F1.j.a(obj, this.f6908i[length])) {
                i2 = this.f6907h;
            } else {
                length++;
            }
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (F1.j.a(obj, this.f6908i[i4])) {
                length = i4 + this.f6908i.length;
                i2 = this.f6907h;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void j() {
        ((AbstractList) this).modCount++;
    }

    public final Object k() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        j();
        Object[] objArr = this.f6908i;
        int i2 = this.f6907h;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f6907h = f(i2);
        this.f6909j = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i2;
        int i3 = i(this.f6909j + this.f6907h);
        int i4 = this.f6907h;
        if (i4 < i3) {
            length = i3 - 1;
            if (i4 <= length) {
                while (!F1.j.a(obj, this.f6908i[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i2 = this.f6907h;
                return length - i2;
            }
            return -1;
        }
        if (i4 > i3) {
            for (int i5 = i3 - 1; -1 < i5; i5--) {
                if (F1.j.a(obj, this.f6908i[i5])) {
                    length = i5 + this.f6908i.length;
                    i2 = this.f6907h;
                    return length - i2;
                }
            }
            Object[] objArr = this.f6908i;
            F1.j.e(objArr, "<this>");
            length = objArr.length - 1;
            int i6 = this.f6907h;
            if (i6 <= length) {
                while (!F1.j.a(obj, this.f6908i[length])) {
                    if (length != i6) {
                        length--;
                    }
                }
                i2 = this.f6907h;
                return length - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i2;
        F1.j.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f6908i.length != 0) {
            int i3 = i(this.f6909j + this.f6907h);
            int i4 = this.f6907h;
            if (i4 < i3) {
                i2 = i4;
                while (i4 < i3) {
                    Object obj = this.f6908i[i4];
                    if (!collection.contains(obj)) {
                        this.f6908i[i2] = obj;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i4++;
                }
                k.a0(this.f6908i, i2, i3);
            } else {
                int length = this.f6908i.length;
                boolean z3 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f6908i;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (!collection.contains(obj2)) {
                        this.f6908i[i5] = obj2;
                        i5++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                i2 = i(i5);
                for (int i6 = 0; i6 < i3; i6++) {
                    Object[] objArr2 = this.f6908i;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (!collection.contains(obj3)) {
                        this.f6908i[i2] = obj3;
                        i2 = f(i2);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                j();
                this.f6909j = g(i2 - this.f6907h);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b.B(i2, i3, this.f6909j);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f6909j) {
            clear();
            return;
        }
        if (i4 == 1) {
            b(i2);
            return;
        }
        j();
        if (i2 < this.f6909j - i3) {
            int i5 = i((i2 - 1) + this.f6907h);
            int i6 = i((i3 - 1) + this.f6907h);
            while (i2 > 0) {
                int i7 = i5 + 1;
                int iMin = Math.min(i2, Math.min(i7, i6 + 1));
                Object[] objArr = this.f6908i;
                int i8 = i6 - iMin;
                int i9 = i5 - iMin;
                k.W(objArr, objArr, i8 + 1, i9 + 1, i7);
                i5 = g(i9);
                i6 = g(i8);
                i2 -= iMin;
            }
            int i10 = i(this.f6907h + i4);
            h(this.f6907h, i10);
            this.f6907h = i10;
        } else {
            int i11 = i(this.f6907h + i3);
            int i12 = i(this.f6907h + i2);
            int i13 = this.f6909j;
            while (true) {
                i13 -= i3;
                if (i13 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f6908i;
                i3 = Math.min(i13, Math.min(objArr2.length - i11, objArr2.length - i12));
                Object[] objArr3 = this.f6908i;
                int i14 = i11 + i3;
                k.W(objArr3, objArr3, i12, i11, i14);
                i11 = i(i14);
                i12 = i(i12 + i3);
            }
            int i15 = i(this.f6909j + this.f6907h);
            h(g(i15 - i4), i15);
        }
        this.f6909j -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int i2;
        F1.j.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f6908i.length != 0) {
            int i3 = i(this.f6909j + this.f6907h);
            int i4 = this.f6907h;
            if (i4 < i3) {
                i2 = i4;
                while (i4 < i3) {
                    Object obj = this.f6908i[i4];
                    if (collection.contains(obj)) {
                        this.f6908i[i2] = obj;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i4++;
                }
                k.a0(this.f6908i, i2, i3);
            } else {
                int length = this.f6908i.length;
                boolean z3 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f6908i;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f6908i[i5] = obj2;
                        i5++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                i2 = i(i5);
                for (int i6 = 0; i6 < i3; i6++) {
                    Object[] objArr2 = this.f6908i;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f6908i[i2] = obj3;
                        i2 = f(i2);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                j();
                this.f6909j = g(i2 - this.f6907h);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", iA));
        }
        int i3 = i(this.f6907h + i2);
        Object[] objArr = this.f6908i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        F1.j.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f6909j;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            F1.j.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int i3 = i(this.f6909j + this.f6907h);
        int i4 = this.f6907h;
        if (i4 < i3) {
            k.Y(this.f6908i, objArr, i4, i3, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f6908i;
            k.W(objArr2, objArr, 0, this.f6907h, objArr2.length);
            Object[] objArr3 = this.f6908i;
            k.W(objArr3, objArr, objArr3.length - this.f6907h, 0, i3);
        }
        a.U(this.f6909j, objArr);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        F1.j.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        j();
        e(collection.size() + a());
        d(i(a() + this.f6907h), collection);
        return true;
    }
}
