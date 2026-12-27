package M1;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class B extends M implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final B f2207q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f2208r;

    static {
        Long l2;
        B b2 = new B();
        f2207q = b2;
        b2.t(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f2208r = timeUnit.toNanos(l2.longValue());
    }

    @Override // M1.M
    public final void B(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.B(runnable);
    }

    public final synchronized void F() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            M.f2218n.set(this, null);
            M.f2219o.set(this, null);
            notifyAll();
        }
    }

    @Override // M1.N
    public final Thread r() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(B.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0.a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 == 2 || i2 == 3) {
                    _thread = null;
                    F();
                    if (D()) {
                        return;
                    }
                    r();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jW = w();
                    if (jW == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = f2208r + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            F();
                            if (D()) {
                                return;
                            }
                            r();
                            return;
                        }
                        if (jW > j3) {
                            jW = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jW > 0) {
                        int i3 = debugStatus;
                        if (i3 == 2 || i3 == 3) {
                            _thread = null;
                            F();
                            if (D()) {
                                return;
                            }
                            r();
                            return;
                        }
                        LockSupport.parkNanos(this, jW);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            F();
            if (!D()) {
                r();
            }
            throw th;
        }
    }

    @Override // M1.N
    public final void y(long j2, K k2) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // M1.M, M1.N
    public final void z() {
        debugStatus = 4;
        super.z();
    }
}
