package p021i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: i.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0348c implements Set {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0351f f4903h;

    public C0348c(C0351f c0351f) {
        this.f4903h = c0351f;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f4903h.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4903h.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f4903h.i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C0351f c0351f = this.f4903h;
        int iHashCode = 0;
        for (int i2 = c0351f.f4893j - 1; i2 >= 0; i2--) {
            Object objE = c0351f.e(i2);
            iHashCode += objE == null ? 0 : objE.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f4903h.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0347b(this.f4903h, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C0351f c0351f = this.f4903h;
        int iC = c0351f.c(obj);
        if (iC < 0) {
            return false;
        }
        c0351f.f(iC);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f4903h.j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0351f c0351f = this.f4903h;
        int i2 = c0351f.f4893j;
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (!collection.contains(c0351f.e(i3))) {
                c0351f.f(i3);
            }
        }
        return i2 != c0351f.f4893j;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f4903h.f4893j;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C0351f c0351f = this.f4903h;
        int i2 = c0351f.f4893j;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = c0351f.e(i3);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0351f c0351f = this.f4903h;
        int i2 = c0351f.f4893j;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = c0351f.e(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
