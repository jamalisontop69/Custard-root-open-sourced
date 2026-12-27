package androidx.lifecycle;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {
    public final p035m1.a a = new p035m1.a();

    public final void a() {
        p035m1.a aVar = this.a;
        if (aVar == null || aVar.f5612d) {
            return;
        }
        aVar.f5612d = true;
        synchronized (aVar.a) {
            try {
                Iterator it = aVar.f5610b.values().iterator();
                while (it.hasNext()) {
                    p035m1.a.a((AutoCloseable) it.next());
                }
                Iterator it2 = aVar.f5611c.iterator();
                while (it2.hasNext()) {
                    p035m1.a.a((AutoCloseable) it2.next());
                }
                aVar.f5611c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
