package O1;

import M1.A;
import M1.C0173g;
import M1.x0;
import R1.t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class b implements x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2397h = e.p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0173g f2398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f2399j;

    public b(c cVar) {
        this.f2399j = cVar;
    }

    @Override // M1.x0
    public final void a(R1.r rVar, int i2) {
        C0173g c0173g = this.f2398i;
        if (c0173g != null) {
            c0173g.a(rVar, i2);
        }
    }

    public final Object b(p062w1.d dVar) throws Throwable {
        k kVar;
        Boolean bool;
        k kVar2;
        boolean z2 = true;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f2405o;
        c cVar = this.f2399j;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar);
        while (true) {
            cVar.getClass();
            if (cVar.s(c.f2400j.get(cVar), true)) {
                this.f2397h = e.f2420l;
                Throwable thN = cVar.n();
                if (thN == null) {
                    return Boolean.FALSE;
                }
                int i2 = R1.s.a;
                throw thN;
            }
            long andIncrement = c.f2401k.getAndIncrement(cVar);
            long j2 = e.f2410b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (kVar3.f2714c != j3) {
                k kVarM = cVar.m(j3, kVar3);
                if (kVarM == null) {
                    continue;
                } else {
                    kVar = kVarM;
                }
            } else {
                kVar = kVar3;
            }
            Object objD = cVar.D(kVar, i3, andIncrement, null);
            t tVar = e.f2421m;
            if (objD == tVar) {
                throw new IllegalStateException("unreachable".toString());
            }
            t tVar2 = e.f2423o;
            if (objD != tVar2) {
                if (objD != e.f2422n) {
                    kVar.a();
                    this.f2397h = objD;
                    return Boolean.TRUE;
                }
                c cVar2 = this.f2399j;
                C0173g c0173gJ = A.j(p056u1.c.e(dVar));
                try {
                    this.f2398i = c0173gJ;
                    R1.r rVar = kVar;
                    Object objD2 = cVar2.D(kVar, i3, andIncrement, this);
                    if (objD2 != tVar) {
                        R0.f fVar = null;
                        p062w1.i iVar = c0173gJ.f2248l;
                        E1.c cVar3 = cVar2.f2409i;
                        if (objD2 == tVar2) {
                            if (andIncrement < cVar2.q()) {
                                rVar.a();
                            }
                            k kVar4 = (k) c.f2405o.get(cVar2);
                            while (true) {
                                if (cVar2.s(c.f2400j.get(cVar2), z2)) {
                                    C0173g c0173g = this.f2398i;
                                    F1.j.b(c0173g);
                                    this.f2398i = null;
                                    this.f2397h = e.f2420l;
                                    Throwable thN2 = cVar.n();
                                    if (thN2 != null) {
                                        c0173g.d(S0.h.t(thN2));
                                        break;
                                    }
                                    c0173g.d(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = c.f2401k.getAndIncrement(cVar2);
                                long j4 = e.f2410b;
                                long j5 = andIncrement2 / j4;
                                int i4 = (int) (andIncrement2 % j4);
                                if (kVar4.f2714c != j5) {
                                    k kVarM2 = cVar2.m(j5, kVar4);
                                    if (kVarM2 != null) {
                                        kVar2 = kVarM2;
                                    }
                                } else {
                                    kVar2 = kVar4;
                                }
                                E1.c cVar4 = cVar3;
                                Object objD3 = cVar2.D(kVar2, i4, andIncrement2, this);
                                if (objD3 == e.f2421m) {
                                    a(kVar2, i4);
                                    break;
                                }
                                if (objD3 == e.f2423o) {
                                    if (andIncrement2 < cVar2.q()) {
                                        kVar2.a();
                                    }
                                    cVar3 = cVar4;
                                    kVar4 = kVar2;
                                    z2 = true;
                                } else {
                                    if (objD3 == e.f2422n) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    kVar2.a();
                                    this.f2397h = objD3;
                                    this.f2398i = null;
                                    bool = Boolean.TRUE;
                                    if (cVar4 != null) {
                                        fVar = new R0.f(cVar4, objD3, iVar, 1);
                                    }
                                }
                            }
                        } else {
                            rVar.a();
                            this.f2397h = objD2;
                            this.f2398i = null;
                            bool = Boolean.TRUE;
                            if (cVar3 != null) {
                                fVar = new R0.f(cVar3, objD2, iVar, 1);
                            }
                        }
                        c0173gJ.D(bool, fVar);
                        break;
                    }
                    a(rVar, i3);
                    return c0173gJ.q();
                } catch (Throwable th) {
                    c0173gJ.B();
                    throw th;
                }
            }
            if (andIncrement < cVar.q()) {
                kVar.a();
            }
            kVar3 = kVar;
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f2397h;
        t tVar = e.p;
        if (obj == tVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.f2397h = tVar;
        if (obj != e.f2420l) {
            return obj;
        }
        Throwable thO = this.f2399j.o();
        int i2 = R1.s.a;
        throw thO;
    }
}
