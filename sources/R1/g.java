package R1;

import M1.A;
import M1.AbstractC0186u;
import M1.C0181o;
import M1.C0182p;
import M1.F;
import M1.N;
import M1.s0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g extends F implements p068y1.d, p062w1.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2692o = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC0186u f2693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p062w1.d f2694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f2695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f2696n;

    public g(AbstractC0186u abstractC0186u, p068y1.c cVar) {
        super(-1);
        this.f2693k = abstractC0186u;
        this.f2694l = cVar;
        this.f2695m = a.f2685c;
        this.f2696n = a.k(cVar.v());
    }

    @Override // M1.F
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0182p) {
            ((C0182p) obj).f2270b.k(cancellationException);
        }
    }

    @Override // M1.F
    public final p062w1.d c() {
        return this;
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        p062w1.d dVar = this.f2694l;
        p062w1.i iVarV = dVar.v();
        Throwable thA = p050s1.i.a(obj);
        Object c0181o = thA == null ? obj : new C0181o(thA, false);
        AbstractC0186u abstractC0186u = this.f2693k;
        if (abstractC0186u.h()) {
            this.f2695m = c0181o;
            this.f2210j = 0;
            abstractC0186u.d(iVarV, this);
            return;
        }
        N nA = s0.a();
        if (nA.v()) {
            this.f2695m = c0181o;
            this.f2210j = 0;
            nA.m(this);
            return;
        }
        nA.t(true);
        try {
            p062w1.i iVarV2 = dVar.v();
            Object objL = a.l(iVarV2, this.f2696n);
            try {
                dVar.d(obj);
                a.g(iVarV2, objL);
                while (nA.x()) {
                }
            } catch (Throwable th) {
                a.g(iVarV2, objL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                nA.k(true);
            }
        }
    }

    @Override // M1.F
    public final Object i() {
        Object obj = this.f2695m;
        this.f2695m = a.f2685c;
        return obj;
    }

    @Override // p068y1.d
    public final p068y1.d r() {
        p062w1.d dVar = this.f2694l;
        if (dVar instanceof p068y1.d) {
            return (p068y1.d) dVar;
        }
        return null;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f2693k + ", " + A.t(this.f2694l) + ']';
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return this.f2694l.v();
    }
}
