package O;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f2373h = n.f2369e.f2372d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2375j;

    public final void a(Object[] objArr, int i2, int i3) {
        this.f2373h = objArr;
        this.f2374i = i2;
        this.f2375j = i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2375j < this.f2374i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
