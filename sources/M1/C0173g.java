package M1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: M1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0173g extends F implements InterfaceC0172f, p068y1.d, x0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2244m = AtomicIntegerFieldUpdater.newUpdater(C0173g.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2245n = AtomicReferenceFieldUpdater.newUpdater(C0173g.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2246o = AtomicReferenceFieldUpdater.newUpdater(C0173g.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p062w1.d f2247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p062w1.i f2248l;

    public C0173g(int i2, p062w1.d dVar) {
        super(i2);
        this.f2247k = dVar;
        this.f2248l = dVar.v();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0168b.a;
    }

    public static Object F(n0 n0Var, Object obj, int i2, E1.c cVar) {
        if ((obj instanceof C0181o) || !A.o(i2)) {
            return obj;
        }
        if (cVar != null || (n0Var instanceof C0171e)) {
            return new C0180n(obj, n0Var instanceof C0171e ? (C0171e) n0Var : null, cVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void z(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        p062w1.d dVar = this.f2247k;
        Throwable th = null;
        R1.g gVar = dVar instanceof R1.g ? (R1.g) dVar : null;
        if (gVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.g.f2692o;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                R1.t tVar = R1.a.f2686d;
                if (obj != tVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, tVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == tVar);
            }
            if (th == null) {
                return;
            }
            n();
            C(th);
        }
    }

    @Override // M1.InterfaceC0172f
    public final boolean C(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2245n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof n0)) {
                return false;
            }
            C0174h c0174h = new C0174h(this, th, (obj instanceof C0171e) || (obj instanceof R1.r));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0174h)) {
                    n0 n0Var = (n0) obj;
                    if (n0Var instanceof C0171e) {
                        j((C0171e) obj, th);
                    } else if (n0Var instanceof R1.r) {
                        l((R1.r) obj, th);
                    }
                    if (!y()) {
                        n();
                    }
                    o(this.f2210j);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void D(Object obj, E1.c cVar) {
        E(this.f2210j, cVar, obj);
    }

    public final void E(int i2, E1.c cVar, Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2245n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof n0)) {
                if (obj2 instanceof C0174h) {
                    C0174h c0174h = (C0174h) obj2;
                    c0174h.getClass();
                    if (C0174h.f2253c.compareAndSet(c0174h, 0, 1)) {
                        if (cVar != null) {
                            k(cVar, c0174h.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objF = F((n0) obj2, obj, i2, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (!y()) {
                        n();
                    }
                    o(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // M1.x0
    public final void a(R1.r rVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f2244m;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        x(rVar);
    }

    @Override // M1.F
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2245n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof n0) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C0181o) {
                return;
            }
            if (!(obj2 instanceof C0180n)) {
                C0180n c0180n = new C0180n(obj2, (C0171e) null, (E1.c) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0180n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C0180n c0180n2 = (C0180n) obj2;
            if (!(!(c0180n2.f2268e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            C0180n c0180nA = C0180n.a(c0180n2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0180nA)) {
                    C0171e c0171e = c0180n2.f2265b;
                    if (c0171e != null) {
                        j(c0171e, cancellationException);
                    }
                    E1.c cVar = c0180n2.f2266c;
                    if (cVar != null) {
                        k(cVar, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // M1.F
    public final p062w1.d c() {
        return this.f2247k;
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        Throwable thA = p050s1.i.a(obj);
        if (thA != null) {
            obj = new C0181o(thA, false);
        }
        E(this.f2210j, null, obj);
    }

    @Override // M1.F
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // M1.F
    public final Object f(Object obj) {
        return obj instanceof C0180n ? ((C0180n) obj).a : obj;
    }

    @Override // M1.InterfaceC0172f
    public final R1.t h(Object obj, E1.c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2245n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z2 = obj2 instanceof n0;
            R1.t tVar = A.a;
            if (!z2) {
                boolean z3 = obj2 instanceof C0180n;
                return null;
            }
            Object objF = F((n0) obj2, obj, this.f2210j, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (y()) {
                        return tVar;
                    }
                    n();
                    return tVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // M1.F
    public final Object i() {
        return f2245n.get(this);
    }

    public final void j(C0171e c0171e, Throwable th) {
        try {
            c0171e.a(th);
        } catch (Throwable th2) {
            A.k(new C0183q("Exception in invokeOnCancellation handler for " + this, th2), this.f2248l);
        }
    }

    public final void k(E1.c cVar, Throwable th) {
        try {
            cVar.k(th);
        } catch (Throwable th2) {
            A.k(new C0183q("Exception in resume onCancellation handler for " + this, th2), this.f2248l);
        }
    }

    public final void l(R1.r rVar, Throwable th) {
        p062w1.i iVar = this.f2248l;
        int i2 = f2244m.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            rVar.g(i2, iVar);
        } catch (Throwable th2) {
            A.k(new C0183q("Exception in invokeOnCancellation handler for " + this, th2), iVar);
        }
    }

    @Override // M1.InterfaceC0172f
    public final void m(AbstractC0186u abstractC0186u) {
        p050s1.m mVar = p050s1.m.a;
        p062w1.d dVar = this.f2247k;
        R1.g gVar = dVar instanceof R1.g ? (R1.g) dVar : null;
        E((gVar != null ? gVar.f2693k : null) == abstractC0186u ? 4 : this.f2210j, null, mVar);
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2246o;
        H h2 = (H) atomicReferenceFieldUpdater.get(this);
        if (h2 == null) {
            return;
        }
        h2.a();
        atomicReferenceFieldUpdater.set(this, m0.f2264h);
    }

    public final void o(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f2244m;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z2 = i2 == 4;
                p062w1.d dVar = this.f2247k;
                if (z2 || !(dVar instanceof R1.g) || A.o(i2) != A.o(this.f2210j)) {
                    A.r(this, dVar, z2);
                    return;
                }
                AbstractC0186u abstractC0186u = ((R1.g) dVar).f2693k;
                p062w1.i iVarV = ((R1.g) dVar).f2694l.v();
                if (abstractC0186u.h()) {
                    abstractC0186u.d(iVarV, this);
                    return;
                }
                N nA = s0.a();
                if (nA.v()) {
                    nA.m(this);
                    return;
                }
                nA.t(true);
                try {
                    A.r(this, dVar, true);
                    do {
                    } while (nA.x());
                } catch (Throwable th) {
                    try {
                        g(th, null);
                    } finally {
                        nA.k(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public Throwable p(i0 i0Var) {
        return i0Var.i();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zY = y();
        do {
            atomicIntegerFieldUpdater = f2244m;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zY) {
                    B();
                }
                Object obj = f2245n.get(this);
                if (obj instanceof C0181o) {
                    throw ((C0181o) obj).a;
                }
                if (A.o(this.f2210j)) {
                    Y y2 = (Y) this.f2248l.n(C0187v.f2280i);
                    if (y2 != null && !y2.b()) {
                        CancellationException cancellationExceptionI = y2.i();
                        b(obj, cancellationExceptionI);
                        throw cancellationExceptionI;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((H) f2246o.get(this)) == null) {
            t();
        }
        if (zY) {
            B();
        }
        return p065x1.a.f7495h;
    }

    @Override // p068y1.d
    public final p068y1.d r() {
        p062w1.d dVar = this.f2247k;
        if (dVar instanceof p068y1.d) {
            return (p068y1.d) dVar;
        }
        return null;
    }

    public final void s() {
        H hT = t();
        if (hT != null && (!(f2245n.get(this) instanceof n0))) {
            hT.a();
            f2246o.set(this, m0.f2264h);
        }
    }

    public final H t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Y y2 = (Y) this.f2248l.n(C0187v.f2280i);
        if (y2 == null) {
            return null;
        }
        H hL = A.l(y2, true, new C0175i(this), 2);
        do {
            atomicReferenceFieldUpdater = f2246o;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, hL)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return hL;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(A.t(this.f2247k));
        sb.append("){");
        Object obj = f2245n.get(this);
        if (obj instanceof n0) {
            str = "Active";
        } else {
            str = obj instanceof C0174h ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(A.h(this));
        return sb.toString();
    }

    public final void u(E1.c cVar) {
        x(new C0171e(cVar, 0));
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return this.f2248l;
    }

    @Override // M1.InterfaceC0172f
    public final void w(Object obj) {
        o(this.f2210j);
    }

    public final void x(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2245n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C0168b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            if (obj2 instanceof C0171e ? true : obj2 instanceof R1.r) {
                z(obj, obj2);
                throw null;
            }
            if (obj2 instanceof C0181o) {
                C0181o c0181o = (C0181o) obj2;
                c0181o.getClass();
                if (!C0181o.f2269b.compareAndSet(c0181o, 0, 1)) {
                    z(obj, obj2);
                    throw null;
                }
                if (obj2 instanceof C0174h) {
                    if (!(obj2 instanceof C0181o)) {
                        c0181o = null;
                    }
                    Throwable th = c0181o != null ? c0181o.a : null;
                    if (obj instanceof C0171e) {
                        j((C0171e) obj, th);
                        return;
                    } else {
                        l((R1.r) obj, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj2 instanceof C0180n)) {
                if (obj instanceof R1.r) {
                    return;
                }
                C0180n c0180n = new C0180n(obj2, (C0171e) obj, (E1.c) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0180n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C0180n c0180n2 = (C0180n) obj2;
            if (c0180n2.f2265b != null) {
                z(obj, obj2);
                throw null;
            }
            if (obj instanceof R1.r) {
                return;
            }
            C0171e c0171e = (C0171e) obj;
            Throwable th2 = c0180n2.f2268e;
            if (th2 != null) {
                j(c0171e, th2);
                return;
            }
            C0180n c0180nA = C0180n.a(c0180n2, c0171e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0180nA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                }
            }
            return;
        }
    }

    public final boolean y() {
        if (this.f2210j == 2) {
            p062w1.d dVar = this.f2247k;
            F1.j.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (R1.g.f2692o.get((R1.g) dVar) != null) {
                return true;
            }
        }
        return false;
    }
}
