package K1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Iterator f2153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f2154i;

    public n(f fVar) {
        this.f2154i = fVar;
        this.f2153h = ((g) fVar.f2140c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2153h.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f2154i.f2139b.k(this.f2153h.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
