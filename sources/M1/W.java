package M1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class W extends a0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2227m = AtomicIntegerFieldUpdater.newUpdater(W.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final V f2228l;

    public W(V v2) {
        this.f2228l = v2;
    }

    @Override // M1.V
    public final void e(Throwable th) {
        if (f2227m.compareAndSet(this, 0, 1)) {
            this.f2228l.e(th);
        }
    }
}
