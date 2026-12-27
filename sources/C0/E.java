package C0;

import M1.C0183q;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {
    public static final long a = p031l0.c.D(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f502b = p031l0.c.D(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f503c = C0316s.f4448f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N0.m f504d;

    static {
        long j2 = C0316s.f4444b;
        f504d = j2 != 16 ? new N0.c(j2) : N0.l.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    public static final D a(D d2, long j2, AbstractC0313o abstractC0313o, float f2, long j3, H0.l lVar, H0.j jVar, H0.k kVar, H0.r rVar, String str, long j4, N0.a aVar, N0.n nVar, J0.b bVar, long j5, N0.j jVar2, p006c0.M m2, x xVar, p010e0.e eVar) {
        N0.n nVar2;
        long j6;
        p010e0.e eVar2;
        N0.m cVar;
        String str2 = str;
        N0.a aVar2 = aVar;
        if ((!p031l0.c.J(j3)) && !O0.m.a(j3, d2.f488b)) {
            nVar2 = nVar;
            j6 = j5;
            eVar2 = eVar;
        } else if ((abstractC0313o != null || j2 == 16 || C0316s.c(j2, d2.a.a())) && ((jVar == null || jVar.equals(d2.f490d)) && ((lVar == null || lVar.equals(d2.f489c)) && ((rVar == null || rVar == d2.f492f) && (!(!p031l0.c.J(j4)) || O0.m.a(j4, d2.f494h)))))) {
            if ((jVar2 == null || jVar2.equals(d2.f499m)) && F1.j.a(abstractC0313o, d2.a.b()) && ((abstractC0313o == null || f2 == d2.a.c()) && ((kVar == null || kVar.equals(d2.f491e)) && ((str2 == null || str2.equals(d2.f493g)) && (aVar2 == null || aVar2.equals(d2.f495i)))))) {
                nVar2 = nVar;
                if ((nVar2 == null || nVar2.equals(d2.f496j)) && (bVar == null || bVar.equals(d2.f497k))) {
                    j6 = j5;
                    if ((j6 == 16 || C0316s.c(j6, d2.f498l)) && ((m2 == null || m2.equals(d2.f500n)) && (xVar == null || xVar.equals(d2.f501o)))) {
                        eVar2 = eVar;
                        if (eVar2 == null || eVar2.equals(d2.p)) {
                            return d2;
                        }
                    }
                }
                eVar2 = eVar;
            } else {
                nVar2 = nVar;
            }
            j6 = j5;
            eVar2 = eVar;
        } else {
            nVar2 = nVar;
            j6 = j5;
            eVar2 = eVar;
        }
        N0.l lVar2 = N0.l.a;
        if (abstractC0313o != null) {
            if (abstractC0313o instanceof P) {
                long jM = K1.j.M(f2, ((P) abstractC0313o).a);
                if (jM != 16) {
                    cVar = new N0.c(jM);
                } else {
                    cVar = lVar2;
                }
            } else {
                if (!(abstractC0313o instanceof p006c0.L)) {
                    throw new C0183q();
                }
                cVar = new N0.b((p006c0.L) abstractC0313o, f2);
            }
        } else if (j2 != 16) {
            cVar = new N0.c(j2);
        } else {
            cVar = lVar2;
        }
        N0.m mVar = d2.a;
        mVar.getClass();
        boolean z2 = cVar instanceof N0.b;
        if (z2 && (mVar instanceof N0.b)) {
            N0.b bVar2 = (N0.b) cVar;
            float fC = ((N0.b) cVar).f2320b;
            if (Float.isNaN(fC)) {
                fC = mVar.c();
            }
            cVar = new N0.b(bVar2.a, fC);
        } else if ((!z2 || (mVar instanceof N0.b)) && ((!z2 && (mVar instanceof N0.b)) || cVar.equals(lVar2))) {
            cVar = mVar;
        }
        H0.r rVar2 = rVar == null ? d2.f492f : rVar;
        long j7 = !p031l0.c.J(j3) ? j3 : d2.f488b;
        H0.l lVar3 = lVar == null ? d2.f489c : lVar;
        H0.j jVar3 = jVar == null ? d2.f490d : jVar;
        H0.k kVar2 = kVar == null ? d2.f491e : kVar;
        if (str2 == null) {
            str2 = d2.f493g;
        }
        long j8 = !p031l0.c.J(j4) ? j4 : d2.f494h;
        if (aVar2 == null) {
            aVar2 = d2.f495i;
        }
        if (nVar2 == null) {
            nVar2 = d2.f496j;
        }
        J0.b bVar3 = bVar == null ? d2.f497k : bVar;
        if (j6 == 16) {
            j6 = d2.f498l;
        }
        long j9 = j6;
        N0.j jVar4 = jVar2 == null ? d2.f499m : jVar2;
        p006c0.M m3 = m2 == null ? d2.f500n : m2;
        x xVar2 = d2.f501o;
        if (xVar2 == null) {
            xVar2 = xVar;
        }
        if (eVar2 == null) {
            eVar2 = d2.p;
        }
        return new D(cVar, j7, lVar3, jVar3, kVar2, rVar2, str2, j8, aVar2, nVar2, bVar3, j9, jVar4, m3, xVar2, eVar2);
    }

    public static final Object b(Object obj, Object obj2, float f2) {
        return ((double) f2) < 0.5d ? obj : obj2;
    }

    public static final long c(long j2, long j3, float f2) {
        if (p031l0.c.J(j2) || p031l0.c.J(j3)) {
            return ((O0.m) b(new O0.m(j2), new O0.m(j3), f2)).a;
        }
        if (p031l0.c.J(j2) || p031l0.c.J(j3)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (O0.n.a(O0.m.b(j2), O0.m.b(j3))) {
            return p031l0.c.M(H1.a.K(O0.m.c(j2), O0.m.c(j3), f2), 1095216660480L & j2);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) O0.n.b(O0.m.b(j2))) + " and " + ((Object) O0.n.b(O0.m.b(j3)))).toString());
    }
}
