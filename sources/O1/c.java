package O1;

import F1.x;
import M1.A;
import M1.C0173g;
import M1.C0183q;
import M1.InterfaceC0172f;
import M1.x0;
import R1.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2400j = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2401k = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2402l = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2403m = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2404n = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2405o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2406q = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2407r = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E1.c f2409i;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i2, E1.c cVar) {
        this.f2408h = i2;
        this.f2409i = cVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        k kVar = e.a;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f2402l.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (v()) {
            kVar2 = e.a;
            F1.j.c(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this._closeCause$volatile = e.f2426s;
    }

    public static boolean C(Object obj) {
        if (obj instanceof InterfaceC0172f) {
            F1.j.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((InterfaceC0172f) obj, p050s1.m.a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final k b(c cVar, long j2, k kVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        cVar.getClass();
        k kVar2 = e.a;
        d dVar = d.p;
        loop0: while (true) {
            objB = R1.a.b(kVar, j2, dVar);
            if (!R1.a.e(objB)) {
                R1.r rVarC = R1.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2404n;
                    R1.r rVar = (R1.r) atomicReferenceFieldUpdater.get(cVar);
                    if (rVar.f2714c >= rVarC.f2714c) {
                        break loop0;
                    }
                    if (!rVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, rVar, rVarC)) {
                            if (!rVar.e()) {
                                break loop0;
                            }
                            rVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == rVar);
                    if (rVarC.e()) {
                        rVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = R1.a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2401k;
        if (zE) {
            cVar.i();
            if (kVar.f2714c * ((long) e.f2410b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
            kVar.a();
            return null;
        }
        k kVar3 = (k) R1.a.c(objB);
        long j5 = kVar3.f2714c;
        if (j5 <= j2) {
            return kVar3;
        }
        long j6 = ((long) e.f2410b) * j5;
        do {
            atomicLongFieldUpdater = f2400j;
            j3 = atomicLongFieldUpdater.get(cVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
        if (j5 * ((long) e.f2410b) >= atomicLongFieldUpdater2.get(cVar)) {
            return null;
        }
        kVar3.a();
        return null;
    }

    public static final void d(c cVar, Object obj, C0173g c0173g) {
        C0183q c0183qA;
        E1.c cVar2 = cVar.f2409i;
        if (cVar2 != null && (c0183qA = R1.a.a(cVar2, obj, null)) != null) {
            A.k(c0183qA, c0173g.f2248l);
        }
        c0173g.d(S0.h.t(cVar.p()));
    }

    public static final int e(c cVar, k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        cVar.getClass();
        kVar.m(i2, obj);
        if (z2) {
            return cVar.E(kVar, i2, obj, j2, obj2, z2);
        }
        Object objK = kVar.k(i2);
        if (objK == null) {
            if (cVar.f(j2)) {
                if (kVar.j(null, i2, e.f2412d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(null, i2, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof x0) {
            kVar.m(i2, null);
            if (cVar.B(objK, obj)) {
                kVar.n(i2, e.f2417i);
                return 0;
            }
            t tVar = e.f2419k;
            if (kVar.f2430f.getAndSet((i2 * 2) + 1, tVar) != tVar) {
                kVar.l(i2, true);
            }
            return 5;
        }
        return cVar.E(kVar, i2, obj, j2, obj2, z2);
    }

    public static void r(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2403m;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(x0 x0Var, boolean z2) {
        if (x0Var instanceof InterfaceC0172f) {
            ((p062w1.d) x0Var).d(S0.h.t(z2 ? o() : p()));
            return;
        }
        if (!(x0Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + x0Var).toString());
        }
        b bVar = (b) x0Var;
        C0173g c0173g = bVar.f2398i;
        F1.j.b(c0173g);
        bVar.f2398i = null;
        bVar.f2397h = e.f2420l;
        Throwable thN = bVar.f2399j.n();
        if (thN == null) {
            c0173g.d(Boolean.FALSE);
        } else {
            c0173g.d(S0.h.t(thN));
        }
    }

    public final boolean B(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof InterfaceC0172f)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            F1.j.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0172f interfaceC0172f = (InterfaceC0172f) obj;
            E1.c cVar = this.f2409i;
            return e.a(interfaceC0172f, obj2, cVar != null ? new R0.f(cVar, obj2, interfaceC0172f.v(), 1) : null);
        }
        F1.j.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        C0173g c0173g = bVar.f2398i;
        F1.j.b(c0173g);
        bVar.f2398i = null;
        bVar.f2397h = obj2;
        Boolean bool = Boolean.TRUE;
        E1.c cVar2 = bVar.f2399j.f2409i;
        return e.a(c0173g, bool, cVar2 != null ? new R0.f(cVar2, obj2, c0173g.f2248l, 1) : null);
    }

    public final Object D(k kVar, int i2, long j2, Object obj) {
        Object objK = kVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = kVar.f2430f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2400j;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f2422n;
                }
                if (kVar.j(objK, i2, obj)) {
                    l();
                    return e.f2421m;
                }
            }
        } else if (objK == e.f2412d && kVar.j(objK, i2, e.f2417i)) {
            l();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            kVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = kVar.k(i2);
            if (objK2 == null || objK2 == e.f2413e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(objK2, i2, e.f2416h)) {
                        l();
                        return e.f2423o;
                    }
                } else {
                    if (obj == null) {
                        return e.f2422n;
                    }
                    if (kVar.j(objK2, i2, obj)) {
                        l();
                        return e.f2421m;
                    }
                }
            } else {
                if (objK2 != e.f2412d) {
                    t tVar = e.f2418j;
                    if (objK2 != tVar && objK2 != e.f2416h) {
                        if (objK2 == e.f2420l) {
                            l();
                            return e.f2423o;
                        }
                        if (objK2 != e.f2415g && kVar.j(objK2, i2, e.f2414f)) {
                            boolean z2 = objK2 instanceof s;
                            if (z2) {
                                objK2 = ((s) objK2).a;
                            }
                            if (C(objK2)) {
                                kVar.n(i2, e.f2417i);
                                l();
                                Object obj3 = atomicReferenceArray.get(i2 * 2);
                                kVar.m(i2, null);
                                return obj3;
                            }
                            kVar.n(i2, tVar);
                            kVar.h();
                            if (z2) {
                                l();
                            }
                            return e.f2423o;
                        }
                    }
                    return e.f2423o;
                }
                if (kVar.j(objK2, i2, e.f2417i)) {
                    l();
                    Object obj4 = atomicReferenceArray.get(i2 * 2);
                    kVar.m(i2, null);
                    return obj4;
                }
            }
        }
    }

    public final int E(k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        while (true) {
            Object objK = kVar.k(i2);
            if (objK == null) {
                if (!f(j2) || z2) {
                    if (z2) {
                        if (kVar.j(null, i2, e.f2418j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(null, i2, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(null, i2, e.f2412d)) {
                    return 1;
                }
            } else {
                if (objK != e.f2413e) {
                    t tVar = e.f2419k;
                    if (objK == tVar) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f2416h) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f2420l) {
                        kVar.m(i2, null);
                        i();
                        return 4;
                    }
                    kVar.m(i2, null);
                    if (objK instanceof s) {
                        objK = ((s) objK).a;
                    }
                    if (B(objK, obj)) {
                        kVar.n(i2, e.f2417i);
                        return 0;
                    }
                    if (kVar.f2430f.getAndSet((i2 * 2) + 1, tVar) == tVar) {
                        return 5;
                    }
                    kVar.l(i2, true);
                    return 5;
                }
                if (kVar.j(objK, i2, e.f2412d)) {
                    return 1;
                }
            }
        }
    }

    public final void F(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (v()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f2402l;
        } while (atomicLongFieldUpdater.get(this) <= j2);
        int i2 = e.f2411c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2403m;
            if (i3 >= i2) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    long j6 = atomicLongFieldUpdater2.get(this);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z2 = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z2) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, j7 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j8 = atomicLongFieldUpdater.get(this);
            if (j8 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // O1.q
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(cancellationException, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [M1.g] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [O1.c, java.lang.Object] */
    @Override // O1.q
    public final Object c(p062w1.d dVar) throws Throwable {
        k kVar;
        ?? r15;
        C0173g c0173g;
        R0.f fVar;
        k kVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2405o;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2400j;
            if (s(atomicLongFieldUpdater.get(this), true)) {
                Throwable thO = o();
                int i2 = R1.s.a;
                throw thO;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2401k;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j2 = e.f2410b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (kVar3.f2714c != j3) {
                k kVarM = m(j3, kVar3);
                if (kVarM == null) {
                    continue;
                } else {
                    kVar = kVarM;
                }
            } else {
                kVar = kVar3;
            }
            Object objD = D(kVar, i3, andIncrement, null);
            t tVar = e.f2421m;
            if (objD == tVar) {
                throw new IllegalStateException("unexpected".toString());
            }
            t tVar2 = e.f2423o;
            if (objD == tVar2) {
                if (andIncrement < q()) {
                    kVar.a();
                }
                kVar3 = kVar;
            } else {
                if (objD != e.f2422n) {
                    kVar.a();
                    return objD;
                }
                C0173g c0173gJ = A.j(p056u1.c.e(dVar));
                try {
                    Object objD2 = D(kVar, i3, andIncrement, c0173gJ);
                    try {
                        if (objD2 != tVar) {
                            c0173g = c0173gJ;
                            E1.c cVar = this.f2409i;
                            p062w1.i iVar = c0173g.f2248l;
                            if (objD2 == tVar2) {
                                if (andIncrement < q()) {
                                    kVar.a();
                                }
                                k kVar4 = (k) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (s(atomicLongFieldUpdater.get(this), true)) {
                                        c0173g.d(S0.h.t(o()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j4 = e.f2410b;
                                    long j5 = andIncrement2 / j4;
                                    int i4 = (int) (andIncrement2 % j4);
                                    if (kVar4.f2714c != j5) {
                                        k kVarM2 = m(j5, kVar4);
                                        if (kVarM2 != null) {
                                            kVar2 = kVarM2;
                                        }
                                    } else {
                                        kVar2 = kVar4;
                                    }
                                    p062w1.i iVar2 = iVar;
                                    E1.c cVar2 = cVar;
                                    objD2 = D(kVar2, i4, andIncrement2, c0173g);
                                    if (objD2 == e.f2421m) {
                                        c0173g.a(kVar2, i4);
                                        break;
                                    }
                                    if (objD2 == e.f2423o) {
                                        if (andIncrement2 < q()) {
                                            kVar2.a();
                                        }
                                        kVar4 = kVar2;
                                        iVar = iVar2;
                                        cVar = cVar2;
                                    } else {
                                        if (objD2 == e.f2422n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        kVar2.a();
                                        fVar = cVar2 != null ? new R0.f(cVar2, objD2, iVar2, 1) : null;
                                    }
                                }
                            } else {
                                kVar.a();
                                fVar = cVar != null ? new R0.f(cVar, objD2, iVar, 1) : null;
                            }
                            c0173g.D(objD2, fVar);
                            break;
                        }
                        c0173g = c0173gJ;
                        c0173g.a(kVar, i3);
                        return c0173g.q();
                    } catch (Throwable th) {
                        th = th;
                        r15 = tVar;
                        r15.B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = c0173gJ;
                }
            }
        }
    }

    public final boolean f(long j2) {
        return j2 < f2402l.get(this) || j2 < f2401k.get(this) + ((long) this.f2408h);
    }

    public final boolean g(Throwable th, boolean z2) {
        boolean z3;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2400j;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                k kVar = e.a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 1) << 60) + (j6 & 1152921504606846975L)));
        }
        t tVar = e.f2426s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2406q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, tVar, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != tVar) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        i();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2407r;
                obj = atomicReferenceFieldUpdater2.get(this);
                t tVar2 = obj == null ? e.f2424q : e.f2425r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, tVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                x.d(1, obj);
                ((E1.c) obj).k(n());
            }
        }
        return z3;
    }

    public final k h(long j2) {
        Object objF;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = p.get(this);
        k kVar = (k) f2404n.get(this);
        if (kVar.f2714c > ((k) obj).f2714c) {
            obj = kVar;
        }
        k kVar2 = (k) f2405o.get(this);
        if (kVar2.f2714c > ((k) obj).f2714c) {
            obj = kVar2;
        }
        R1.c cVar = (R1.c) obj;
        loop0: while (true) {
            cVar.getClass();
            Object obj2 = R1.c.a.get(cVar);
            t tVar = R1.a.f2684b;
            objF = null;
            if (obj2 == tVar) {
                break;
            }
            R1.c cVar2 = (R1.c) obj2;
            if (cVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = R1.c.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, tVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(cVar) == null);
            } else {
                cVar = cVar2;
            }
        }
        k kVar3 = (k) cVar;
        if (u()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i2 = e.f2410b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (kVar4.f2714c * ((long) e.f2410b)) + ((long) i2);
                        if (j3 >= f2401k.get(this)) {
                            while (true) {
                                Object objK = kVar4.k(i2);
                                if (objK != null && objK != e.f2413e) {
                                    if (objK != e.f2412d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.j(objK, i2, e.f2420l)) {
                                    kVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        kVar4 = (k) ((R1.c) R1.c.f2689b.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                j(j3);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((R1.c) R1.c.f2689b.get(kVar5))) {
            for (int i3 = e.f2410b - 1; -1 < i3; i3--) {
                if ((kVar5.f2714c * ((long) e.f2410b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = kVar5.k(i3);
                    if (objK2 != null && objK2 != e.f2413e) {
                        if (!(objK2 instanceof s)) {
                            if (!(objK2 instanceof x0)) {
                                break;
                            }
                            if (kVar5.j(objK2, i3, e.f2420l)) {
                                objF = R1.a.f(objF, objK2);
                                kVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (kVar5.j(objK2, i3, e.f2420l)) {
                                objF = R1.a.f(objF, ((s) objK2).a);
                                kVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.j(objK2, i3, e.f2420l)) {
                            kVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (objF instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objF;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    A((x0) arrayList.get(size), true);
                }
            } else {
                A((x0) objF, true);
            }
        }
        return kVar3;
    }

    public final void i() {
        s(f2400j.get(this), false);
    }

    @Override // O1.q
    public final b iterator() {
        return new b(this);
    }

    public final void j(long j2) {
        C0183q c0183qA;
        k kVar = (k) f2405o.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2401k;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f2408h) + j3, f2402l.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = e.f2410b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (kVar.f2714c != j5) {
                    k kVarM = m(j5, kVar);
                    if (kVarM == null) {
                        continue;
                    } else {
                        kVar = kVarM;
                    }
                }
                Object objD = D(kVar, i2, j3, null);
                if (objD != e.f2423o) {
                    kVar.a();
                    E1.c cVar = this.f2409i;
                    if (cVar != null && (c0183qA = R1.a.a(cVar, objD, null)) != null) {
                        throw c0183qA;
                    }
                } else if (j3 < q()) {
                    kVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [M1.g] */
    @Override // O1.r
    public Object k(Object obj, p062w1.d dVar) throws Throwable {
        k kVar;
        p050s1.m mVar;
        ?? r3;
        C0173g c0173g;
        Object objQ;
        k kVar2;
        C0173g c0173g2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2404n;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2400j;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zS = s(andIncrement, false);
            int i2 = e.f2410b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = kVar3.f2714c;
            p050s1.m mVar2 = p050s1.m.a;
            p065x1.a aVar = p065x1.a.f7495h;
            if (j5 != j4) {
                k kVarB = b(this, j4, kVar3);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zS) {
                    Object objZ = z(obj, dVar);
                    if (objZ != aVar) {
                        mVar = mVar2;
                        break;
                    }
                    return objZ;
                }
            } else {
                kVar = kVar3;
            }
            mVar = mVar2;
            int iE = e(this, kVar, i3, obj, j2, null, zS);
            if (iE == 0) {
                mVar = mVar;
                kVar.a();
                break;
            }
            if (iE != 1) {
                if (iE == 2) {
                    mVar = mVar;
                    if (!zS) {
                        break;
                    }
                    kVar.h();
                    Object objZ2 = z(obj, dVar);
                    if (objZ2 != aVar) {
                        break;
                    }
                    return objZ2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2401k;
                if (iE == 3) {
                    C0173g c0173gJ = A.j(p056u1.c.e(dVar));
                    int i4 = i3;
                    try {
                        int iE2 = e(this, kVar, i4, obj, j2, c0173gJ, false);
                        try {
                            if (iE2 != 0) {
                                if (iE2 == 1) {
                                    c0173g = c0173gJ;
                                    mVar = mVar;
                                    c0173g.d(mVar);
                                } else if (iE2 == 2) {
                                    c0173g = c0173gJ;
                                    mVar = mVar;
                                    c0173g.a(kVar, i3 + i2);
                                } else {
                                    if (iE2 != 4) {
                                        if (iE2 != 5) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        kVar.a();
                                        k kVar4 = (k) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j6 = andIncrement2 & 1152921504606846975L;
                                            boolean zS2 = s(andIncrement2, false);
                                            int i5 = e.f2410b;
                                            long j7 = i5;
                                            long j8 = j6 / j7;
                                            int i6 = (int) (j6 % j7);
                                            if (kVar4.f2714c != j8) {
                                                try {
                                                    k kVarB2 = b(this, j8, kVar4);
                                                    if (kVarB2 != null) {
                                                        kVar2 = kVarB2;
                                                    } else if (zS2) {
                                                        c0173g2 = c0173gJ;
                                                        try {
                                                            d(this, obj, c0173g2);
                                                            c0173g = c0173g2;
                                                            mVar = mVar;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r3 = c0173g2;
                                                            r3.B();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c0173g2 = c0173gJ;
                                                }
                                            } else {
                                                kVar2 = kVar4;
                                            }
                                            c0173gJ = c0173gJ;
                                            k kVar5 = kVar2;
                                            int iE3 = e(this, kVar2, i6, obj, j6, c0173gJ, zS2);
                                            if (iE3 == 0) {
                                                c0173g = c0173gJ;
                                                kVar5.a();
                                            } else if (iE3 != 1) {
                                                if (iE3 == 2) {
                                                    c0173g = c0173gJ;
                                                    if (zS2) {
                                                        kVar5.h();
                                                    } else {
                                                        c0173g.a(kVar5, i6 + i5);
                                                    }
                                                    mVar = mVar;
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected".toString());
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            kVar5.a();
                                                        }
                                                        kVar4 = kVar5;
                                                    } else {
                                                        if (j6 < atomicLongFieldUpdater2.get(this)) {
                                                            kVar5.a();
                                                        }
                                                        c0173g = c0173gJ;
                                                    }
                                                }
                                                d(this, obj, c0173g);
                                                mVar = mVar;
                                            } else {
                                                c0173g = c0173gJ;
                                                mVar = mVar;
                                                c0173g.d(mVar);
                                            }
                                        }
                                        r3.B();
                                        throw th;
                                    }
                                    c0173g = c0173gJ;
                                    mVar = mVar;
                                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        kVar.a();
                                    }
                                    d(this, obj, c0173g);
                                }
                                objQ = c0173g.q();
                                if (objQ != aVar) {
                                    objQ = mVar;
                                }
                                if (objQ == aVar) {
                                    break;
                                }
                                return objQ;
                            }
                            c0173g = c0173gJ;
                            kVar.a();
                            c0173g.d(mVar);
                            objQ = c0173g.q();
                            if (objQ != aVar) {
                                objQ = mVar;
                            }
                            if (objQ == aVar) {
                                break;
                            }
                            return objQ;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = i4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = c0173gJ;
                    }
                } else if (iE != 4) {
                    if (iE == 5) {
                        kVar.a();
                    }
                    kVar3 = kVar;
                } else {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        kVar.a();
                    }
                    Object objZ3 = z(obj, dVar);
                    if (objZ3 == aVar) {
                        return objZ3;
                    }
                }
            }
            mVar = mVar;
            break;
        }
        return mVar;
    }

    public final void l() {
        Object objB;
        if (v()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f2402l.getAndIncrement(this);
            long j2 = andIncrement / ((long) e.f2410b);
            if (q() <= andIncrement) {
                if (kVar.f2714c < j2 && kVar.b() != null) {
                    w(j2, kVar);
                }
                r(this);
                return;
            }
            if (kVar.f2714c != j2) {
                d dVar = d.p;
                while (true) {
                    objB = R1.a.b(kVar, j2, dVar);
                    if (!R1.a.e(objB)) {
                        R1.r rVarC = R1.a.c(objB);
                        while (true) {
                            R1.r rVar = (R1.r) atomicReferenceFieldUpdater.get(this);
                            if (rVar.f2714c >= rVarC.f2714c) {
                                break;
                            }
                            if (!rVarC.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                                    if (!rVar.e()) {
                                        break;
                                    }
                                    rVar.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == rVar);
                            if (rVarC.e()) {
                                rVarC.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (R1.a.e(objB)) {
                    i();
                    w(j2, kVar);
                    r(this);
                } else {
                    k kVar3 = (k) R1.a.c(objB);
                    long j3 = kVar3.f2714c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) e.f2410b);
                        if (f2402l.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f2403m;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            r(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) e.f2410b));
            Object objK = kVar.k(i2);
            boolean z2 = objK instanceof x0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2401k;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(objK, i2, e.f2415g)) {
                while (true) {
                    Object objK2 = kVar.k(i2);
                    if (objK2 instanceof x0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(objK2, i2, new s((x0) objK2))) {
                                r(this);
                                return;
                            }
                        } else if (kVar.j(objK2, i2, e.f2415g)) {
                            if (!C(objK2)) {
                                kVar.n(i2, e.f2418j);
                                kVar.h();
                                break;
                            } else {
                                kVar.n(i2, e.f2412d);
                                r(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == e.f2418j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (kVar.j(objK2, i2, e.f2413e)) {
                                r(this);
                                return;
                            }
                        } else if (objK2 == e.f2412d || objK2 == e.f2416h || objK2 == e.f2417i || objK2 == e.f2419k || objK2 == e.f2420l) {
                            r(this);
                            return;
                        } else if (objK2 != e.f2414f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                r(this);
            } else if (C(objK)) {
                kVar.n(i2, e.f2412d);
                r(this);
                return;
            } else {
                kVar.n(i2, e.f2418j);
                kVar.h();
                r(this);
            }
        }
    }

    public final k m(long j2, k kVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        k kVar2 = e.a;
        d dVar = d.p;
        loop0: while (true) {
            objB = R1.a.b(kVar, j2, dVar);
            if (!R1.a.e(objB)) {
                R1.r rVarC = R1.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2405o;
                    R1.r rVar = (R1.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f2714c >= rVarC.f2714c) {
                        break loop0;
                    }
                    if (!rVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                            if (!rVar.e()) {
                                break loop0;
                            }
                            rVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (rVarC.e()) {
                        rVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        if (R1.a.e(objB)) {
            i();
            if (kVar.f2714c * ((long) e.f2410b) >= q()) {
                return null;
            }
            kVar.a();
            return null;
        }
        k kVar3 = (k) R1.a.c(objB);
        boolean zV = v();
        long j4 = kVar3.f2714c;
        if (!zV && j2 <= f2402l.get(this) / ((long) e.f2410b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = p;
                R1.r rVar2 = (R1.r) atomicReferenceFieldUpdater2.get(this);
                if (rVar2.f2714c >= j4 || !kVar3.i()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, kVar3)) {
                        if (!rVar2.e()) {
                            break loop3;
                        }
                        rVar2.d();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == rVar2);
                if (kVar3.e()) {
                    kVar3.d();
                }
            }
        }
        if (j4 <= j2) {
            return kVar3;
        }
        long j5 = ((long) e.f2410b) * j4;
        do {
            atomicLongFieldUpdater = f2401k;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * ((long) e.f2410b) >= q()) {
            return null;
        }
        kVar3.a();
        return null;
    }

    public final Throwable n() {
        return (Throwable) f2406q.get(this);
    }

    public final Throwable o() {
        Throwable thN = n();
        return thN == null ? new l("Channel was closed") : thN;
    }

    public final Throwable p() {
        Throwable thN = n();
        return thN == null ? new m("Channel was closed") : thN;
    }

    public final long q() {
        return f2400j.get(this) & 1152921504606846975L;
    }

    public final boolean s(long j2, boolean z2) {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2401k;
        if (i2 == 2) {
            h(j2 & 1152921504606846975L);
            if (z2) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2405o;
                    k kVarM = (k) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (q() <= j3) {
                        break;
                    }
                    long j4 = e.f2410b;
                    long j5 = j3 / j4;
                    if (kVarM.f2714c != j5 && (kVarM = m(j5, kVarM)) == null) {
                        if (((k) atomicReferenceFieldUpdater.get(this)).f2714c < j5) {
                            break;
                        }
                    } else {
                        kVarM.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = kVarM.k(i3);
                            if (objK != null && objK != e.f2413e) {
                                if (objK != e.f2412d) {
                                    if (objK != e.f2418j && objK != e.f2420l && objK != e.f2417i && objK != e.f2416h) {
                                        if (objK != e.f2415g) {
                                            if (objK == e.f2414f || j3 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (kVarM.j(objK, i3, e.f2416h)) {
                                l();
                                break;
                            }
                        }
                        f2401k.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(B.j.f("unexpected close status: ", i2).toString());
            }
            k kVarH = h(j2 & 1152921504606846975L);
            C0183q c0183qA = null;
            Object objF = null;
            loop0: do {
                for (int i4 = e.f2410b - 1; -1 < i4; i4--) {
                    long j6 = (kVarH.f2714c * ((long) e.f2410b)) + ((long) i4);
                    while (true) {
                        Object objK2 = kVarH.k(i4);
                        if (objK2 == e.f2417i) {
                            break loop0;
                        }
                        t tVar = e.f2412d;
                        AtomicReferenceArray atomicReferenceArray = kVarH.f2430f;
                        E1.c cVar = this.f2409i;
                        if (objK2 != tVar) {
                            if (objK2 != e.f2413e && objK2 != null) {
                                if (!(objK2 instanceof x0) && !(objK2 instanceof s)) {
                                    t tVar2 = e.f2415g;
                                    if (objK2 == tVar2 || objK2 == e.f2414f) {
                                        break loop0;
                                    }
                                    if (objK2 != tVar2) {
                                        break;
                                    }
                                } else {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    x0 x0Var = objK2 instanceof s ? ((s) objK2).a : (x0) objK2;
                                    if (kVarH.j(objK2, i4, e.f2420l)) {
                                        if (cVar != null) {
                                            c0183qA = R1.a.a(cVar, atomicReferenceArray.get(i4 * 2), c0183qA);
                                        }
                                        objF = R1.a.f(objF, x0Var);
                                        kVarH.m(i4, null);
                                        kVarH.h();
                                        break;
                                    }
                                }
                            } else if (kVarH.j(objK2, i4, e.f2420l)) {
                                kVarH.h();
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (kVarH.j(objK2, i4, e.f2420l)) {
                                if (cVar != null) {
                                    c0183qA = R1.a.a(cVar, atomicReferenceArray.get(i4 * 2), c0183qA);
                                }
                                kVarH.m(i4, null);
                                kVarH.h();
                                break;
                            }
                        }
                    }
                }
                kVarH = (k) ((R1.c) R1.c.f2689b.get(kVarH));
            } while (kVarH != null);
            if (objF != null) {
                if (objF instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objF;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        A((x0) arrayList.get(size), false);
                    }
                } else {
                    A((x0) objF, false);
                }
            }
            if (c0183qA != null) {
                throw c0183qA;
            }
        }
        return true;
    }

    @Override // O1.q
    public final Object t() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2401k;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2400j;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (s(j3, true)) {
            return new h(n());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = j.a;
        if (j2 >= j4) {
            return obj;
        }
        Object obj2 = e.f2419k;
        k kVar = (k) f2405o.get(this);
        while (!s(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = e.f2410b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (kVar.f2714c != j6) {
                k kVarM = m(j6, kVar);
                if (kVarM == null) {
                    continue;
                } else {
                    kVar = kVarM;
                }
            }
            Object objD = D(kVar, i2, andIncrement, obj2);
            if (objD == e.f2421m) {
                x0 x0Var = obj2 instanceof x0 ? (x0) obj2 : null;
                if (x0Var != null) {
                    x0Var.a(kVar, i2);
                }
                F(andIncrement);
                kVar.h();
            } else if (objD == e.f2423o) {
                if (andIncrement < q()) {
                    kVar.a();
                }
            } else {
                if (objD == e.f2422n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                kVar.a();
                obj = objD;
            }
            return obj;
        }
        return new h(n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f2400j.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f2408h + ',');
        sb.append("data=[");
        int i3 = 0;
        List listA0 = p053t1.m.a0(f2405o.get(this), f2404n.get(this), p.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (((k) obj) != e.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((k) next).f2714c;
            do {
                Object next2 = it.next();
                long j3 = ((k) next2).f2714c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j4 = f2401k.get(this);
        long jQ = q();
        loop2: while (true) {
            int i4 = e.f2410b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (kVar.f2714c * ((long) e.f2410b)) + ((long) i5);
                if (j5 >= jQ && j5 >= j4) {
                    break loop2;
                }
                Object objK = kVar.k(i5);
                Object obj2 = kVar.f2430f.get(i5 * 2);
                if (objK instanceof InterfaceC0172f) {
                    string = (j5 >= j4 || j5 < jQ) ? (j5 >= jQ || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof s) {
                    string = "EB(" + objK + ')';
                } else if (F1.j.a(objK, e.f2414f) ? true : F1.j.a(objK, e.f2415g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? true : objK.equals(e.f2413e) ? true : F1.j.a(objK, e.f2417i) ? true : F1.j.a(objK, e.f2416h) ? true : F1.j.a(objK, e.f2419k) ? true : F1.j.a(objK, e.f2418j) ? true : F1.j.a(objK, e.f2420l))) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            kVar = (k) kVar.b();
            if (kVar == null) {
                break;
            }
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(L1.i.c0(sb)) == ',') {
            F1.j.d(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j2 = f2402l.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void w(long j2, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f2714c < j2 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
                    R1.r rVar = (R1.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f2714c >= kVar.f2714c) {
                        return;
                    }
                    if (!kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, kVar)) {
                            if (rVar.e()) {
                                rVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    @Override // O1.r
    public final boolean x(Throwable th) {
        return g(th, false);
    }

    @Override // O1.r
    public Object y(Object obj) {
        k kVar;
        k kVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2400j;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z2 = s(j2, false) ? false : !f(j2 & 1152921504606846975L);
        i iVar = j.a;
        if (z2) {
            return iVar;
        }
        Object obj2 = e.f2418j;
        k kVar3 = (k) f2404n.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zS = s(andIncrement, false);
            int i2 = e.f2410b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (kVar3.f2714c != j5) {
                k kVarB = b(this, j5, kVar3);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zS) {
                    return new h(p());
                }
            } else {
                kVar = kVar3;
            }
            k kVar4 = kVar;
            int iE = e(this, kVar, i3, obj, j3, obj2, zS);
            p050s1.m mVar = p050s1.m.a;
            if (iE == 0) {
                kVar4.a();
            } else if (iE != 1) {
                if (iE == 2) {
                    if (zS) {
                        kVar4.h();
                        return new h(p());
                    }
                    x0 x0Var = obj2 instanceof x0 ? (x0) obj2 : null;
                    if (x0Var != null) {
                        kVar2 = kVar4;
                        x0Var.a(kVar2, i3 + i2);
                    } else {
                        kVar2 = kVar4;
                    }
                    kVar2.h();
                    return iVar;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iE == 4) {
                    if (j3 < f2401k.get(this)) {
                        kVar4.a();
                    }
                    return new h(p());
                }
                if (iE == 5) {
                    kVar4.a();
                }
                kVar3 = kVar4;
            }
            return mVar;
        }
    }

    public final Object z(Object obj, p062w1.d dVar) {
        C0183q c0183qA;
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        E1.c cVar = this.f2409i;
        if (cVar == null || (c0183qA = R1.a.a(cVar, obj, null)) == null) {
            c0173g.d(S0.h.t(p()));
        } else {
            S1.a.o(c0183qA, p());
            c0173g.d(S0.h.t(c0183qA));
        }
        Object objQ = c0173g.q();
        return objQ == p065x1.a.f7495h ? objQ : p050s1.m.a;
    }
}
