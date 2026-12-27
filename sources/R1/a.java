package R1;

import M1.A;
import M1.AbstractC0186u;
import M1.C0181o;
import M1.C0182p;
import M1.C0183q;
import M1.C0187v;
import M1.InterfaceC0188w;
import M1.N;
import M1.Y;
import M1.r0;
import M1.s0;
import M1.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final t a = new t("NO_DECISION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f2684b = new t("CLOSED", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f2685c = new t("UNDEFINED", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f2686d = new t("REUSABLE_CLAIMED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f2687e = new t("CONDITION_FALSE", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f2688f = new t("NO_THREAD_ELEMENTS", 0);

    public static final C0183q a(E1.c cVar, Object obj, C0183q c0183q) {
        try {
            cVar.k(obj);
        } catch (Throwable th) {
            if (c0183q == null || c0183q.getCause() == th) {
                return new C0183q("Exception in undelivered element handler for " + obj, th);
            }
            S1.a.o(c0183q, th);
        }
        return c0183q;
    }

    public static final Object b(r rVar, long j2, E1.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (rVar.f2714c >= j2 && !rVar.c()) {
                return rVar;
            }
            Object obj = c.a.get(rVar);
            t tVar = f2684b;
            if (obj == tVar) {
                return tVar;
            }
            r rVar2 = (r) ((c) obj);
            if (rVar2 == null) {
                rVar2 = (r) eVar.i(Long.valueOf(rVar.f2714c + 1), rVar);
                do {
                    atomicReferenceFieldUpdater = c.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                        if (rVar.c()) {
                            rVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar2;
        }
    }

    public static final r c(Object obj) {
        if (obj != f2684b) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final void d(Throwable th, p062w1.i iVar) {
        Throwable runtimeException;
        Iterator it = e.a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0188w) it.next()).p(th, iVar);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    S1.a.o(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            S1.a.o(th, new f(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f2684b;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(p062w1.i iVar, Object obj) {
        if (obj == f2688f) {
            return;
        }
        if (!(obj instanceof x)) {
            Object objU = iVar.u(null, v.f2718k);
            F1.j.c(objU, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            B.j.o(objU);
            throw null;
        }
        x xVar = (x) obj;
        r0[] r0VarArr = xVar.f2722b;
        int length = r0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        r0 r0Var = r0VarArr[length];
        F1.j.b(null);
        Object obj2 = xVar.a[length];
        throw null;
    }

    public static final void h(p062w1.d dVar, Object obj, E1.c cVar) {
        Object c0181o;
        if (!(dVar instanceof g)) {
            dVar.d(obj);
            return;
        }
        g gVar = (g) dVar;
        Throwable thA = p050s1.i.a(obj);
        if (thA == null) {
            c0181o = cVar != null ? new C0182p(obj, cVar) : obj;
        } else {
            c0181o = new C0181o(thA, false);
        }
        p062w1.d dVar2 = gVar.f2694l;
        dVar2.v();
        AbstractC0186u abstractC0186u = gVar.f2693k;
        if (abstractC0186u.h()) {
            gVar.f2695m = c0181o;
            gVar.f2210j = 1;
            abstractC0186u.d(dVar2.v(), gVar);
            return;
        }
        N nA = s0.a();
        if (nA.v()) {
            gVar.f2695m = c0181o;
            gVar.f2210j = 1;
            nA.m(gVar);
            return;
        }
        nA.t(true);
        try {
            Y y2 = (Y) dVar2.v().n(C0187v.f2280i);
            if (y2 == null || y2.b()) {
                Object obj2 = gVar.f2696n;
                p062w1.i iVarV = dVar2.v();
                Object objL = l(iVarV, obj2);
                v0 v0VarV = objL != f2688f ? A.v(dVar2, iVarV, objL) : null;
                try {
                    dVar2.d(obj);
                    if (v0VarV == null || v0VarV.k0()) {
                        g(iVarV, objL);
                    }
                } catch (Throwable th) {
                    if (v0VarV == null || v0VarV.k0()) {
                        g(iVarV, objL);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionI = y2.i();
                gVar.b(c0181o, cancellationExceptionI);
                gVar.d(S0.h.t(cancellationExceptionI));
            }
            while (nA.x()) {
            }
        } catch (Throwable th2) {
            try {
                gVar.g(th2, null);
            } finally {
                nA.k(true);
            }
        }
    }

    public static final long i(String str, long j2, long j3, long j4) {
        String property;
        int i2 = u.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        Long lZ = L1.p.Z(property, 10);
        if (lZ == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lZ.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int j(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) i(str, i2, i3, i4);
    }

    public static final Object k(p062w1.i iVar) {
        Object objU = iVar.u(0, v.f2717j);
        F1.j.b(objU);
        return objU;
    }

    public static final Object l(p062w1.i iVar, Object obj) {
        if (obj == null) {
            obj = k(iVar);
        }
        if (obj == 0) {
            return f2688f;
        }
        if (obj instanceof Integer) {
            return iVar.u(new x(((Number) obj).intValue(), iVar), v.f2719l);
        }
        B.j.o(obj);
        throw null;
    }
}
