package M1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class M extends N implements D {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2218n = AtomicReferenceFieldUpdater.newUpdater(M.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2219o = AtomicReferenceFieldUpdater.newUpdater(M.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(M.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    public void B(Runnable runnable) {
        if (!C(runnable)) {
            B.f2207q.B(runnable);
            return;
        }
        Thread threadR = r();
        if (Thread.currentThread() != threadR) {
            LockSupport.unpark(threadR);
        }
    }

    public final boolean C(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2218n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (p.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof R1.l)) {
                if (obj == A.f2199c) {
                    return false;
                }
                R1.l lVar = new R1.l(8, true);
                lVar.a((Runnable) obj);
                lVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            R1.l lVar2 = (R1.l) obj;
            int iA = lVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                R1.l lVarC = lVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean D() {
        p053t1.j jVar = this.f2223l;
        if (!(jVar != null ? jVar.isEmpty() : true)) {
            return false;
        }
        L l2 = (L) f2219o.get(this);
        if (l2 != null && R1.w.f2721b.get(l2) != 0) {
            return false;
        }
        Object obj = f2218n.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof R1.l) {
            long j2 = R1.l.f2707f.get((R1.l) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == A.f2199c) {
            return true;
        }
        return false;
    }

    public final void E(long j2, K k2) {
        int iC;
        Thread threadR;
        boolean z2 = p.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2219o;
        K k3 = null;
        if (z2) {
            iC = 1;
        } else {
            L l2 = (L) atomicReferenceFieldUpdater.get(this);
            if (l2 == null) {
                L l3 = new L();
                l3.f2217c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, l3) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                F1.j.b(obj);
                l2 = (L) obj;
            }
            iC = k2.c(j2, l2, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                y(j2, k2);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        L l4 = (L) atomicReferenceFieldUpdater.get(this);
        if (l4 != null) {
            synchronized (l4) {
                K[] kArr = l4.a;
                k3 = kArr != null ? kArr[0] : null;
            }
        }
        if (k3 != k2 || Thread.currentThread() == (threadR = r())) {
            return;
        }
        LockSupport.unpark(threadR);
    }

    @Override // M1.D
    public final void c(long j2, C0173g c0173g) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2;
        }
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            J j4 = new J(this, j3 + jNanoTime, c0173g);
            E(jNanoTime, j4);
            c0173g.x(new C0171e(j4, 1));
        }
    }

    @Override // M1.AbstractC0186u
    public final void d(p062w1.i iVar, Runnable runnable) {
        B(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8 A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #0 {, blocks: (B:85:0x00e4, B:87:0x00e8), top: B:102:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    @Override // M1.N
    public final long w() {
        Runnable runnable;
        L l2;
        K k2;
        long jNanoTime;
        K kB;
        if (x()) {
            return 0L;
        }
        L l3 = (L) f2219o.get(this);
        if (l3 != null && R1.w.f2721b.get(l3) != 0) {
            long jNanoTime2 = System.nanoTime();
            do {
                synchronized (l3) {
                    try {
                        K[] kArr = l3.a;
                        K k3 = kArr != null ? kArr[0] : null;
                        if (k3 == null) {
                            kB = null;
                        } else {
                            kB = ((jNanoTime2 - k3.f2215h) > 0L ? 1 : ((jNanoTime2 - k3.f2215h) == 0L ? 0 : -1)) >= 0 ? C(k3) : false ? l3.b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (kB != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2218n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (obj instanceof R1.l) {
                    R1.l lVar = (R1.l) obj;
                    Object objD = lVar.d();
                    if (objD != R1.l.f2708g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    R1.l lVarC = lVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != A.f2199c) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        p053t1.j jVar = this.f2223l;
        if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f2218n.get(this);
        if (obj2 == null) {
            l2 = (L) f2219o.get(this);
            if (l2 != null) {
                synchronized (l2) {
                    K[] kArr2 = l2.a;
                    k2 = kArr2 != null ? kArr2[0] : null;
                }
                if (k2 != null) {
                    jNanoTime = k2.f2215h - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof R1.l) {
            long j2 = R1.l.f2707f.get((R1.l) obj2);
            if (!(((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
            l2 = (L) f2219o.get(this);
            if (l2 != null) {
                synchronized (l2) {
                    K[] kArr3 = l2.a;
                    if (kArr3 != null) {
                    }
                    if (k2 != null) {
                        jNanoTime = k2.f2215h - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != A.f2199c) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    @Override // M1.N
    public void z() {
        K kB;
        ThreadLocal threadLocal = s0.a;
        s0.a.set(null);
        p.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2218n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            R1.t tVar = A.f2199c;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, tVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof R1.l) {
                ((R1.l) obj).b();
                break;
            } else {
                if (obj == tVar) {
                    break;
                }
                R1.l lVar = new R1.l(8, true);
                lVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (w() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            L l2 = (L) f2219o.get(this);
            if (l2 == null) {
                return;
            }
            synchronized (l2) {
                kB = R1.w.f2721b.get(l2) > 0 ? l2.b(0) : null;
            }
            if (kB == null) {
                return;
            } else {
                y(jNanoTime, kB);
            }
        }
    }
}
