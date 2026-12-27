package p021i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: i.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350e implements Collection {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0351f f4908h;

    public C0350e(C0351f c0351f) {
        this.f4908h = c0351f;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f4908h.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4908h.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f4908h.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0347b(this.f4908h, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0351f c0351f = this.f4908h;
        int iA = c0351f.a(obj);
        if (iA < 0) {
            return false;
        }
        c0351f.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0351f c0351f = this.f4908h;
        int i2 = c0351f.f4893j;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (collection.contains(c0351f.h(i3))) {
                c0351f.f(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0351f c0351f = this.f4908h;
        int i2 = c0351f.f4893j;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (!collection.contains(c0351f.h(i3))) {
                c0351f.f(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f4908h.f4893j;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C0351f c0351f = this.f4908h;
        int i2 = c0351f.f4893j;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = c0351f.h(i3);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0351f c0351f = this.f4908h;
        int i2 = c0351f.f4893j;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = c0351f.h(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
