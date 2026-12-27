package N;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2291i;

    public a(int i2, int i3) {
        this.f2290h = i2;
        this.f2291i = i3;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2290h < this.f2291i;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2290h > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2290h;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2290h - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
