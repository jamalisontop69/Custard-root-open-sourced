package O1;

import F1.v;
import M1.C0183q;
import M1.x0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f2431s;

    public n(int i2, a aVar, E1.c cVar) {
        super(i2, cVar);
        this.f2431s = aVar;
        if (aVar == a.f2393h) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + v.a(c.class).b() + " instead").toString());
        }
        if (i2 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i2 + " was specified").toString());
    }

    public final Object G(Object obj, boolean z2) {
        k kVar;
        E1.c cVar;
        C0183q c0183qA;
        a aVar = a.f2395j;
        p050s1.m mVar = p050s1.m.a;
        if (this.f2431s == aVar) {
            Object objY = super.y(obj);
            if ((!(objY instanceof i)) || (objY instanceof h)) {
                return objY;
            }
            if (!z2 || (cVar = this.f2409i) == null || (c0183qA = R1.a.a(cVar, obj, null)) == null) {
                return mVar;
            }
            throw c0183qA;
        }
        Object obj2 = e.f2412d;
        k kVar2 = (k) c.f2404n.get(this);
        while (true) {
            long andIncrement = c.f2400j.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zS = s(andIncrement, false);
            int i2 = e.f2410b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (kVar2.f2714c != j4) {
                k kVarB = c.b(this, j4, kVar2);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zS) {
                    return new h(p());
                }
            } else {
                kVar = kVar2;
            }
            int iE = c.e(this, kVar, i3, obj, j2, obj2, zS);
            if (iE == 0) {
                kVar.a();
                return mVar;
            }
            if (iE == 1) {
                return mVar;
            }
            if (iE == 2) {
                if (zS) {
                    kVar.h();
                    return new h(p());
                }
                x0 x0Var = obj2 instanceof x0 ? (x0) obj2 : null;
                if (x0Var != null) {
                    x0Var.a(kVar, i3 + i2);
                }
                j((kVar.f2714c * j3) + ((long) i3));
                return mVar;
            }
            if (iE == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iE == 4) {
                if (j2 < c.f2401k.get(this)) {
                    kVar.a();
                }
                return new h(p());
            }
            if (iE == 5) {
                kVar.a();
            }
            kVar2 = kVar;
        }
    }

    @Override // O1.c, O1.r
    public final Object k(Object obj, p062w1.d dVar) throws Throwable {
        C0183q c0183qA;
        if (!(G(obj, true) instanceof h)) {
            return p050s1.m.a;
        }
        E1.c cVar = this.f2409i;
        if (cVar == null || (c0183qA = R1.a.a(cVar, obj, null)) == null) {
            throw p();
        }
        S1.a.o(c0183qA, p());
        throw c0183qA;
    }

    @Override // O1.c
    public final boolean u() {
        return this.f2431s == a.f2394i;
    }

    @Override // O1.c, O1.r
    public final Object y(Object obj) {
        return G(obj, false);
    }
}
