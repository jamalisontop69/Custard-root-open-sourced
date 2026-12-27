package p021i;

import F1.j;
import G1.b;
import G1.e;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p024j.a;
import p053t1.k;
import p053t1.l;

/* JADX INFO: renamed from: i.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0352g implements Collection, Set, b, e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4912h = a.a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f4913i = a.f4986c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4914j;

    public final Object a(int i2) {
        int i3 = this.f4914j;
        Object[] objArr = this.f4913i;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.f4912h;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i2 < i4) {
                    int i5 = i2 + 1;
                    k.V(iArr, iArr, i2, i5, i3);
                    Object[] objArr2 = this.f4913i;
                    k.W(objArr2, objArr2, i2, i5, i3);
                }
                this.f4913i[i4] = null;
            } else {
                n.a(this, i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i2 > 0) {
                    k.X(iArr, this.f4912h, 0, i2, 6);
                    k.Y(objArr, this.f4913i, 0, i2, 6);
                }
                if (i2 < i4) {
                    int i6 = i2 + 1;
                    k.V(iArr, this.f4912h, i2, i6, i3);
                    k.W(objArr, this.f4913i, i2, i6, i3);
                }
            }
            if (i3 != this.f4914j) {
                throw new ConcurrentModificationException();
            }
            this.f4914j = i4;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int iB;
        int i3 = this.f4914j;
        if (obj == null) {
            iB = n.b(this, null, 0);
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iB = n.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i4 = ~iB;
        int[] iArr = this.f4912h;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f4913i;
            n.a(this, i5);
            if (i3 != this.f4914j) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f4912h;
            if (!(iArr2.length == 0)) {
                k.X(iArr, iArr2, 0, iArr.length, 6);
                k.Y(objArr, this.f4913i, 0, objArr.length, 6);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.f4912h;
            int i6 = i4 + 1;
            k.V(iArr3, iArr3, i6, i4, i3);
            Object[] objArr2 = this.f4913i;
            k.W(objArr2, objArr2, i6, i4, i3);
        }
        int i7 = this.f4914j;
        if (i3 == i7) {
            int[] iArr4 = this.f4912h;
            if (i4 < iArr4.length) {
                iArr4[i4] = i2;
                this.f4913i[i4] = obj;
                this.f4914j = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        j.e(collection, "elements");
        int size = collection.size() + this.f4914j;
        int i2 = this.f4914j;
        int[] iArr = this.f4912h;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f4913i;
            n.a(this, size);
            int i3 = this.f4914j;
            if (i3 > 0) {
                k.X(iArr, this.f4912h, 0, i3, 6);
                k.Y(objArr, this.f4913i, 0, this.f4914j, 6);
            }
        }
        if (this.f4914j != i2) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f4914j != 0) {
            this.f4912h = a.a;
            this.f4913i = a.f4986c;
            this.f4914j = 0;
        }
        if (this.f4914j != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? n.b(this, null, 0) : n.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        j.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f4914j == ((Set) obj).size()) {
            try {
                int i2 = this.f4914j;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (((Set) obj).contains(this.f4913i[i3])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f4912h;
        int i2 = this.f4914j;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f4914j <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0347b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? n.b(this, null, 0) : n.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        a(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        j.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        j.e(collection, "elements");
        boolean z2 = false;
        for (int i2 = this.f4914j - 1; -1 < i2; i2--) {
            if (!l.i0(collection, this.f4913i[i2])) {
                a(i2);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f4914j;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return k.Z(this.f4913i, 0, this.f4914j);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4914j * 14);
        sb.append('{');
        int i2 = this.f4914j;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f4913i[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        j.e(objArr, "array");
        int i2 = this.f4914j;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        } else if (objArr.length > i2) {
            objArr[i2] = null;
        }
        k.W(this.f4913i, objArr, 0, 0, this.f4914j);
        return objArr;
    }
}
