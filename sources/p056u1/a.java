package p056u1;

import F1.j;
import S1.b;
import T.u;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p053t1.g;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f7436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f7439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f7440l;

    public a(Object[] objArr, int i2, int i3, a aVar, b bVar) {
        j.e(objArr, "backing");
        j.e(bVar, "root");
        this.f7436h = objArr;
        this.f7437i = i2;
        this.f7438j = i3;
        this.f7439k = aVar;
        this.f7440l = bVar;
        ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
    }

    @Override // p053t1.g
    public final int a() {
        f();
        return this.f7438j;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f7437i + this.f7438j, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        j.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f7437i + this.f7438j, collection, size);
        return size > 0;
    }

    @Override // p053t1.g
    public final Object b(int i2) {
        g();
        f();
        int i3 = this.f7438j;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        return h(this.f7437i + i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.f7437i, this.f7438j);
    }

    public final void d(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        b bVar = this.f7440l;
        a aVar = this.f7439k;
        if (aVar != null) {
            aVar.d(i2, collection, i3);
        } else {
            b bVar2 = b.f7441k;
            bVar.d(i2, collection, i3);
        }
        this.f7436h = bVar.f7442h;
        this.f7438j += i3;
    }

    public final void e(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f7440l;
        a aVar = this.f7439k;
        if (aVar != null) {
            aVar.e(i2, obj);
        } else {
            b bVar2 = b.f7441k;
            bVar.e(i2, obj);
        }
        this.f7436h = bVar.f7442h;
        this.f7438j++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj != this) {
            if (obj instanceof List) {
                if (c.a(this.f7436h, this.f7437i, this.f7438j, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        if (((AbstractList) this.f7440l).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.f7440l.f7444j) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f();
        int i3 = this.f7438j;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        return this.f7436h[this.f7437i + i2];
    }

    public final Object h(int i2) {
        Object objH;
        ((AbstractList) this).modCount++;
        a aVar = this.f7439k;
        if (aVar != null) {
            objH = aVar.h(i2);
        } else {
            b bVar = b.f7441k;
            objH = this.f7440l.h(i2);
        }
        this.f7438j--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f7436h;
        int i2 = this.f7438j;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[this.f7437i + i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f7439k;
        if (aVar != null) {
            aVar.i(i2, i3);
        } else {
            b bVar = b.f7441k;
            this.f7440l.i(i2, i3);
        }
        this.f7438j -= i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i2 = 0; i2 < this.f7438j; i2++) {
            if (j.a(this.f7436h[this.f7437i + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f7438j == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i2, int i3, Collection collection, boolean z2) {
        int iJ;
        a aVar = this.f7439k;
        if (aVar != null) {
            iJ = aVar.j(i2, i3, collection, z2);
        } else {
            b bVar = b.f7441k;
            iJ = this.f7440l.j(i2, i3, collection, z2);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f7438j -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i2 = this.f7438j - 1; i2 >= 0; i2--) {
            if (j.a(this.f7436h[this.f7437i + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        j.e(collection, "elements");
        g();
        f();
        return j(this.f7437i, this.f7438j, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        j.e(collection, "elements");
        g();
        f();
        return j(this.f7437i, this.f7438j, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        g();
        f();
        int i3 = this.f7438j;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        Object[] objArr = this.f7436h;
        int i4 = this.f7437i;
        Object obj2 = objArr[i4 + i2];
        objArr[i4 + i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        b.B(i2, i3, this.f7438j);
        return new a(this.f7436h, this.f7437i + i2, i3 - i2, this, this.f7440l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j.e(objArr, "array");
        f();
        int length = objArr.length;
        int i2 = this.f7438j;
        int i3 = this.f7437i;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f7436h, i3, i2 + i3, objArr.getClass());
            j.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        k.W(this.f7436h, objArr, 0, i3, i2 + i3);
        S1.a.U(this.f7438j, objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return c.b(this.f7436h, this.f7437i, this.f7438j, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        f();
        int i3 = this.f7438j;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        return new u(this, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        g();
        f();
        int i3 = this.f7438j;
        if (i2 >= 0 && i2 <= i3) {
            e(this.f7437i + i2, obj);
            return;
        }
        throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        j.e(collection, "elements");
        g();
        f();
        int i3 = this.f7438j;
        if (i2 >= 0 && i2 <= i3) {
            int size = collection.size();
            d(this.f7437i + i2, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f7436h;
        int i2 = this.f7438j;
        int i3 = this.f7437i;
        return k.Z(objArr, i3, i2 + i3);
    }
}
