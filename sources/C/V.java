package C;

import J.C0135n0;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class V implements p066y.b0 {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f321b;

    public /* synthetic */ V(Y y2, int i2) {
        this.a = i2;
        this.f321b = y2;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }

    @Override // p066y.b0
    public final void a() {
        switch (this.a) {
            case 0:
                Y y2 = this.f321b;
                Y.b(y2, null);
                Y.a(y2, null);
                break;
            default:
                i();
                break;
        }
    }

    @Override // p066y.b0
    public final void b() {
        switch (this.a) {
            case 0:
                Y y2 = this.f321b;
                Y.b(y2, null);
                Y.a(y2, null);
                break;
        }
    }

    @Override // p066y.b0
    public final void c(long j2) {
        r0 r0VarD;
        r0 r0VarD2;
        r0 r0VarD3;
        switch (this.a) {
            case 0:
                Y y2 = this.f321b;
                long jK = y2.k(true);
                float f2 = F.a;
                long jV = S1.b.v(p003b0.c.d(jK), p003b0.c.e(jK) - 1.0f);
                p066y.T t2 = y2.f327d;
                if (t2 != null && (r0VarD = t2.d()) != null) {
                    long jE = r0VarD.e(jV);
                    y2.f336m = jE;
                    y2.f339q.setValue(new p003b0.c(jE));
                    y2.f338o = 0L;
                    y2.p.setValue(p066y.G.f7519h);
                    y2.u(false);
                    break;
                }
                break;
            default:
                Y y3 = this.f321b;
                if (y3.j()) {
                    C0135n0 c0135n0 = y3.p;
                    if (((p066y.G) c0135n0.getValue()) == null) {
                        c0135n0.setValue(p066y.G.f7521j);
                        y3.f340r = -1;
                        y3.m();
                        p066y.T t3 = y3.f327d;
                        if (t3 == null || (r0VarD3 = t3.d()) == null || !r0VarD3.c(j2)) {
                            p066y.T t4 = y3.f327d;
                            if (t4 != null && (r0VarD2 = t4.d()) != null) {
                                int iB = y3.f325b.b(r0VarD2.b(j2, true));
                                I0.z zVarE = Y.e(y3.l().a, H1.a.c(iB, iB));
                                y3.h(false);
                                p025j0.a aVar = y3.f332i;
                                if (aVar != null) {
                                    ((p025j0.b) aVar).a();
                                }
                                y3.f326c.k(zVarE);
                            }
                        } else if (y3.l().a.a.length() != 0) {
                            y3.h(false);
                            y3.f337n = Integer.valueOf((int) (Y.c(y3, I0.z.a(y3.l(), null, C0.J.f523b, 5), j2, true, false, C0029s.f419e, true) >> 32));
                        }
                        y3.r(p066y.H.f7523h);
                        y3.f336m = j2;
                        y3.f339q.setValue(new p003b0.c(j2));
                        y3.f338o = 0L;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    @Override // p066y.b0
    public final void d(long j2) {
        r0 r0VarD;
        p025j0.a aVar;
        r0 r0VarD2;
        Integer num;
        int iB;
        switch (this.a) {
            case 0:
                Y y2 = this.f321b;
                y2.f338o = p003b0.c.h(y2.f338o, j2);
                p066y.T t2 = y2.f327d;
                if (t2 != null && (r0VarD = t2.d()) != null) {
                    y2.f339q.setValue(new p003b0.c(p003b0.c.h(y2.f336m, y2.f338o)));
                    I0.t tVar = y2.f325b;
                    p003b0.c cVarI = y2.i();
                    F1.j.b(cVarI);
                    int iB2 = tVar.b(r0VarD.b(cVarI.a, true));
                    long jC = H1.a.c(iB2, iB2);
                    if (!C0.J.a(jC, y2.l().f1717b)) {
                        p066y.T t3 = y2.f327d;
                        if ((t3 == null || ((Boolean) t3.f7565q.getValue()).booleanValue()) && (aVar = y2.f332i) != null) {
                            ((p025j0.b) aVar).a();
                        }
                        y2.f326c.k(Y.e(y2.l().a, jC));
                        break;
                    }
                }
                break;
            default:
                Y y3 = this.f321b;
                if (y3.j() && y3.l().a.a.length() != 0) {
                    y3.f338o = p003b0.c.h(y3.f338o, j2);
                    p066y.T t4 = y3.f327d;
                    if (t4 != null && (r0VarD2 = t4.d()) != null) {
                        y3.f339q.setValue(new p003b0.c(p003b0.c.h(y3.f336m, y3.f338o)));
                        Integer num2 = y3.f337n;
                        r rVar = C0029s.f419e;
                        if (num2 == null) {
                            p003b0.c cVarI2 = y3.i();
                            F1.j.b(cVarI2);
                            if (r0VarD2.c(cVarI2.a)) {
                                num = y3.f337n;
                                if (num != null) {
                                    iB = num.intValue();
                                } else {
                                    iB = r0VarD2.b(y3.f336m, false);
                                }
                                p003b0.c cVarI3 = y3.i();
                                F1.j.b(cVarI3);
                                int iB3 = r0VarD2.b(cVarI3.a, false);
                                if (y3.f337n == null || iB != iB3) {
                                    I0.z zVarL = y3.l();
                                    p003b0.c cVarI4 = y3.i();
                                    F1.j.b(cVarI4);
                                    Y.c(y3, zVarL, cVarI4.a, false, false, rVar, true);
                                }
                            } else {
                                int iB4 = y3.f325b.b(r0VarD2.b(y3.f336m, true));
                                I0.t tVar2 = y3.f325b;
                                p003b0.c cVarI5 = y3.i();
                                F1.j.b(cVarI5);
                                if (iB4 == tVar2.b(r0VarD2.b(cVarI5.a, true))) {
                                    rVar = C0029s.f418d;
                                }
                                I0.z zVarL2 = y3.l();
                                p003b0.c cVarI6 = y3.i();
                                F1.j.b(cVarI6);
                                Y.c(y3, zVarL2, cVarI6.a, false, false, rVar, true);
                            }
                        } else {
                            num = y3.f337n;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = r0VarD2.b(y3.f336m, false);
                            }
                            p003b0.c cVarI7 = y3.i();
                            F1.j.b(cVarI7);
                            int iB5 = r0VarD2.b(cVarI7.a, false);
                            if (y3.f337n == null) {
                            }
                            I0.z zVarL3 = y3.l();
                            p003b0.c cVarI8 = y3.i();
                            F1.j.b(cVarI8);
                            Y.c(y3, zVarL3, cVarI8.a, false, false, rVar, true);
                        }
                        int i2 = C0.J.f524c;
                    }
                    y3.u(false);
                    break;
                }
                break;
        }
    }

    @Override // p066y.b0
    public final void e() {
        int i2 = this.a;
    }

    public void i() {
        Y y2 = this.f321b;
        Y.b(y2, null);
        y2.f339q.setValue(null);
        y2.u(true);
        y2.f337n = null;
        boolean zB = C0.J.b(y2.l().f1717b);
        y2.r(zB ? p066y.H.f7525j : p066y.H.f7524i);
        p066y.T t2 = y2.f327d;
        if (t2 != null) {
            t2.f7562m.setValue(Boolean.valueOf(!zB && p031l0.c.I(y2, true)));
        }
        p066y.T t3 = y2.f327d;
        if (t3 != null) {
            t3.f7563n.setValue(Boolean.valueOf(!zB && p031l0.c.I(y2, false)));
        }
        p066y.T t4 = y2.f327d;
        if (t4 == null) {
            return;
        }
        t4.f7564o.setValue(Boolean.valueOf(zB && p031l0.c.I(y2, true)));
    }

    @Override // p066y.b0
    public final void onCancel() {
        switch (this.a) {
            case 0:
                break;
            default:
                i();
                break;
        }
    }
}
