package K1;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {
    public final AtomicReference a;

    public a(k kVar) {
        this.a = new AtomicReference(kVar);
    }

    @Override // K1.g
    public final Iterator iterator() {
        g gVar = (g) this.a.getAndSet(null);
        if (gVar != null) {
            return gVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
