package J;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1851h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J0 f1852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1855l;

    public O(J0 j2, int i2, int i3) {
        this.f1852i = j2;
        this.f1853j = i3;
        this.f1854k = i2;
        this.f1855l = j2.f1819n;
        if (j2.f1818m) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1851h) {
            case 0:
                return this.f1854k < this.f1853j;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1851h) {
            case 0:
                J0 j2 = this.f1852i;
                int i2 = j2.f1819n;
                int i3 = this.f1855l;
                if (i2 != i3) {
                    throw new ConcurrentModificationException();
                }
                int i4 = this.f1854k;
                this.f1854k = C0114d.j(j2.f1813h, i4) + i4;
                return new K0(j2, i4, i3);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1851h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public O(J0 j2, int i2, P p, C0114d c0114d) {
        this.f1852i = j2;
        this.f1853j = i2;
        this.f1854k = j2.f1819n;
    }
}
