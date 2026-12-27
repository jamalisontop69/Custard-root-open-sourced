package R1;

import M1.AbstractC0186u;
import M1.C;
import M1.C0173g;
import M1.D;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0186u implements D {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2697o = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0186u f2698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2699k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D f2700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f2701m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f2702n;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(AbstractC0186u abstractC0186u, int i2) {
        this.f2698j = abstractC0186u;
        this.f2699k = i2;
        D d2 = abstractC0186u instanceof D ? (D) abstractC0186u : null;
        this.f2700l = d2 == null ? C.a : d2;
        this.f2701m = new j();
        this.f2702n = new Object();
    }

    @Override // M1.D
    public final void c(long j2, C0173g c0173g) {
        this.f2700l.c(j2, c0173g);
    }

    @Override // M1.AbstractC0186u
    public final void d(p062w1.i iVar, Runnable runnable) {
        Runnable runnableK;
        this.f2701m.a(runnable);
        if (f2697o.get(this) >= this.f2699k || !m() || (runnableK = k()) == null) {
            return;
        }
        this.f2698j.d(this, new N1.c(this, runnableK));
    }

    public final Runnable k() {
        while (true) {
            Runnable runnable = (Runnable) this.f2701m.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f2702n) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2697o;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f2701m.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean m() {
        synchronized (this.f2702n) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2697o;
            if (atomicIntegerFieldUpdater.get(this) >= this.f2699k) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
