package M1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: M1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0175i extends a0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0173g f2258l;

    public C0175i(C0173g c0173g) {
        this.f2258l = c0173g;
    }

    @Override // M1.V
    public final void e(Throwable th) {
        i0 i0VarK = k();
        C0173g c0173g = this.f2258l;
        Throwable thP = c0173g.p(i0VarK);
        if (c0173g.y()) {
            p062w1.d dVar = c0173g.f2247k;
            F1.j.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            R1.g gVar = (R1.g) dVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.g.f2692o;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                R1.t tVar = R1.a.f2686d;
                if (F1.j.a(obj, tVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, tVar, thP)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != tVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(gVar) == obj);
                }
            }
        }
        c0173g.C(thP);
        if (c0173g.y()) {
            return;
        }
        c0173g.n();
    }
}
