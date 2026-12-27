package R1;

import M1.n0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends c implements n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2713d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2714c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public r(long j2, r rVar, int i2) {
        super(rVar);
        this.f2714c = j2;
        this.cleanedAndPointers$volatile = i2 << 16;
    }

    @Override // R1.c
    public final boolean c() {
        return f2713d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f2713d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i2, p062w1.i iVar);

    public final void h() {
        if (f2713d.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f2713d;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 65536 + i2));
        return true;
    }
}
