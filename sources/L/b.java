package L;

import F1.i;
import F1.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements List, G1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f2156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2158j;

    public b(List list, int i2, int i3) {
        this.f2156h = list;
        this.f2157i = i2;
        this.f2158j = i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i2 = this.f2158j;
        this.f2158j = i2 + 1;
        this.f2156h.add(i2, obj);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        this.f2156h.addAll(i2 + this.f2157i, collection);
        this.f2158j = collection.size() + this.f2158j;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i2 = this.f2158j - 1;
        int i3 = this.f2157i;
        if (i3 <= i2) {
            while (true) {
                this.f2156h.remove(i2);
                if (i2 == i3) {
                    break;
                } else {
                    i2--;
                }
            }
        }
        this.f2158j = i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.f2158j;
        for (int i3 = this.f2157i; i3 < i2; i3++) {
            if (j.a(this.f2156h.get(i3), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        p031l0.c.e(i2, this);
        return this.f2156h.get(i2 + this.f2157i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i2 = this.f2158j;
        int i3 = this.f2157i;
        for (int i4 = i3; i4 < i2; i4++) {
            if (j.a(this.f2156h.get(i4), obj)) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2158j == this.f2157i;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i2 = this.f2158j - 1;
        int i3 = this.f2157i;
        if (i3 > i2) {
            return -1;
        }
        while (!j.a(this.f2156h.get(i2), obj)) {
            if (i2 == i3) {
                return -1;
            }
            i2--;
        }
        return i2 - i3;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2 = this.f2158j;
        for (int i3 = this.f2157i; i3 < i2; i3++) {
            List list = this.f2156h;
            if (j.a(list.get(i3), obj)) {
                list.remove(i3);
                this.f2158j--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2 = this.f2158j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i2 != this.f2158j;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2 = this.f2158j;
        int i3 = i2 - 1;
        int i4 = this.f2157i;
        if (i4 <= i3) {
            while (true) {
                List list = this.f2156h;
                if (!collection.contains(list.get(i3))) {
                    list.remove(i3);
                    this.f2158j--;
                }
                if (i3 == i4) {
                    break;
                }
                i3--;
            }
        }
        return i2 != this.f2158j;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        p031l0.c.e(i2, this);
        return this.f2156h.set(i2 + this.f2157i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2158j - this.f2157i;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        p031l0.c.f(this, i2, i3);
        return new b(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.f2156h.add(i2 + this.f2157i, obj);
        this.f2158j++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new c(i2, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f2156h.addAll(this.f2158j, collection);
        this.f2158j = collection.size() + this.f2158j;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        p031l0.c.e(i2, this);
        Object objRemove = this.f2156h.remove(i2 + this.f2157i);
        this.f2158j--;
        return objRemove;
    }
}
