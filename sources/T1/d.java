package T1;

import M1.AbstractC0186u;
import M1.O;
import R1.u;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d extends O implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2977j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC0186u f2978k;

    static {
        AbstractC0186u hVar = m.f2992j;
        int i2 = u.a;
        if (64 >= i2) {
            i2 = 64;
        }
        int iJ = R1.a.j("kotlinx.coroutines.io.parallelism", i2, 0, 0, 12);
        hVar.getClass();
        if (iJ < 1) {
            throw new IllegalArgumentException(B.j.f("Expected positive parallelism level, but got ", iJ).toString());
        }
        if (iJ < l.f2987d) {
            if (iJ < 1) {
                throw new IllegalArgumentException(B.j.f("Expected positive parallelism level, but got ", iJ).toString());
            }
            hVar = new R1.h(hVar, iJ);
        }
        f2978k = hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // M1.AbstractC0186u
    public final void d(p062w1.i iVar, Runnable runnable) {
        f2978k.d(iVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(p062w1.j.f7487h, runnable);
    }

    @Override // M1.AbstractC0186u
    public final String toString() {
        return "Dispatchers.IO";
    }
}
