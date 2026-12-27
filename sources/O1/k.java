package O1;

import M1.A;
import M1.C0183q;
import M1.x0;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class k extends R1.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f2430f;

    public k(long j2, k kVar, c cVar, int i2) {
        super(j2, kVar, i2);
        this.f2429e = cVar;
        this.f2430f = new AtomicReferenceArray(e.f2410b * 2);
    }

    @Override // R1.r
    public final int f() {
        return e.f2410b;
    }

    @Override // R1.r
    public final void g(int i2, p062w1.i iVar) {
        c cVar;
        C0183q c0183qA;
        C0183q c0183qA2;
        int i3 = e.f2410b;
        boolean z2 = i2 >= i3;
        if (z2) {
            i2 -= i3;
        }
        Object obj = this.f2430f.get(i2 * 2);
        while (true) {
            Object objK = k(i2);
            boolean z3 = objK instanceof x0;
            cVar = this.f2429e;
            if (z3 || (objK instanceof s)) {
                if (j(objK, i2, z2 ? e.f2418j : e.f2419k)) {
                    m(i2, null);
                    l(i2, !z2);
                    if (z2) {
                        F1.j.b(cVar);
                        E1.c cVar2 = cVar.f2409i;
                        if (cVar2 == null || (c0183qA = R1.a.a(cVar2, obj, null)) == null) {
                            return;
                        }
                        A.k(c0183qA, iVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == e.f2418j || objK == e.f2419k) {
                    break;
                }
                if (objK != e.f2415g && objK != e.f2414f) {
                    if (objK == e.f2417i || objK == e.f2412d || objK == e.f2420l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i2, null);
        if (z2) {
            F1.j.b(cVar);
            E1.c cVar3 = cVar.f2409i;
            if (cVar3 == null || (c0183qA2 = R1.a.a(cVar3, obj, null)) == null) {
                return;
            }
            A.k(c0183qA2, iVar);
        }
    }

    public final boolean j(Object obj, int i2, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f2430f;
        int i3 = (i2 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i2) {
        return this.f2430f.get((i2 * 2) + 1);
    }

    public final void l(int i2, boolean z2) {
        if (z2) {
            c cVar = this.f2429e;
            F1.j.b(cVar);
            cVar.F((this.f2714c * ((long) e.f2410b)) + ((long) i2));
        }
        h();
    }

    public final void m(int i2, Object obj) {
        this.f2430f.set(i2 * 2, obj);
    }

    public final void n(int i2, Object obj) {
        this.f2430f.set((i2 * 2) + 1, obj);
    }
}
