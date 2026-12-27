package J;

/* JADX INFO: renamed from: J.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0146t0 {
    public final X a;

    public AbstractC0146t0(E1.a aVar) {
        this.a = new X(aVar);
    }

    public abstract C0148u0 a(Object obj);

    public Z0 b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
  0x0034: PHI (r4v2 J.Z0) = (r4v8 J.Z0), (r4v9 J.Z0) binds: [B:21:0x0041, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final Z0 c(C0148u0 c0148u0, Z0 z2) {
        Z0 z3;
        Z0 y2;
        Z0 z4 = null;
        z4 = null;
        z4 = null;
        z4 = null;
        z4 = null;
        z4 = null;
        if (z2 instanceof M) {
            if (c0148u0.f1993d) {
                M m2 = (M) z2;
                m2.a.setValue(c0148u0.a());
                z4 = m2;
            }
        } else if (z2 instanceof Y0) {
            if ((c0148u0.f1991b || c0148u0.f1994e != null) && !c0148u0.f1993d) {
                Y0 y3 = (Y0) z2;
                boolean zA = F1.j.a(c0148u0.a(), y3.a);
                z3 = y3;
                if (zA) {
                    z4 = z3;
                }
            }
        } else if (z2 instanceof C) {
            c0148u0.getClass();
            C c2 = (C) z2;
            E1.c cVar = c2.a;
            z3 = c2;
            if (cVar == null) {
                z4 = z3;
            }
        }
        if (z4 != null) {
            return z4;
        }
        if (c0148u0.f1993d) {
            Q0 q0 = c0148u0.f1992c;
            if (q0 == null) {
                q0 = Z.f1892m;
            }
            y2 = new M(C0114d.M(c0148u0.f1994e, q0));
        } else {
            y2 = new Y0(c0148u0.a());
        }
        return y2;
    }
}
