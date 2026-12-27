package C;

import C0.C0043g;
import I0.C0100a;
import java.util.List;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class U {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0.H f314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I0.t f315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0 f316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0043g f318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I0.z f319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r0 f320i;

    public U(I0.z zVar, I0.t tVar, r0 r0Var, g0 g0Var) {
        C0043g c0043g = zVar.a;
        C0.H h2 = r0Var != null ? r0Var.a : null;
        long j2 = zVar.f1717b;
        this.a = c0043g;
        this.f313b = j2;
        this.f314c = h2;
        this.f315d = tVar;
        this.f316e = g0Var;
        this.f317f = j2;
        this.f318g = c0043g;
        this.f319h = zVar;
        this.f320i = r0Var;
    }

    public final List a(E1.c cVar) {
        if (!C0.J.b(this.f317f)) {
            return p053t1.m.a0(new C0100a("", 0), new I0.y(C0.J.e(this.f317f), C0.J.e(this.f317f)));
        }
        I0.i iVar = (I0.i) cVar.k(this);
        if (iVar != null) {
            return S1.a.F(iVar);
        }
        return null;
    }

    public final Integer b() {
        C0.H h2 = this.f314c;
        if (h2 == null) {
            return null;
        }
        int iD = C0.J.d(this.f317f);
        I0.t tVar = this.f315d;
        return Integer.valueOf(tVar.b(h2.d(h2.e(tVar.a(iD)), true)));
    }

    public final Integer c() {
        C0.H h2 = this.f314c;
        if (h2 == null) {
            return null;
        }
        int iE = C0.J.e(this.f317f);
        I0.t tVar = this.f315d;
        return Integer.valueOf(tVar.b(h2.h(h2.e(tVar.a(iE)))));
    }

    public final Integer d() {
        int length;
        C0.H h2 = this.f314c;
        if (h2 == null) {
            return null;
        }
        int iQ = q();
        while (true) {
            C0043g c0043g = this.a;
            if (iQ < c0043g.a.length()) {
                int length2 = this.f318g.a.length() - 1;
                if (iQ <= length2) {
                    length2 = iQ;
                }
                long jK = h2.k(length2);
                int i2 = C0.J.f524c;
                int i3 = (int) (jK & 4294967295L);
                if (i3 > iQ) {
                    length = this.f315d.b(i3);
                    break;
                }
                iQ++;
            } else {
                length = c0043g.a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iB;
        C0.H h2 = this.f314c;
        if (h2 == null) {
            return null;
        }
        for (int iQ = q(); iQ > 0; iQ--) {
            int length = this.f318g.a.length() - 1;
            if (iQ <= length) {
                length = iQ;
            }
            long jK = h2.k(length);
            int i2 = C0.J.f524c;
            int i3 = (int) (jK >> 32);
            if (i3 < iQ) {
                iB = this.f315d.b(i3);
                return Integer.valueOf(iB);
            }
        }
        iB = 0;
        return Integer.valueOf(iB);
    }

    public final boolean f() {
        C0.H h2 = this.f314c;
        return (h2 != null ? h2.i(q()) : null) != N0.h.f2327i;
    }

    public final int g(C0.H h2, int i2) {
        int iQ = q();
        g0 g0Var = this.f316e;
        if (g0Var.a == null) {
            g0Var.a = Float.valueOf(h2.c(iQ).a);
        }
        int iE = h2.e(iQ) + i2;
        if (iE < 0) {
            return 0;
        }
        C0.o oVar = h2.f515b;
        if (iE >= oVar.f566f) {
            return this.f318g.a.length();
        }
        float fB = oVar.b(iE) - 1;
        Float f2 = g0Var.a;
        F1.j.b(f2);
        float fFloatValue = f2.floatValue();
        if ((f() && fFloatValue >= h2.g(iE)) || (!f() && fFloatValue <= h2.f(iE))) {
            return h2.d(iE, true);
        }
        return this.f315d.b(oVar.e(S1.b.v(f2.floatValue(), fB)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final int h(r0 r0Var, int i2) {
        p003b0.d dVarD;
        p046r0.r rVar = r0Var.f7799b;
        if (rVar == null) {
            dVarD = p003b0.d.f4365e;
        } else {
            p046r0.r rVar2 = r0Var.f7800c;
            dVarD = rVar2 != null ? rVar2.d(rVar, true) : null;
            if (dVarD == null) {
                dVarD = p003b0.d.f4365e;
            }
        }
        long j2 = this.f319h.f1717b;
        int i3 = C0.J.f524c;
        I0.t tVar = this.f315d;
        int iA = tVar.a((int) (j2 & 4294967295L));
        C0.H h2 = r0Var.a;
        p003b0.d dVarC = h2.c(iA);
        return tVar.b(h2.f515b.e(S1.b.v(dVarC.a, (p003b0.f.b(S1.b.y(dVarD.d(), dVarD.c())) * i2) + dVarC.f4366b)));
    }

    public final void i() {
        C0043g c0043g = this.f318g;
        g0 g0Var = this.f316e;
        g0Var.a = null;
        if (c0043g.a.length() > 0) {
            if (f()) {
                g0Var.a = null;
                if (c0043g.a.length() > 0) {
                    String str = c0043g.a;
                    long j2 = this.f317f;
                    int i2 = C0.J.f524c;
                    int iP = p066y.O.p(str, (int) (j2 & 4294967295L));
                    if (iP != -1) {
                        p(iP, iP);
                        return;
                    }
                    return;
                }
                return;
            }
            g0Var.a = null;
            if (c0043g.a.length() > 0) {
                String str2 = c0043g.a;
                long j3 = this.f317f;
                int i3 = C0.J.f524c;
                int iM = p066y.O.m(str2, (int) (j3 & 4294967295L));
                if (iM != -1) {
                    p(iM, iM);
                }
            }
        }
    }

    public final void j() {
        this.f316e.a = null;
        C0043g c0043g = this.f318g;
        if (c0043g.a.length() > 0) {
            int iD = C0.J.d(this.f317f);
            String str = c0043g.a;
            int iN = p066y.O.n(str, iD);
            if (iN == C0.J.d(this.f317f) && iN != str.length()) {
                iN = p066y.O.n(str, iN + 1);
            }
            p(iN, iN);
        }
    }

    public final void k() {
        this.f316e.a = null;
        C0043g c0043g = this.f318g;
        if (c0043g.a.length() > 0) {
            int iE = C0.J.e(this.f317f);
            String str = c0043g.a;
            int iO = p066y.O.o(str, iE);
            if (iO == C0.J.e(this.f317f) && iO != 0) {
                iO = p066y.O.o(str, iO - 1);
            }
            p(iO, iO);
        }
    }

    public final void l() {
        C0043g c0043g = this.f318g;
        g0 g0Var = this.f316e;
        g0Var.a = null;
        if (c0043g.a.length() > 0) {
            if (f()) {
                g0Var.a = null;
                if (c0043g.a.length() > 0) {
                    String str = c0043g.a;
                    long j2 = this.f317f;
                    int i2 = C0.J.f524c;
                    int iM = p066y.O.m(str, (int) (j2 & 4294967295L));
                    if (iM != -1) {
                        p(iM, iM);
                        return;
                    }
                    return;
                }
                return;
            }
            g0Var.a = null;
            if (c0043g.a.length() > 0) {
                String str2 = c0043g.a;
                long j3 = this.f317f;
                int i3 = C0.J.f524c;
                int iP = p066y.O.p(str2, (int) (j3 & 4294967295L));
                if (iP != -1) {
                    p(iP, iP);
                }
            }
        }
    }

    public final void m() {
        Integer numB;
        this.f316e.a = null;
        if (this.f318g.a.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        p(iIntValue, iIntValue);
    }

    public final void n() {
        Integer numC;
        this.f316e.a = null;
        if (this.f318g.a.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        p(iIntValue, iIntValue);
    }

    public final void o() {
        if (this.f318g.a.length() > 0) {
            int i2 = C0.J.f524c;
            this.f317f = H1.a.c((int) (this.f313b >> 32), (int) (this.f317f & 4294967295L));
        }
    }

    public final void p(int i2, int i3) {
        this.f317f = H1.a.c(i2, i3);
    }

    public final int q() {
        long j2 = this.f317f;
        int i2 = C0.J.f524c;
        return this.f315d.a((int) (j2 & 4294967295L));
    }
}
