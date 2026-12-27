package p066y;

import C0.H;
import S1.b;
import p003b0.c;
import p003b0.d;
import p046r0.r;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public final H a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f7799b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f7800c;

    public r0(H h2, r rVar) {
        this.a = h2;
        this.f7800c = rVar;
    }

    public final long a(long j2) {
        d dVarD;
        r rVar = this.f7799b;
        d dVar = d.f4365e;
        if (rVar != null) {
            if (rVar.M()) {
                r rVar2 = this.f7800c;
                dVarD = rVar2 != null ? rVar2.d(rVar, true) : null;
            } else {
                dVarD = dVar;
            }
            if (dVarD != null) {
                dVar = dVarD;
            }
        }
        float fD = c.d(j2);
        float fD2 = dVar.a;
        if (fD >= fD2) {
            float fD3 = c.d(j2);
            fD2 = dVar.f4367c;
            if (fD3 <= fD2) {
                fD2 = c.d(j2);
            }
        }
        float fE = c.e(j2);
        float fE2 = dVar.f4366b;
        if (fE >= fE2) {
            float fE3 = c.e(j2);
            fE2 = dVar.f4368d;
            if (fE3 <= fE2) {
                fE2 = c.e(j2);
            }
        }
        return b.v(fD2, fE2);
    }

    public final int b(long j2, boolean z2) {
        if (z2) {
            j2 = a(j2);
        }
        return this.a.f515b.e(d(j2));
    }

    public final boolean c(long j2) {
        long jD = d(a(j2));
        float fE = c.e(jD);
        H h2 = this.a;
        int iC = h2.f515b.c(fE);
        return c.d(jD) >= h2.f(iC) && c.d(jD) <= h2.g(iC);
    }

    public final long d(long j2) {
        r rVar;
        r rVar2 = this.f7799b;
        if (rVar2 != null) {
            if (!rVar2.M()) {
                rVar2 = null;
            }
            if (rVar2 != null && (rVar = this.f7800c) != null) {
                r rVar3 = rVar.M() ? rVar : null;
                if (rVar3 != null) {
                    return rVar2.z(rVar3, j2);
                }
            }
        }
        return j2;
    }

    public final long e(long j2) {
        r rVar;
        r rVar2 = this.f7799b;
        if (rVar2 != null) {
            if (!rVar2.M()) {
                rVar2 = null;
            }
            if (rVar2 != null && (rVar = this.f7800c) != null) {
                r rVar3 = rVar.M() ? rVar : null;
                if (rVar3 != null) {
                    return rVar3.z(rVar2, j2);
                }
            }
        }
        return j2;
    }
}
