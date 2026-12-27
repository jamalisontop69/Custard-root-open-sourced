package M1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class E extends R1.q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2209l = AtomicIntegerFieldUpdater.newUpdater(E.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // R1.q, M1.i0
    public final void D(Object obj) {
        E(obj);
    }

    @Override // R1.q, M1.i0
    public final void E(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f2209l;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                R1.a.h(p056u1.c.e(this.f2712k), A.q(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
