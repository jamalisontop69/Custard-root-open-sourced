package U1;

import A.I;
import M1.C0173g;
import M1.InterfaceC0172f;
import R1.r;
import R1.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3007c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3008d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3009e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3010f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3011g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f3012b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i2) {
        if (i2 < 0 || i2 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = 1 - i2;
        this.f3012b = new I(this, 11);
    }

    public final void a(c cVar) {
        Object objB;
        m mVar;
        C0173g c0173g;
        f fVar;
        long j2;
        while (true) {
            int andDecrement = f3011g.getAndDecrement(this);
            if (andDecrement <= this.a) {
                m mVar2 = m.a;
                C0173g c0173g2 = cVar.f3003h;
                d dVar = cVar.f3005j;
                Object obj = cVar.f3004i;
                if (andDecrement > 0) {
                    d.f3006h.set(dVar, obj);
                    c0173g2.D(mVar2, new b(dVar, cVar, 0));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3009e;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f3010f.getAndIncrement(this);
                f fVar2 = f.p;
                long j3 = andIncrement / ((long) i.f3017f);
                while (true) {
                    objB = R1.a.b(jVar, j3, fVar2);
                    if (R1.a.e(objB)) {
                        mVar = mVar2;
                        c0173g = c0173g2;
                        break;
                    }
                    r rVarC = R1.a.c(objB);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
                        fVar = fVar2;
                        j2 = j3;
                        mVar = mVar2;
                        c0173g = c0173g2;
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
                        mVar2 = mVar;
                        fVar2 = fVar;
                        j3 = j2;
                        c0173g2 = c0173g;
                    }
                    mVar2 = mVar;
                    fVar2 = fVar;
                    j3 = j2;
                    c0173g2 = c0173g;
                }
                j jVar2 = (j) R1.a.c(objB);
                int i2 = (int) (andIncrement % ((long) i.f3017f));
                AtomicReferenceArray atomicReferenceArray = jVar2.f3018e;
                do {
                    if (atomicReferenceArray.compareAndSet(i2, null, cVar)) {
                        cVar.a(jVar2, i2);
                        return;
                    }
                } while (atomicReferenceArray.get(i2) == null);
                t tVar = i.f3013b;
                t tVar2 = i.f3014c;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i2, tVar, tVar2)) {
                        d.f3006h.set(dVar, obj);
                        c0173g.D(mVar, new b(dVar, cVar, 0));
                        return;
                    } else {
                        C0173g c0173g3 = c0173g;
                        if (atomicReferenceArray.get(i2) != tVar) {
                            break;
                        } else {
                            c0173g = c0173g3;
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        int i2;
        Object objB;
        boolean z2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3011g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.a;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i3).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3007c;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f3008d.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) i.f3017f);
            g gVar = g.p;
            while (true) {
                objB = R1.a.b(jVar, j2, gVar);
                if (!R1.a.e(objB)) {
                    r rVarC = R1.a.c(objB);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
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
            j jVar2 = (j) R1.a.c(objB);
            jVar2.a();
            z2 = false;
            if (jVar2.f2714c <= j2) {
                int i4 = (int) (andIncrement2 % ((long) i.f3017f));
                t tVar = i.f3013b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f3018e;
                Object andSet = atomicReferenceArray.getAndSet(i4, tVar);
                if (andSet == null) {
                    int i5 = i.a;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            t tVar2 = i.f3013b;
                            t tVar3 = i.f3015d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i4, tVar2, tVar3)) {
                                    z2 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i4) == tVar2);
                            z2 = !z2;
                            break;
                        }
                        if (atomicReferenceArray.get(i4) == i.f3014c) {
                            z2 = true;
                            break;
                        }
                        i6++;
                    }
                } else if (andSet != i.f3016e) {
                    if (!(andSet instanceof InterfaceC0172f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0172f interfaceC0172f = (InterfaceC0172f) andSet;
                    t tVarH = interfaceC0172f.h(m.a, this.f3012b);
                    if (tVarH != null) {
                        interfaceC0172f.w(tVarH);
                        z2 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z2);
    }
}
