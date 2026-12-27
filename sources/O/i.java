package O;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, G1.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R.c f2364h;

    public i(R.c cVar) {
        this.f2364h = cVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f2364h.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2364h.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new p(2);
        }
        return new h(this.f2364h, oVarArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        R.c cVar = this.f2364h;
        cVar.getClass();
        return cVar.f2601l;
    }
}
