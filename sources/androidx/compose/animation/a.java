package androidx.compose.animation;

import C.C0034x;
import E1.c;
import E1.e;
import F1.j;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.S0;
import J.Z;
import J.r;
import V.l;
import V.o;
import p027k.A;
import p027k.B;
import p027k.C;
import p027k.C0358d;
import p027k.C0371q;
import p027k.C0372s;
import p027k.H;
import p027k.I;
import p027k.S;
import p027k.u;
import p027k.x;
import p027k.y;
import p030l.N;
import p030l.e0;
import p030l.k0;
import p030l.m0;
import p030l.o0;
import p030l.p0;
import p050s1.m;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(k0 k0Var, c cVar, o oVar, H h2, I i2, e eVar, R.a aVar, r rVar, int i3) {
        int i4;
        boolean z2;
        e0 e0Var;
        e0 e0VarA;
        rVar.W(-891967166);
        if ((i3 & 6) == 0) {
            i4 = (rVar.g(k0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.g(h2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= rVar.g(i2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= rVar.i(eVar) ? 131072 : 65536;
        }
        int i5 = i4 | 1572864;
        if ((12582912 & i3) == 0) {
            i5 |= rVar.i(aVar) ? 8388608 : 4194304;
        }
        int i6 = i5;
        if ((4793491 & i6) == 4793490 && rVar.A()) {
            rVar.P();
        } else {
            C0135n0 c0135n0 = k0Var.f5261d;
            if (((Boolean) cVar.k(c0135n0.getValue())).booleanValue() || ((Boolean) cVar.k(k0Var.c())).booleanValue() || k0Var.g() || k0Var.d()) {
                rVar.U(1787977937);
                int i7 = i6 & 14;
                int i8 = i7 | 48;
                int i9 = i8 & 14;
                boolean z3 = ((i9 ^ 6) > 4 && rVar.g(k0Var)) || (i8 & 6) == 4;
                Object objK = rVar.K();
                Object obj = C0132m.a;
                if (z3 || objK == obj) {
                    objK = k0Var.c();
                    rVar.e0(objK);
                }
                if (k0Var.g()) {
                    objK = k0Var.c();
                }
                rVar.U(-466616829);
                x xVarB = b(k0Var, cVar, objK, rVar);
                rVar.r(false);
                Object value = c0135n0.getValue();
                rVar.U(-466616829);
                x xVarB2 = b(k0Var, cVar, value, rVar);
                rVar.r(false);
                int i10 = i9 | 3072;
                int i11 = m0.a;
                int i12 = (i10 & 14) ^ 6;
                boolean z4 = (i12 > 4 && rVar.g(k0Var)) || (i10 & 6) == 4;
                Object objK2 = rVar.K();
                if (z4 || objK2 == obj) {
                    objK2 = new k0(new N(xVarB), k0Var, k0Var.f5260c + " > EnterExitTransition");
                    rVar.e0(objK2);
                }
                k0 k0Var2 = (k0) objK2;
                boolean zG = ((i12 > 4 && rVar.g(k0Var)) || (i10 & 6) == 4) | rVar.g(k0Var2);
                Object objK3 = rVar.K();
                if (zG || objK3 == obj) {
                    objK3 = new C0034x(k0Var, 22, k0Var2);
                    rVar.e0(objK3);
                }
                C0114d.c(k0Var2, (c) objK3, rVar);
                if (k0Var.g()) {
                    k0Var2.k(xVarB, xVarB2);
                } else {
                    k0Var2.l(xVarB2);
                    k0Var2.f5268k.setValue(Boolean.FALSE);
                }
                InterfaceC0119f0 interfaceC0119f0P = C0114d.P(eVar, rVar);
                Object objC = k0Var2.c();
                C0135n0 c0135n1 = k0Var2.f5261d;
                Object objI = eVar.i(objC, c0135n1.getValue());
                boolean zG2 = rVar.g(k0Var2) | rVar.g(interfaceC0119f0P);
                Object objK4 = rVar.K();
                if (zG2 || objK4 == obj) {
                    objK4 = new C0372s(k0Var2, interfaceC0119f0P, null);
                    rVar.e0(objK4);
                }
                e eVar2 = (e) objK4;
                Object objK5 = rVar.K();
                Z z5 = Z.f1892m;
                if (objK5 == obj) {
                    objK5 = C0114d.M(objI, z5);
                    rVar.e0(objK5);
                }
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK5;
                m mVar = m.a;
                boolean zI = rVar.i(eVar2);
                Object objK6 = rVar.K();
                if (zI || objK6 == obj) {
                    objK6 = new S0(eVar2, interfaceC0119f0, null);
                    rVar.e0(objK6);
                }
                C0114d.e((e) objK6, rVar, mVar);
                Object objC2 = k0Var2.c();
                x xVar = x.f5090j;
                if (objC2 == xVar && c0135n1.getValue() == xVar && ((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                    rVar.U(1790256282);
                    rVar.r(false);
                    z2 = false;
                } else {
                    rVar.U(1788869559);
                    boolean z6 = i7 == 4;
                    Object objK7 = rVar.K();
                    if (z6 || objK7 == obj) {
                        objK7 = new u();
                        rVar.e0(objK7);
                    }
                    u uVar = (u) objK7;
                    o0 o0Var = C.a;
                    A a = A.f4989i;
                    boolean zG3 = rVar.g(k0Var2);
                    Object objK8 = rVar.K();
                    if (zG3 || objK8 == obj) {
                        objK8 = C0114d.M(h2, z5);
                        rVar.e0(objK8);
                    }
                    InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) objK8;
                    Object objC3 = k0Var2.c();
                    Object value2 = c0135n1.getValue();
                    x xVar2 = x.f5089i;
                    if (objC3 == value2 && k0Var2.c() == xVar2) {
                        if (k0Var2.g()) {
                            interfaceC0119f1.setValue(h2);
                        } else {
                            interfaceC0119f1.setValue(H.f5015b);
                        }
                    } else if (c0135n1.getValue() == xVar2) {
                        interfaceC0119f1.setValue(((H) interfaceC0119f1.getValue()).a(h2));
                    }
                    H h3 = (H) interfaceC0119f1.getValue();
                    boolean zG4 = rVar.g(k0Var2);
                    Object objK9 = rVar.K();
                    if (zG4 || objK9 == obj) {
                        objK9 = C0114d.M(i2, z5);
                        rVar.e0(objK9);
                    }
                    InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) objK9;
                    if (k0Var2.c() == c0135n1.getValue() && k0Var2.c() == xVar2) {
                        if (k0Var2.g()) {
                            interfaceC0119f2.setValue(i2);
                        } else {
                            interfaceC0119f2.setValue(I.f5016b);
                        }
                    } else if (c0135n1.getValue() != xVar2) {
                        interfaceC0119f2.setValue(((I) interfaceC0119f2.getValue()).a(i2));
                    }
                    I i13 = (I) interfaceC0119f2.getValue();
                    boolean z7 = (h3.a.f5024b == null && i13.a.f5024b == null) ? false : true;
                    i13.a.getClass();
                    if (z7) {
                        rVar.U(-821375963);
                        o0 o0Var2 = p0.f5293g;
                        Object objK10 = rVar.K();
                        if (objK10 == obj) {
                            objK10 = "Built-in slide";
                            rVar.e0("Built-in slide");
                        }
                        z2 = false;
                        e0 e0VarA2 = m0.a(k0Var2, o0Var2, (String) objK10, rVar, 384, 0);
                        rVar.r(false);
                        e0Var = e0VarA2;
                    } else {
                        z2 = false;
                        rVar.U(-821278096);
                        rVar.r(false);
                        e0Var = null;
                    }
                    rVar.U(-821099041);
                    rVar.r(z2);
                    rVar.U(-820883777);
                    rVar.r(z2);
                    S s2 = h3.a;
                    s2.getClass();
                    S s3 = i13.a;
                    s3.getClass();
                    boolean z8 = (s2.a == null && s3.a == null) ? z2 : true;
                    s2.getClass();
                    s3.getClass();
                    if (z8) {
                        rVar.U(-675389204);
                        o0 o0Var3 = p0.a;
                        Object objK11 = rVar.K();
                        if (objK11 == obj) {
                            objK11 = "Built-in alpha";
                            rVar.e0("Built-in alpha");
                        }
                        e0VarA = m0.a(k0Var2, o0Var3, (String) objK11, rVar, 384, 0);
                        rVar.r(z2);
                    } else {
                        rVar.U(-675252433);
                        rVar.r(z2);
                        e0VarA = null;
                    }
                    rVar.U(-675057009);
                    rVar.r(z2);
                    rVar.U(-674835793);
                    rVar.r(z2);
                    boolean zI2 = rVar.i(e0VarA) | rVar.g(h3) | rVar.g(i13) | rVar.i(null) | rVar.g(k0Var2) | rVar.i(null);
                    Object objK12 = rVar.K();
                    if (zI2 || objK12 == obj) {
                        objK12 = new y(e0VarA, null, k0Var2, h3, i13, null);
                        rVar.e0(objK12);
                    }
                    y yVar = (y) objK12;
                    l lVar = l.f3043b;
                    boolean zH = rVar.h(true) | rVar.g(a);
                    Object objK13 = rVar.K();
                    if (zH || objK13 == obj) {
                        objK13 = new B(a, true);
                        rVar.e0(objK13);
                    }
                    o oVarG = androidx.compose.ui.graphics.a.a(lVar, (c) objK13).g(new EnterExitTransitionElement(k0Var2, e0Var, h3, i13, a, yVar));
                    rVar.U(1581766416);
                    rVar.r(z2);
                    o oVarG2 = oVar.g(oVarG.g(lVar));
                    Object objK14 = rVar.K();
                    if (objK14 == obj) {
                        objK14 = new C0371q(uVar);
                        rVar.e0(objK14);
                    }
                    C0371q c0371q = (C0371q) objK14;
                    int i14 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    o oVarD = V.a.d(rVar, oVarG2);
                    InterfaceC0538j.f6850e.getClass();
                    E1.a aVar2 = C0537i.f6845b;
                    if (!(rVar.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(aVar2);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar, c0371q);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i14))) {
                        B.j.m(i14, rVar, i14, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    aVar.g(uVar, rVar, Integer.valueOf((i6 >> 18) & 112));
                    rVar.r(true);
                    rVar.r(z2);
                }
                rVar.r(z2);
            } else {
                rVar.U(1790262234);
                rVar.r(false);
            }
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0358d(k0Var, cVar, oVar, h2, i2, eVar, aVar, i3);
        }
    }

    public static final x b(k0 k0Var, c cVar, Object obj, r rVar) {
        rVar.Q(-902048200, 0, k0Var, null);
        boolean zG = k0Var.g();
        x xVar = x.f5088h;
        x xVar2 = x.f5090j;
        x xVar3 = x.f5089i;
        if (zG) {
            rVar.U(2101296683);
            rVar.r(false);
            if (((Boolean) cVar.k(obj)).booleanValue()) {
                xVar = xVar3;
            } else if (((Boolean) cVar.k(k0Var.c())).booleanValue()) {
                xVar = xVar2;
            }
        } else {
            rVar.U(2101530516);
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = C0114d.M(Boolean.FALSE, Z.f1892m);
                rVar.e0(objK);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
            if (((Boolean) cVar.k(k0Var.c())).booleanValue()) {
                interfaceC0119f0.setValue(Boolean.TRUE);
            }
            if (((Boolean) cVar.k(obj)).booleanValue()) {
                xVar = xVar3;
            } else if (((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                xVar = xVar2;
            }
            rVar.r(false);
        }
        rVar.r(false);
        return xVar;
    }
}
