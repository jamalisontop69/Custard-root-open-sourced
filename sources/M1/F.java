package M1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class F extends T1.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2210j;

    public F(int i2) {
        super(0L, T1.l.f2990g);
        this.f2210j = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract p062w1.d c();

    public Throwable e(Object obj) {
        C0181o c0181o = obj instanceof C0181o ? (C0181o) obj : null;
        if (c0181o != null) {
            return c0181o.a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            S1.a.o(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        F1.j.b(th);
        A.k(new D1.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().v());
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        Object objT = p050s1.m.a;
        T1.j jVar = this.f2982i;
        try {
            p062w1.d dVarC = c();
            F1.j.c(dVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            R1.g gVar = (R1.g) dVarC;
            p062w1.d dVar = gVar.f2694l;
            Object obj = gVar.f2696n;
            p062w1.i iVarV = dVar.v();
            Object objL = R1.a.l(iVarV, obj);
            v0 v0VarV = objL != R1.a.f2688f ? A.v(dVar, iVarV, objL) : null;
            try {
                p062w1.i iVarV2 = dVar.v();
                Object objI = i();
                Throwable thE = e(objI);
                Y y2 = (thE == null && A.o(this.f2210j)) ? (Y) iVarV2.n(C0187v.f2280i) : null;
                if (y2 != null && !y2.b()) {
                    CancellationException cancellationExceptionI = y2.i();
                    b(objI, cancellationExceptionI);
                    dVar.d(S0.h.t(cancellationExceptionI));
                } else if (thE != null) {
                    dVar.d(S0.h.t(thE));
                } else {
                    dVar.d(f(objI));
                }
                if (v0VarV == null || v0VarV.k0()) {
                    R1.a.g(iVarV, objL);
                }
                try {
                    jVar.getClass();
                } catch (Throwable th) {
                    objT = S0.h.t(th);
                }
                g(null, p050s1.i.a(objT));
            } catch (Throwable th2) {
                if (v0VarV == null || v0VarV.k0()) {
                    R1.a.g(iVarV, objL);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                jVar.getClass();
            } catch (Throwable th4) {
                objT = S0.h.t(th4);
            }
            g(th3, p050s1.i.a(objT));
        }
    }
}
