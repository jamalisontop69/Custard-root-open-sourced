package T1;

import F1.u;
import R1.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f2953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f2954i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f2955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2959n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f2960o;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i2) {
        this.f2960o = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f2953h = new n();
        this.f2954i = new u();
        this.f2955j = b.f2964k;
        this.nextParkedWorker = c.f2969r;
        int iNanoTime = (int) System.nanoTime();
        this.f2958m = iNanoTime == 0 ? 42 : iNanoTime;
        f(i2);
    }

    public final i a(boolean z2) {
        i iVarE;
        i iVarE2;
        c cVar;
        long j2;
        b bVar = this.f2955j;
        b bVar2 = b.f2961h;
        i iVar = null;
        n nVar = this.f2953h;
        c cVar2 = this.f2960o;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.p;
            do {
                cVar = this.f2960o;
                j2 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    nVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f2993b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(nVar);
                        if (iVar2 == null || iVar2.f2982i.f2983h != 1) {
                            int i2 = n.f2995d.get(nVar);
                            int i3 = n.f2994c.get(nVar);
                            while (i2 != i3 && n.f2996e.get(nVar) != 0) {
                                i3--;
                                i iVarC = nVar.c(i3, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(nVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(nVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f2975m.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.p.compareAndSet(cVar, j2, j2 - 4398046511104L));
            this.f2955j = bVar2;
        }
        if (z2) {
            boolean z3 = d(cVar2.f2970h * 2) == 0;
            if (z3 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            nVar.getClass();
            i iVarB = (i) n.f2993b.getAndSet(nVar, null);
            if (iVarB == null) {
                iVarB = nVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z3 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f2958m;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f2958m = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.f2960o;
        if (iD == 0) {
            i iVar = (i) cVar.f2974l.d();
            return iVar != null ? iVar : (i) cVar.f2975m.d();
        }
        i iVar2 = (i) cVar.f2975m.d();
        return iVar2 != null ? iVar2 : (i) cVar.f2974l.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2960o.f2973k);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f2955j;
        boolean z2 = bVar2 == b.f2961h;
        if (z2) {
            c.p.addAndGet(this.f2960o, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f2955j = bVar;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final i i(int i2) {
        int i3;
        i iVarC;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.p;
        c cVar = this.f2960o;
        int i4 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar = null;
        if (i4 < 2) {
            return null;
        }
        int iD = d(i4);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i4) {
            int i6 = iD + 1;
            if (i6 > i4) {
                i6 = 1;
            }
            a aVar = (a) cVar.f2976n.b(i6);
            if (aVar == null || aVar == this) {
                i3 = i6;
            } else {
                n nVar = aVar.f2953h;
                if (i2 != 3) {
                    nVar.getClass();
                    int i7 = n.f2995d.get(nVar);
                    int i8 = n.f2994c.get(nVar);
                    boolean z2 = i2 == 1;
                    while (true) {
                        if (i7 != i8 && (!z2 || n.f2996e.get(nVar) != 0)) {
                            int i9 = i7 + 1;
                            iVarC = nVar.c(i7, z2);
                            if (iVarC != null) {
                                break;
                            }
                            i7 = i9;
                        } else {
                            iVarC = iVar;
                            break;
                        }
                    }
                } else {
                    iVarC = nVar.b();
                }
                u uVar = this.f2954i;
                if (iVarC != null) {
                    uVar.f805h = iVarC;
                    i3 = i6;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f2993b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(nVar);
                        if (iVar2 != null) {
                            if (((iVar2.f2982i.f2983h == 1 ? 1 : 2) & i2) != 0) {
                                l.f2989f.getClass();
                                i3 = i6;
                                long jNanoTime = System.nanoTime() - iVar2.f2981h;
                                long j3 = l.f2985b;
                                if (jNanoTime < j3) {
                                    j2 = j3 - jNanoTime;
                                    iVar = null;
                                    break;
                                }
                                while (true) {
                                    iVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(nVar, iVar2, null)) {
                                        uVar.f805h = iVar2;
                                    } else if (atomicReferenceFieldUpdater.get(nVar) != iVar2) {
                                        i6 = i3;
                                        iVar = null;
                                    }
                                }
                            }
                        }
                        i3 = i6;
                        j2 = -2;
                        break;
                    }
                    if (j2 == -1) {
                        i iVar3 = (i) uVar.f805h;
                        uVar.f805h = iVar;
                        return iVar3;
                    }
                    if (j2 > 0) {
                        jMin = Math.min(jMin, j2);
                    }
                }
                j2 = -1;
                if (j2 == -1) {
                    i iVar4 = (i) uVar.f805h;
                    uVar.f805h = iVar;
                    return iVar4;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
            i5++;
            iD = i3;
            iVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f2957l = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2;
        boolean z3 = false;
        loop0: while (true) {
            boolean z4 = z3;
            while (true) {
                c cVar = this.f2960o;
                cVar.getClass();
                if (c.f2968q.get(cVar) == 0) {
                    b bVar = this.f2955j;
                    b bVar2 = b.f2965l;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i iVarA = a(this.f2959n);
                    long j2 = -2097152;
                    if (iVarA != null) {
                        this.f2957l = 0L;
                        int i2 = iVarA.f2982i.f2983h;
                        this.f2956k = 0L;
                        if (this.f2955j == b.f2963j) {
                            this.f2955j = b.f2962i;
                        }
                        c cVar2 = this.f2960o;
                        if (i2 != 0 && h(b.f2962i) && !cVar2.f() && !cVar2.e(c.p.get(cVar2))) {
                            cVar2.f();
                        }
                        cVar2.getClass();
                        try {
                            iVarA.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (i2 != 0) {
                            c.p.addAndGet(cVar2, -2097152L);
                            if (this.f2955j == bVar2) {
                                break;
                            }
                            this.f2955j = b.f2964k;
                            break;
                        }
                        break;
                    }
                    this.f2959n = z3;
                    if (this.f2957l == 0) {
                        Object obj = this.nextParkedWorker;
                        t tVar = c.f2969r;
                        if (obj != tVar ? true : z3) {
                            p.set(this, -1);
                            while (this.nextParkedWorker != c.f2969r) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar3 = this.f2960o;
                                cVar3.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f2968q;
                                if (atomicIntegerFieldUpdater2.get(cVar3) != 0) {
                                    break;
                                }
                                b bVar3 = this.f2955j;
                                b bVar4 = b.f2965l;
                                if (bVar3 == bVar4) {
                                    break;
                                }
                                h(b.f2963j);
                                Thread.interrupted();
                                if (this.f2956k == 0) {
                                    this.f2956k = System.nanoTime() + this.f2960o.f2972j;
                                }
                                LockSupport.parkNanos(this.f2960o.f2972j);
                                if (System.nanoTime() - this.f2956k >= 0) {
                                    this.f2956k = 0L;
                                    c cVar4 = this.f2960o;
                                    synchronized (cVar4.f2976n) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar4) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.p;
                                                if (((int) (atomicLongFieldUpdater.get(cVar4) & 2097151)) > cVar4.f2970h && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i3 = this.indexInArray;
                                                    z2 = false;
                                                    f(0);
                                                    cVar4.d(this, i3, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar4) & 2097151);
                                                    if (andDecrement != i3) {
                                                        Object objB = cVar4.f2976n.b(andDecrement);
                                                        F1.j.b(objB);
                                                        a aVar = (a) objB;
                                                        cVar4.f2976n.c(i3, aVar);
                                                        aVar.f(i3);
                                                        cVar4.d(aVar, andDecrement, i3);
                                                    }
                                                    cVar4.f2976n.c(andDecrement, null);
                                                    this.f2955j = bVar4;
                                                }
                                            }
                                            z2 = false;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                } else {
                                    z2 = false;
                                }
                                z3 = z2;
                            }
                        } else {
                            c cVar5 = this.f2960o;
                            cVar5.getClass();
                            if (this.nextParkedWorker == tVar) {
                                while (true) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f2967o;
                                    long j3 = atomicLongFieldUpdater2.get(cVar5);
                                    int i4 = this.indexInArray;
                                    this.nextParkedWorker = cVar5.f2976n.b((int) (j3 & 2097151));
                                    if (atomicLongFieldUpdater2.compareAndSet(cVar5, j3, ((2097152 + j3) & j2) | ((long) i4))) {
                                        break;
                                    } else {
                                        j2 = -2097152;
                                    }
                                }
                            }
                        }
                        z3 = z3;
                    } else {
                        if (z4) {
                            h(b.f2963j);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f2957l);
                            this.f2957l = 0L;
                            break;
                        }
                        z4 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f2965l);
    }
}
