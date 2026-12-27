package M1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class i0 implements Y, InterfaceC0178l, o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2259h = AtomicReferenceFieldUpdater.newUpdater(i0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2260i = AtomicReferenceFieldUpdater.newUpdater(i0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public i0(boolean z2) {
        this._state$volatile = z2 ? A.f2206j : A.f2205i;
    }

    public static C0177k Z(R1.i iVar) {
        while (iVar.j()) {
            R1.i iVarF = iVar.f();
            if (iVarF == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.i.f2704i;
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                while (true) {
                    iVar = (R1.i) obj;
                    if (!iVar.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVar);
                }
            } else {
                iVar = iVarF;
            }
        }
        while (true) {
            iVar = iVar.i();
            if (!iVar.j()) {
                if (iVar instanceof C0177k) {
                    return (C0177k) iVar;
                }
                if (iVar instanceof k0) {
                    return null;
                }
            }
        }
    }

    public static String f0(Object obj) {
        if (!(obj instanceof g0)) {
            if (obj instanceof S) {
                return ((S) obj).b() ? "Active" : "New";
            }
            return obj instanceof C0181o ? "Cancelled" : "Completed";
        }
        g0 g0Var = (g0) obj;
        if (g0Var.e()) {
            return "Cancelling";
        }
        return g0Var.f() ? "Completing" : "Active";
    }

    public final boolean B(S s2, k0 k0Var, d0 d0Var) {
        char c2;
        h0 h0Var = new h0(d0Var, this, s2);
        do {
            R1.i iVarF = k0Var.f();
            if (iVarF == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.i.f2704i;
                Object obj = atomicReferenceFieldUpdater.get(k0Var);
                while (true) {
                    iVarF = (R1.i) obj;
                    if (!iVarF.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVarF);
                }
            }
            R1.i.f2704i.set(d0Var, iVarF);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R1.i.f2703h;
            atomicReferenceFieldUpdater2.set(d0Var, k0Var);
            h0Var.f2255c = k0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(iVarF, k0Var, h0Var)) {
                    if (h0Var.a(iVarF) != null) {
                        c2 = 2;
                        break;
                    }
                    c2 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(iVarF) != k0Var) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void D(Object obj) {
    }

    public void E(Object obj) {
        D(obj);
    }

    public final boolean F(Object obj) {
        R1.t tVar;
        Object objG0 = A.f2200d;
        if (P()) {
            do {
                Object objR = R();
                if (!(objR instanceof S) || ((objR instanceof g0) && ((g0) objR).f())) {
                    objG0 = A.f2200d;
                    break;
                }
                objG0 = g0(objR, new C0181o(L(obj), false));
            } while (objG0 == A.f2202f);
            if (objG0 == A.f2201e) {
                return true;
            }
        }
        if (objG0 == A.f2200d) {
            Throwable thL = null;
            loop1: while (true) {
                Object objR2 = R();
                if (objR2 instanceof g0) {
                    synchronized (objR2) {
                        try {
                            g0 g0Var = (g0) objR2;
                            g0Var.getClass();
                            if (g0.f2251k.get(g0Var) == A.f2204h) {
                                tVar = A.f2203g;
                            } else {
                                boolean zE = ((g0) objR2).e();
                                if (thL == null) {
                                    thL = L(obj);
                                }
                                ((g0) objR2).a(thL);
                                Throwable thD = zE ^ true ? ((g0) objR2).d() : null;
                                if (thD != null) {
                                    a0(((g0) objR2).f2252h, thD);
                                }
                                tVar = A.f2200d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objR2 instanceof S) {
                    if (thL == null) {
                        thL = L(obj);
                    }
                    S s2 = (S) objR2;
                    if (s2.b()) {
                        k0 k0VarQ = Q(s2);
                        if (k0VarQ == null) {
                            continue;
                        } else {
                            g0 g0Var2 = new g0(k0VarQ, thL);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2259h;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, s2, g0Var2)) {
                                    a0(k0VarQ, thL);
                                    tVar = A.f2200d;
                                } else if (atomicReferenceFieldUpdater.get(this) != s2) {
                                }
                            }
                        }
                    } else {
                        Object objG1 = g0(objR2, new C0181o(thL, false));
                        if (objG1 == A.f2200d) {
                            throw new IllegalStateException(("Cannot happen in " + objR2).toString());
                        }
                        if (objG1 != A.f2202f) {
                            objG0 = objG1;
                            break;
                        }
                    }
                } else {
                    tVar = A.f2203g;
                }
                objG0 = tVar;
                break;
            }
        }
        if (objG0 != A.f2200d && objG0 != A.f2201e) {
            if (objG0 == A.f2203g) {
                return false;
            }
            D(objG0);
        }
        return true;
    }

    public void G(CancellationException cancellationException) {
        F(cancellationException);
    }

    public final boolean H(Throwable th) {
        if (W()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0176j interfaceC0176j = (InterfaceC0176j) f2260i.get(this);
        if (interfaceC0176j == null || interfaceC0176j == m0.f2264h) {
            return z2;
        }
        return interfaceC0176j.d(th) || z2;
    }

    public String I() {
        return "Job was cancelled";
    }

    public boolean J(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return F(th) && O();
    }

    public final void K(S s2, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2260i;
        InterfaceC0176j interfaceC0176j = (InterfaceC0176j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0176j != null) {
            interfaceC0176j.a();
            atomicReferenceFieldUpdater.set(this, m0.f2264h);
        }
        C0183q c0183q = null;
        C0181o c0181o = obj instanceof C0181o ? (C0181o) obj : null;
        Throwable th = c0181o != null ? c0181o.a : null;
        if (s2 instanceof d0) {
            try {
                ((d0) s2).e(th);
                return;
            } catch (Throwable th2) {
                T(new C0183q("Exception in completion handler " + s2 + " for " + this, th2));
                return;
            }
        }
        k0 k0VarC = s2.c();
        if (k0VarC != null) {
            Object objH = k0VarC.h();
            F1.j.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (R1.i iVarI = (R1.i) objH; !iVarI.equals(k0VarC); iVarI = iVarI.i()) {
                if (iVarI instanceof d0) {
                    d0 d0Var = (d0) iVarI;
                    try {
                        d0Var.e(th);
                    } catch (Throwable th3) {
                        if (c0183q != null) {
                            S1.a.o(c0183q, th3);
                        } else {
                            c0183q = new C0183q("Exception in completion handler " + d0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0183q != null) {
                T(c0183q);
            }
        }
    }

    public final Throwable L(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        i0 i0Var = (i0) ((o0) obj);
        Object objR = i0Var.R();
        if (objR instanceof g0) {
            thD = ((g0) objR).d();
        } else if (objR instanceof C0181o) {
            thD = ((C0181o) objR).a;
        } else {
            if (objR instanceof S) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objR).toString());
            }
            thD = null;
        }
        CancellationException z2 = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (z2 == null) {
            z2 = new Z("Parent job is ".concat(f0(objR)), thD, i0Var);
        }
        return z2;
    }

    public final Object M(g0 g0Var, Object obj) {
        Throwable thN;
        C0181o c0181o = obj instanceof C0181o ? (C0181o) obj : null;
        Throwable th = c0181o != null ? c0181o.a : null;
        synchronized (g0Var) {
            g0Var.e();
            ArrayList<Throwable> arrayListG = g0Var.g(th);
            thN = N(g0Var, arrayListG);
            if (thN != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != thN && th2 != thN && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        S1.a.o(thN, th2);
                    }
                }
            }
        }
        if (thN != null && thN != th) {
            obj = new C0181o(thN, false);
        }
        if (thN != null && (H(thN) || S(thN))) {
            F1.j.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0181o.f2269b.compareAndSet((C0181o) obj, 0, 1);
        }
        b0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2259h;
        Object t2 = obj instanceof S ? new T((S) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, g0Var, t2) && atomicReferenceFieldUpdater.get(this) == g0Var) {
        }
        K(g0Var, obj);
        return obj;
    }

    public final Throwable N(g0 g0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (g0Var.e()) {
                return new Z(I(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof t0) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof t0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean O() {
        return true;
    }

    public boolean P() {
        return this instanceof C0179m;
    }

    public final k0 Q(S s2) {
        k0 k0VarC = s2.c();
        if (k0VarC != null) {
            return k0VarC;
        }
        if (s2 instanceof I) {
            return new k0();
        }
        if (s2 instanceof d0) {
            d0((d0) s2);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + s2).toString());
    }

    public final Object R() {
        while (true) {
            Object obj = f2259h.get(this);
            if (!(obj instanceof R1.n)) {
                return obj;
            }
            ((R1.n) obj).a(this);
        }
    }

    public boolean S(Throwable th) {
        return false;
    }

    public void T(C0183q c0183q) {
        throw c0183q;
    }

    public final void U(Y y2) {
        m0 m0Var = m0.f2264h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2260i;
        if (y2 == null) {
            atomicReferenceFieldUpdater.set(this, m0Var);
            return;
        }
        y2.o();
        InterfaceC0176j interfaceC0176jG = y2.g(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0176jG);
        if (!(R() instanceof S)) {
            interfaceC0176jG.a();
            atomicReferenceFieldUpdater.set(this, m0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c7 A[SYNTHETIC] */
    public final H V(boolean z2, boolean z3, V v2) {
        d0 x2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thD;
        if (z2) {
            x2 = v2 instanceof a0 ? (a0) v2 : null;
            if (x2 == null) {
                x2 = new W(v2);
            }
        } else {
            x2 = v2 instanceof d0 ? (d0) v2 : null;
            if (x2 == null) {
                x2 = new X(v2, 0);
            }
        }
        x2.f2238k = this;
        while (true) {
            Object objR = R();
            if (objR instanceof I) {
                I i2 = (I) objR;
                if (i2.f2212h) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2259h;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objR, x2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objR) {
                        }
                    }
                    return x2;
                }
                k0 k0Var = new k0();
                S q2 = i2.f2212h ? k0Var : new Q(k0Var);
                do {
                    atomicReferenceFieldUpdater = f2259h;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, i2, q2)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == i2);
            } else {
                if (!(objR instanceof S)) {
                    if (z3) {
                        C0181o c0181o = objR instanceof C0181o ? (C0181o) objR : null;
                        v2.e(c0181o != null ? c0181o.a : null);
                    }
                    return m0.f2264h;
                }
                k0 k0VarC = ((S) objR).c();
                if (k0VarC == null) {
                    F1.j.c(objR, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    d0((d0) objR);
                } else {
                    H h2 = m0.f2264h;
                    if (z2 && (objR instanceof g0)) {
                        synchronized (objR) {
                            try {
                                thD = ((g0) objR).d();
                                if (thD == null || ((v2 instanceof C0177k) && !((g0) objR).f())) {
                                    if (B((S) objR, k0VarC, x2)) {
                                        if (thD == null) {
                                            return x2;
                                        }
                                        h2 = x2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thD != null) {
                            if (z3) {
                                v2.e(thD);
                            }
                            return h2;
                        }
                        if (B((S) objR, k0VarC, x2)) {
                            return x2;
                        }
                    } else {
                        thD = null;
                        if (thD != null) {
                            if (z3) {
                                v2.e(thD);
                            }
                            return h2;
                        }
                        if (B((S) objR, k0VarC, x2)) {
                            return x2;
                        }
                    }
                }
            }
        }
    }

    public boolean W() {
        return this instanceof C0169c;
    }

    public final Object X(Object obj) {
        Object objG0;
        do {
            objG0 = g0(R(), obj);
            if (objG0 == A.f2200d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0181o c0181o = obj instanceof C0181o ? (C0181o) obj : null;
                throw new IllegalStateException(str, c0181o != null ? c0181o.a : null);
            }
        } while (objG0 == A.f2202f);
        return objG0;
    }

    public String Y() {
        return getClass().getSimpleName();
    }

    @Override // M1.Y
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new Z(I(), null, this);
        }
        G(cancellationException);
    }

    public final void a0(k0 k0Var, Throwable th) {
        Object objH = k0Var.h();
        F1.j.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0183q c0183q = null;
        for (R1.i iVarI = (R1.i) objH; !iVarI.equals(k0Var); iVarI = iVarI.i()) {
            if (iVarI instanceof a0) {
                d0 d0Var = (d0) iVarI;
                try {
                    d0Var.e(th);
                } catch (Throwable th2) {
                    if (c0183q != null) {
                        S1.a.o(c0183q, th2);
                    } else {
                        c0183q = new C0183q("Exception in completion handler " + d0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (c0183q != null) {
            T(c0183q);
        }
        H(th);
    }

    @Override // M1.Y
    public boolean b() {
        Object objR = R();
        return (objR instanceof S) && ((S) objR).b();
    }

    public void b0(Object obj) {
    }

    public void c0() {
    }

    public final void d0(d0 d0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        k0 k0Var = new k0();
        d0Var.getClass();
        R1.i.f2704i.set(k0Var, d0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R1.i.f2703h;
        atomicReferenceFieldUpdater2.set(k0Var, d0Var);
        loop0: while (d0Var.h() == d0Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(d0Var, d0Var, k0Var)) {
                    k0Var.g(d0Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(d0Var) == d0Var);
        }
        R1.i iVarI = d0Var.i();
        do {
            atomicReferenceFieldUpdater = f2259h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, d0Var, iVarI)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == d0Var);
    }

    public final int e0(Object obj) {
        boolean z2 = obj instanceof I;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2259h;
        if (z2) {
            if (((I) obj).f2212h) {
                return 0;
            }
            I i2 = A.f2206j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, i2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            c0();
            return 1;
        }
        if (!(obj instanceof Q)) {
            return 0;
        }
        k0 k0Var = ((Q) obj).f2225h;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, k0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        c0();
        return 1;
    }

    @Override // M1.Y
    public final H f(boolean z2, boolean z3, c0 c0Var) {
        return V(z2, z3, new U(c0Var));
    }

    @Override // M1.Y
    public final InterfaceC0176j g(i0 i0Var) {
        return (InterfaceC0176j) A.l(this, true, new C0177k(i0Var), 2);
    }

    public final Object g0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof S)) {
            return A.f2200d;
        }
        if (((obj instanceof I) || (obj instanceof d0)) && !(obj instanceof C0177k) && !(obj2 instanceof C0181o)) {
            S s2 = (S) obj;
            Object t2 = obj2 instanceof S ? new T((S) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f2259h;
                if (atomicReferenceFieldUpdater.compareAndSet(this, s2, t2)) {
                    b0(obj2);
                    K(s2, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == s2);
            return A.f2202f;
        }
        S s3 = (S) obj;
        k0 k0VarQ = Q(s3);
        if (k0VarQ == null) {
            return A.f2202f;
        }
        C0177k c0177kZ = null;
        g0 g0Var = s3 instanceof g0 ? (g0) s3 : null;
        if (g0Var == null) {
            g0Var = new g0(k0VarQ, null);
        }
        synchronized (g0Var) {
            try {
                if (g0Var.f()) {
                    return A.f2200d;
                }
                g0.f2249i.set(g0Var, 1);
                if (g0Var != s3) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2259h;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, s3, g0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != s3) {
                            return A.f2202f;
                        }
                    }
                }
                boolean zE = g0Var.e();
                C0181o c0181o = obj2 instanceof C0181o ? (C0181o) obj2 : null;
                if (c0181o != null) {
                    g0Var.a(c0181o.a);
                }
                Throwable thD = g0Var.d();
                if (!(!zE)) {
                    thD = null;
                }
                if (thD != null) {
                    a0(k0VarQ, thD);
                }
                C0177k c0177k = s3 instanceof C0177k ? (C0177k) s3 : null;
                if (c0177k == null) {
                    k0 k0VarC = s3.c();
                    if (k0VarC != null) {
                        c0177kZ = Z(k0VarC);
                    }
                } else {
                    c0177kZ = c0177k;
                }
                if (c0177kZ != null) {
                    while (A.l(c0177kZ.f2262l, false, new f0(this, g0Var, c0177kZ, obj2), 1) == m0.f2264h) {
                        c0177kZ = Z(c0177kZ);
                        if (c0177kZ == null) {
                        }
                    }
                    return A.f2201e;
                }
                return M(g0Var, obj2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p062w1.g
    public final p062w1.h getKey() {
        return C0187v.f2280i;
    }

    @Override // M1.Y
    public final Y getParent() {
        InterfaceC0176j interfaceC0176j = (InterfaceC0176j) f2260i.get(this);
        if (interfaceC0176j != null) {
            return interfaceC0176j.getParent();
        }
        return null;
    }

    @Override // M1.Y
    public final CancellationException i() {
        CancellationException cancellationException;
        Object objR = R();
        if (!(objR instanceof g0)) {
            if (objR instanceof S) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objR instanceof C0181o)) {
                return new Z(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0181o) objR).a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new Z(I(), th, this) : cancellationException;
        }
        Throwable thD = ((g0) objR).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = I();
        }
        return new Z(strConcat, thD, this);
    }

    @Override // p062w1.i
    public final p062w1.i j(p062w1.i iVar) {
        return p058v0.a.d(this, iVar);
    }

    @Override // M1.Y
    public final Object l(p062w1.d dVar) {
        Object objR;
        p050s1.m mVar;
        do {
            objR = R();
            boolean z2 = objR instanceof S;
            mVar = p050s1.m.a;
            if (!z2) {
                A.f(dVar.v());
                return mVar;
            }
        } while (e0(objR) < 0);
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        c0173g.x(new C0171e(A.l(this, false, new X(c0173g, 2), 3), 1));
        Object objQ = c0173g.q();
        p065x1.a aVar = p065x1.a.f7495h;
        if (objQ != aVar) {
            objQ = mVar;
        }
        return objQ == aVar ? objQ : mVar;
    }

    @Override // p062w1.i
    public final p062w1.g n(p062w1.h hVar) {
        return p058v0.a.b(this, hVar);
    }

    @Override // M1.Y
    public final boolean o() {
        int iE0;
        do {
            iE0 = e0(R());
            if (iE0 == 0) {
                return false;
            }
        } while (iE0 != 1);
        return true;
    }

    @Override // p062w1.i
    public final p062w1.i q(p062w1.h hVar) {
        return p058v0.a.c(this, hVar);
    }

    @Override // M1.Y
    public final H s(E1.c cVar) {
        return V(false, true, new U(cVar));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Y() + '{' + f0(R()) + '}');
        sb.append('@');
        sb.append(A.h(this));
        return sb.toString();
    }

    @Override // p062w1.i
    public final Object u(Object obj, E1.e eVar) {
        return eVar.i(obj, this);
    }
}
