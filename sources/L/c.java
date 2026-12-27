package L;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ListIterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f2159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2160i;

    public c(int i2, List list) {
        this.f2159h = list;
        this.f2160i = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f2159h.add(this.f2160i, obj);
        this.f2160i++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2160i < this.f2159h.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2160i > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f2160i;
        this.f2160i = i2 + 1;
        return this.f2159h.get(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2160i;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f2160i - 1;
        this.f2160i = i2;
        return this.f2159h.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2160i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i2 = this.f2160i - 1;
        this.f2160i = i2;
        this.f2159h.remove(i2);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f2159h.set(this.f2160i, obj);
    }
}
