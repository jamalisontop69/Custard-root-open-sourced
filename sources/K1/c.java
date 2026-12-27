package K1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Iterator f2129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2130i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f2132k;

    public c(d dVar) {
        this.f2132k = dVar;
        this.f2129h = dVar.a.iterator();
    }

    public final void a() {
        Object next;
        d dVar;
        do {
            Iterator it = this.f2129h;
            if (!it.hasNext()) {
                this.f2130i = 0;
                return;
            } else {
                next = it.next();
                dVar = this.f2132k;
            }
        } while (((Boolean) dVar.f2134c.k(next)).booleanValue() != dVar.f2133b);
        this.f2131j = next;
        this.f2130i = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2130i == -1) {
            a();
        }
        return this.f2130i == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2130i == -1) {
            a();
        }
        if (this.f2130i == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f2131j;
        this.f2131j = null;
        this.f2130i = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
