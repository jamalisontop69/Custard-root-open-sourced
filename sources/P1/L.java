package P1;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class L extends Q1.d {
    public final AtomicReference a = new AtomicReference(null);

    @Override // Q1.d
    public final boolean a(Q1.b bVar) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(x.f2530b);
        return true;
    }

    @Override // Q1.d
    public final p062w1.d[] b(Q1.b bVar) {
        this.a.set(null);
        return Q1.c.a;
    }
}
