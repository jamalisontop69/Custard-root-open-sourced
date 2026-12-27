package M1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public static final R1.t a = new R1.t("RESUME_TOKEN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R1.t f2198b = new R1.t("REMOVED_TASK", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R1.t f2199c = new R1.t("CLOSED_EMPTY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R1.t f2200d = new R1.t("COMPLETING_ALREADY", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final R1.t f2201e = new R1.t("COMPLETING_WAITING_CHILDREN", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final R1.t f2202f = new R1.t("COMPLETING_RETRY", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final R1.t f2203g = new R1.t("TOO_LATE_TO_CANCEL", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final R1.t f2204h = new R1.t("SEALED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I f2205i = new I(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final I f2206j = new I(true);

    public static final R1.d a(p062w1.i iVar) {
        if (iVar.n(C0187v.f2280i) == null) {
            iVar = iVar.j(new b0(null));
        }
        return new R1.d(iVar);
    }

    public static final void b(InterfaceC0190y interfaceC0190y, CancellationException cancellationException) {
        Y y2 = (Y) interfaceC0190y.z().n(C0187v.f2280i);
        if (y2 != null) {
            y2.a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC0190y).toString());
        }
    }

    public static final Object c(Y y2, p062w1.d dVar) {
        y2.a(null);
        Object objL = y2.l(dVar);
        return objL == p065x1.a.f7495h ? objL : p050s1.m.a;
    }

    public static final Object d(E1.e eVar, p062w1.d dVar) {
        R1.q qVar = new R1.q(dVar, dVar.v());
        return S1.b.W(qVar, qVar, eVar);
    }

    public static final Object e(long j2, p062w1.d dVar) {
        p050s1.m mVar = p050s1.m.a;
        if (j2 <= 0) {
            return mVar;
        }
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        if (j2 < Long.MAX_VALUE) {
            p062w1.g gVarN = c0173g.f2248l.n(p062w1.e.f7485h);
            D d2 = gVarN instanceof D ? (D) gVarN : null;
            if (d2 == null) {
                d2 = C.a;
            }
            d2.c(j2, c0173g);
        }
        Object objQ = c0173g.q();
        return objQ == p065x1.a.f7495h ? objQ : mVar;
    }

    public static final void f(p062w1.i iVar) {
        Y y2 = (Y) iVar.n(C0187v.f2280i);
        if (y2 != null && !y2.b()) {
            throw y2.i();
        }
    }

    public static final p062w1.i g(p062w1.i iVar, p062w1.i iVar2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        r rVar = r.f2272k;
        boolean zBooleanValue = ((Boolean) iVar.u(bool, rVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.u(bool, rVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.j(iVar2);
        }
        p062w1.j jVar = p062w1.j.f7487h;
        p062w1.i iVar3 = (p062w1.i) iVar.u(jVar, new r(2, 2));
        Object objU = iVar2;
        if (zBooleanValue2) {
            objU = iVar2.u(jVar, r.f2271j);
        }
        return iVar3.j((p062w1.i) objU);
    }

    public static final String h(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final Y i(p062w1.i iVar) {
        Y y2 = (Y) iVar.n(C0187v.f2280i);
        if (y2 != null) {
            return y2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final C0173g j(p062w1.d dVar) {
        C0173g c0173g;
        C0173g c0173g2;
        if (!(dVar instanceof R1.g)) {
            return new C0173g(1, dVar);
        }
        R1.g gVar = (R1.g) dVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.g.f2692o;
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            R1.t tVar = R1.a.f2686d;
            c0173g = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, tVar);
                c0173g2 = null;
                break;
            }
            if (obj instanceof C0173g) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, tVar)) {
                        c0173g2 = (C0173g) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == obj);
            } else if (obj != tVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0173g2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0173g.f2245n;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0173g2);
            if (!(obj2 instanceof C0180n) || ((C0180n) obj2).f2267d == null) {
                C0173g.f2244m.set(c0173g2, 536870911);
                atomicReferenceFieldUpdater2.set(c0173g2, C0168b.a);
                c0173g = c0173g2;
            } else {
                c0173g2.n();
            }
            if (c0173g != null) {
                return c0173g;
            }
        }
        return new C0173g(2, dVar);
    }

    public static final void k(Throwable th, p062w1.i iVar) {
        try {
            InterfaceC0188w interfaceC0188w = (InterfaceC0188w) iVar.n(C0187v.f2279h);
            if (interfaceC0188w != null) {
                interfaceC0188w.p(th, iVar);
            } else {
                R1.a.d(th, iVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                S1.a.o(runtimeException, th);
                th = runtimeException;
            }
            R1.a.d(th, iVar);
        }
    }

    public static H l(Y y2, boolean z2, d0 d0Var, int i2) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 2) != 0;
        if (y2 instanceof i0) {
            return ((i0) y2).V(z2, z3, d0Var);
        }
        return y2.f(z2, z3, new c0(1, d0Var, V.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0));
    }

    public static final boolean m(InterfaceC0190y interfaceC0190y) {
        Y y2 = (Y) interfaceC0190y.z().n(C0187v.f2280i);
        if (y2 != null) {
            return y2.b();
        }
        return true;
    }

    public static final boolean n(p062w1.i iVar) {
        Y y2 = (Y) iVar.n(C0187v.f2280i);
        if (y2 != null) {
            return y2.b();
        }
        return true;
    }

    public static final boolean o(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static p0 p(InterfaceC0190y interfaceC0190y, p062w1.i iVar, EnumC0191z enumC0191z, E1.e eVar, int i2) {
        if ((i2 & 1) != 0) {
            iVar = p062w1.j.f7487h;
        }
        if ((i2 & 2) != 0) {
            enumC0191z = EnumC0191z.f2285h;
        }
        p062w1.i iVarG = g(interfaceC0190y.z(), iVar, true);
        T1.e eVar2 = G.a;
        if (iVarG != eVar2 && iVarG.n(p062w1.e.f7485h) == null) {
            iVarG = iVarG.j(eVar2);
        }
        enumC0191z.getClass();
        p0 j0Var = enumC0191z == EnumC0191z.f2286i ? new j0(iVarG, eVar) : new p0(iVarG, true);
        j0Var.j0(enumC0191z, j0Var, eVar);
        return j0Var;
    }

    public static final Object q(Object obj) {
        return obj instanceof C0181o ? S0.h.t(((C0181o) obj).a) : obj;
    }

    public static final void r(F f2, p062w1.d dVar, boolean z2) {
        Object objI = f2.i();
        Throwable thE = f2.e(objI);
        Object objT = thE != null ? S0.h.t(thE) : f2.f(objI);
        if (!z2) {
            dVar.d(objT);
            return;
        }
        F1.j.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        R1.g gVar = (R1.g) dVar;
        p062w1.d dVar2 = gVar.f2694l;
        p062w1.i iVarV = dVar2.v();
        Object objL = R1.a.l(iVarV, gVar.f2696n);
        v0 v0VarV = objL != R1.a.f2688f ? v(dVar2, iVarV, objL) : null;
        try {
            dVar2.d(objT);
        } finally {
            if (v0VarV == null || v0VarV.k0()) {
                R1.a.g(iVarV, objL);
            }
        }
    }

    public static final Object s(p062w1.i iVar, E1.e eVar) throws Throwable {
        N nA;
        p062w1.i iVarG;
        Thread threadCurrentThread = Thread.currentThread();
        p062w1.h hVar = p062w1.e.f7485h;
        p062w1.f fVar = (p062w1.f) iVar.n(hVar);
        p062w1.j jVar = p062w1.j.f7487h;
        if (fVar == null) {
            nA = s0.a();
            iVarG = g(jVar, iVar.j(nA), true);
            T1.e eVar2 = G.a;
            if (iVarG != eVar2 && iVarG.n(hVar) == null) {
                iVarG = iVarG.j(eVar2);
            }
        } else {
            if (fVar instanceof N) {
            }
            nA = (N) s0.a.get();
            iVarG = g(jVar, iVar, true);
            T1.e eVar3 = G.a;
            if (iVarG != eVar3 && iVarG.n(hVar) == null) {
                iVarG = iVarG.j(eVar3);
            }
        }
        C0169c c0169c = new C0169c(iVarG, threadCurrentThread, nA);
        c0169c.j0(EnumC0191z.f2285h, c0169c, eVar);
        N n2 = c0169c.f2236l;
        if (n2 != null) {
            int i2 = N.f2220m;
            n2.t(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jW = n2 != null ? n2.w() : Long.MAX_VALUE;
                if (!(c0169c.R() instanceof S)) {
                    if (n2 != null) {
                        int i3 = N.f2220m;
                        n2.k(false);
                    }
                    Object objU = u(c0169c.R());
                    C0181o c0181o = objU instanceof C0181o ? (C0181o) objU : null;
                    if (c0181o == null) {
                        return objU;
                    }
                    throw c0181o.a;
                }
                LockSupport.parkNanos(c0169c, jW);
            } catch (Throwable th) {
                if (n2 != null) {
                    int i4 = N.f2220m;
                    n2.k(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0169c.F(interruptedException);
        throw interruptedException;
    }

    public static final String t(p062w1.d dVar) {
        Object objT;
        if (dVar instanceof R1.g) {
            return dVar.toString();
        }
        try {
            objT = dVar + '@' + h(dVar);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (p050s1.i.a(objT) != null) {
            objT = dVar.getClass().getName() + '@' + h(dVar);
        }
        return (String) objT;
    }

    public static final Object u(Object obj) {
        S s2;
        T t2 = obj instanceof T ? (T) obj : null;
        return (t2 == null || (s2 = t2.a) == null) ? obj : s2;
    }

    public static final v0 v(p062w1.d dVar, p062w1.i iVar, Object obj) {
        v0 v0Var = null;
        if (!(dVar instanceof p068y1.d)) {
            return null;
        }
        if (iVar.n(w0.f2282h) != null) {
            p068y1.d dVarR = (p068y1.d) dVar;
            while (!(dVarR instanceof E) && (dVarR = dVarR.r()) != null) {
                if (dVarR instanceof v0) {
                    v0Var = (v0) dVarR;
                    break;
                }
            }
            if (v0Var != null) {
                v0Var.l0(iVar, obj);
            }
        }
        return v0Var;
    }

    public static final Object w(p062w1.i iVar, E1.e eVar, p062w1.d dVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        p062w1.i iVarV = dVar.v();
        p062w1.i iVarJ = !((Boolean) iVar.u(Boolean.FALSE, r.f2272k)).booleanValue() ? iVarV.j(iVar) : g(iVarV, iVar, false);
        f(iVarJ);
        if (iVarJ == iVarV) {
            R1.q qVar = new R1.q(dVar, iVarJ);
            return S1.b.W(qVar, qVar, eVar);
        }
        p062w1.e eVar2 = p062w1.e.f7485h;
        if (F1.j.a(iVarJ.n(eVar2), iVarV.n(eVar2))) {
            v0 v0Var = new v0(dVar, iVarJ);
            p062w1.i iVar2 = v0Var.f2233j;
            Object objL = R1.a.l(iVar2, null);
            try {
                return S1.b.W(v0Var, v0Var, eVar);
            } finally {
                R1.a.g(iVar2, objL);
            }
        }
        E e2 = new E(dVar, iVarJ);
        S1.a.T(eVar, e2, e2);
        do {
            atomicIntegerFieldUpdater = E.f2209l;
            int i2 = atomicIntegerFieldUpdater.get(e2);
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object objU = u(e2.R());
                if (objU instanceof C0181o) {
                    throw ((C0181o) objU).a;
                }
                return objU;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(e2, 0, 1));
        return p065x1.a.f7495h;
    }
}
