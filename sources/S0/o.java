package S0;

import A.C0000a;
import C.C0034x;
import G.C0081k;
import J.C0114d;
import J.C0132m;
import J.C0136o;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.Z;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.InterfaceC0538j;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final J.B a = new J.B(f.f2777k, Z.f1892m);

    /* JADX WARN: Code duplicated, block: B:101:0x022f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0233  */
    /* JADX WARN: Code duplicated, block: B:105:0x0246  */
    /* JADX WARN: Code duplicated, block: B:107:0x0254  */
    /* JADX WARN: Code duplicated, block: B:111:0x0267  */
    /* JADX WARN: Code duplicated, block: B:113:0x027a  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0207  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    public static final void a(B b2, E1.a aVar, C c2, R.a aVar2, J.r rVar, int i2, int i3) {
        int i4;
        E1.a aVar3;
        int i5;
        E1.a aVar4;
        View view;
        O0.b bVar;
        String str;
        O0.k kVar;
        C0136o c0136oO;
        InterfaceC0119f0 interfaceC0119f0P;
        boolean z2;
        UUID uuid;
        Object objK;
        Z z3;
        boolean z4;
        z zVar;
        int i6;
        boolean z5;
        int i7;
        boolean z6;
        boolean zG;
        Object objK2;
        Object obj;
        boolean z7;
        boolean z8;
        boolean zG2;
        Object objK3;
        boolean z9;
        Object objK4;
        boolean zI;
        Object objK5;
        Throwable th;
        boolean zI2;
        Object objK6;
        boolean zI3;
        Object objK7;
        H h2;
        int i8;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        E1.a aVar5;
        C0536h c0536h;
        C0152w0 c0152w0T;
        int i9;
        int i10;
        rVar.W(-830247068);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(b2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                aVar3 = aVar;
                i4 |= rVar.i(aVar3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (rVar.g(c2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i4 |= i10;
            }
            if ((i2 & 3072) == 0) {
                if (rVar.i(aVar2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i5 = i4;
            if ((i5 & 1171) == 1170 || !rVar.A()) {
                if (i11 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
                bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
                str = (String) rVar.l(a);
                kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
                c0136oO = C0114d.O(rVar);
                interfaceC0119f0P = C0114d.P(aVar2, rVar);
                z2 = false;
                uuid = (UUID) p031l0.c.O(new Object[0], null, f.f2778l, rVar, 3072, 6);
                objK = rVar.K();
                z3 = C0132m.a;
                if (objK == z3) {
                    z4 = true;
                    z zVar2 = new z(aVar4, c2, str, view, bVar, b2, uuid);
                    zVar2.h(c0136oO, new R.a(1302892335, new C0081k(zVar2, 3, interfaceC0119f0P), true));
                    rVar.e0(zVar2);
                    objK = zVar2;
                } else {
                    z4 = true;
                }
                zVar = (z) objK;
                boolean zI4 = rVar.i(zVar);
                i6 = i5 & 112;
                if (i6 == 32) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                boolean z10 = zI4 | z5;
                i7 = i5 & 896;
                if (i7 == 256) {
                    z6 = z4;
                } else {
                    z6 = false;
                }
                zG = z10 | z6 | rVar.g(str) | rVar.g(kVar);
                objK2 = rVar.K();
                if (zG) {
                    obj = z3;
                } else {
                    obj = z3;
                    if (objK2 == obj) {
                    }
                    C0114d.c(zVar, (E1.c) objK2, rVar);
                    boolean zI5 = rVar.i(zVar);
                    if (i6 == 32) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    boolean z11 = z7 | zI5;
                    if (i7 == 256) {
                        z8 = z4;
                    } else {
                        z8 = false;
                    }
                    zG2 = z11 | z8 | rVar.g(str) | rVar.g(kVar);
                    objK3 = rVar.K();
                    if (zG2 || objK3 == obj) {
                        objK3 = new i(zVar, aVar4, c2, str, kVar);
                        rVar.e0(objK3);
                    }
                    C0114d.g((E1.a) objK3, rVar);
                    boolean zI6 = rVar.i(zVar);
                    if ((i5 & 14) == 4) {
                        z2 = z4;
                    }
                    z9 = zI6 | z2;
                    objK4 = rVar.K();
                    if (z9 || objK4 == obj) {
                        objK4 = new C0034x(zVar, 14, b2);
                        rVar.e0(objK4);
                    }
                    C0114d.c(b2, (E1.c) objK4, rVar);
                    zI = rVar.i(zVar);
                    objK5 = rVar.K();
                    if (!zI || objK5 == obj) {
                        th = null;
                        objK5 = new k(zVar, null);
                        rVar.e0(objK5);
                    } else {
                        th = null;
                    }
                    C0114d.e((E1.e) objK5, rVar, zVar);
                    V.l lVar = V.l.f3043b;
                    zI2 = rVar.i(zVar);
                    objK6 = rVar.K();
                    if (zI2 || objK6 == obj) {
                        objK6 = new l(zVar, 0);
                        rVar.e0(objK6);
                    }
                    V.o oVarD2 = androidx.compose.ui.layout.a.d(lVar, (E1.c) objK6);
                    zI3 = rVar.i(zVar) | rVar.g(kVar);
                    objK7 = rVar.K();
                    if (zI3 || objK7 == obj) {
                        objK7 = new m(zVar, kVar);
                        rVar.e0(objK7);
                    }
                    h2 = (H) objK7;
                    i8 = rVar.f1964P;
                    interfaceC0142r0N = rVar.n();
                    oVarD = V.a.d(rVar, oVarD2);
                    InterfaceC0538j.f6850e.getClass();
                    aVar5 = C0537i.f6845b;
                    if (rVar.a instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw th;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(aVar5);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar, h2);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                        B.j.m(i8, rVar, i8, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    rVar.r(z4);
                    aVar3 = aVar4;
                }
                objK2 = new C0000a(zVar, aVar4, c2, str, kVar, 1);
                rVar.e0(objK2);
                C0114d.c(zVar, (E1.c) objK2, rVar);
                boolean zI7 = rVar.i(zVar);
                if (i6 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z12 = z7 | zI7;
                if (i7 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z12 | z8 | rVar.g(str) | rVar.g(kVar);
                objK3 = rVar.K();
                if (zG2) {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                } else {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                }
                C0114d.g((E1.a) objK3, rVar);
                boolean zI8 = rVar.i(zVar);
                if ((i5 & 14) == 4) {
                    z2 = z4;
                }
                z9 = zI8 | z2;
                objK4 = rVar.K();
                if (z9) {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                } else {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                }
                C0114d.c(b2, (E1.c) objK4, rVar);
                zI = rVar.i(zVar);
                objK5 = rVar.K();
                if (zI) {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                } else {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                }
                C0114d.e((E1.e) objK5, rVar, zVar);
                V.l lVar2 = V.l.f3043b;
                zI2 = rVar.i(zVar);
                objK6 = rVar.K();
                if (zI2) {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                } else {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                }
                V.o oVarD3 = androidx.compose.ui.layout.a.d(lVar2, (E1.c) objK6);
                zI3 = rVar.i(zVar) | rVar.g(kVar);
                objK7 = rVar.K();
                if (zI3) {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                } else {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                }
                h2 = (H) objK7;
                i8 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarD3);
                InterfaceC0538j.f6850e.getClass();
                aVar5 = C0537i.f6845b;
                if (rVar.a instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw th;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(aVar5);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, h2);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i8, rVar, i8, c0536h);
                } else {
                    B.j.m(i8, rVar, i8, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD);
                rVar.r(z4);
                aVar3 = aVar4;
            } else {
                rVar.P();
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new n(b2, aVar3, c2, aVar2, i2, i3);
            }
        }
        i4 |= 48;
        aVar3 = aVar;
        if ((i2 & 384) == 0) {
            if (rVar.g(c2)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i4 |= i10;
        }
        if ((i2 & 3072) == 0) {
            if (rVar.i(aVar2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        i5 = i4;
        if ((i5 & 1171) == 1170) {
            if (i11 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
            bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
            str = (String) rVar.l(a);
            kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
            c0136oO = C0114d.O(rVar);
            interfaceC0119f0P = C0114d.P(aVar2, rVar);
            z2 = false;
            uuid = (UUID) p031l0.c.O(new Object[0], null, f.f2778l, rVar, 3072, 6);
            objK = rVar.K();
            z3 = C0132m.a;
            if (objK == z3) {
                z4 = true;
                z zVar3 = new z(aVar4, c2, str, view, bVar, b2, uuid);
                zVar3.h(c0136oO, new R.a(1302892335, new C0081k(zVar3, 3, interfaceC0119f0P), true));
                rVar.e0(zVar3);
                objK = zVar3;
            } else {
                z4 = true;
            }
            zVar = (z) objK;
            boolean zI9 = rVar.i(zVar);
            i6 = i5 & 112;
            if (i6 == 32) {
                z5 = z4;
            } else {
                z5 = false;
            }
            boolean z13 = zI9 | z5;
            i7 = i5 & 896;
            if (i7 == 256) {
                z6 = z4;
            } else {
                z6 = false;
            }
            zG = z13 | z6 | rVar.g(str) | rVar.g(kVar);
            objK2 = rVar.K();
            if (zG) {
                obj = z3;
                if (objK2 == obj) {
                }
                C0114d.c(zVar, (E1.c) objK2, rVar);
                boolean zI10 = rVar.i(zVar);
                if (i6 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z14 = z7 | zI10;
                if (i7 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z14 | z8 | rVar.g(str) | rVar.g(kVar);
                objK3 = rVar.K();
                if (zG2) {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                } else {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                }
                C0114d.g((E1.a) objK3, rVar);
                boolean zI11 = rVar.i(zVar);
                if ((i5 & 14) == 4) {
                    z2 = z4;
                }
                z9 = zI11 | z2;
                objK4 = rVar.K();
                if (z9) {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                } else {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                }
                C0114d.c(b2, (E1.c) objK4, rVar);
                zI = rVar.i(zVar);
                objK5 = rVar.K();
                if (zI) {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                } else {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                }
                C0114d.e((E1.e) objK5, rVar, zVar);
                V.l lVar3 = V.l.f3043b;
                zI2 = rVar.i(zVar);
                objK6 = rVar.K();
                if (zI2) {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                } else {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                }
                V.o oVarD4 = androidx.compose.ui.layout.a.d(lVar3, (E1.c) objK6);
                zI3 = rVar.i(zVar) | rVar.g(kVar);
                objK7 = rVar.K();
                if (zI3) {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                } else {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                }
                h2 = (H) objK7;
                i8 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarD4);
                InterfaceC0538j.f6850e.getClass();
                aVar5 = C0537i.f6845b;
                if (rVar.a instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw th;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(aVar5);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, h2);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i8, rVar, i8, c0536h);
                } else {
                    B.j.m(i8, rVar, i8, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD);
                rVar.r(z4);
                aVar3 = aVar4;
            } else {
                obj = z3;
            }
            objK2 = new C0000a(zVar, aVar4, c2, str, kVar, 1);
            rVar.e0(objK2);
            C0114d.c(zVar, (E1.c) objK2, rVar);
            boolean zI12 = rVar.i(zVar);
            if (i6 == 32) {
                z7 = z4;
            } else {
                z7 = false;
            }
            boolean z15 = z7 | zI12;
            if (i7 == 256) {
                z8 = z4;
            } else {
                z8 = false;
            }
            zG2 = z15 | z8 | rVar.g(str) | rVar.g(kVar);
            objK3 = rVar.K();
            if (zG2) {
                objK3 = new i(zVar, aVar4, c2, str, kVar);
                rVar.e0(objK3);
            } else {
                objK3 = new i(zVar, aVar4, c2, str, kVar);
                rVar.e0(objK3);
            }
            C0114d.g((E1.a) objK3, rVar);
            boolean zI13 = rVar.i(zVar);
            if ((i5 & 14) == 4) {
                z2 = z4;
            }
            z9 = zI13 | z2;
            objK4 = rVar.K();
            if (z9) {
                objK4 = new C0034x(zVar, 14, b2);
                rVar.e0(objK4);
            } else {
                objK4 = new C0034x(zVar, 14, b2);
                rVar.e0(objK4);
            }
            C0114d.c(b2, (E1.c) objK4, rVar);
            zI = rVar.i(zVar);
            objK5 = rVar.K();
            if (zI) {
                th = null;
                objK5 = new k(zVar, null);
                rVar.e0(objK5);
            } else {
                th = null;
                objK5 = new k(zVar, null);
                rVar.e0(objK5);
            }
            C0114d.e((E1.e) objK5, rVar, zVar);
            V.l lVar4 = V.l.f3043b;
            zI2 = rVar.i(zVar);
            objK6 = rVar.K();
            if (zI2) {
                objK6 = new l(zVar, 0);
                rVar.e0(objK6);
            } else {
                objK6 = new l(zVar, 0);
                rVar.e0(objK6);
            }
            V.o oVarD5 = androidx.compose.ui.layout.a.d(lVar4, (E1.c) objK6);
            zI3 = rVar.i(zVar) | rVar.g(kVar);
            objK7 = rVar.K();
            if (zI3) {
                objK7 = new m(zVar, kVar);
                rVar.e0(objK7);
            } else {
                objK7 = new m(zVar, kVar);
                rVar.e0(objK7);
            }
            h2 = (H) objK7;
            i8 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarD5);
            InterfaceC0538j.f6850e.getClass();
            aVar5 = C0537i.f6845b;
            if (rVar.a instanceof InterfaceC0116e) {
                C0114d.H();
                throw th;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(aVar5);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, h2);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            c0536h = C0537i.f6849f;
            if (rVar.f1963O) {
                B.j.m(i8, rVar, i8, c0536h);
            } else {
                B.j.m(i8, rVar, i8, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.r(z4);
            aVar3 = aVar4;
        } else {
            if (i11 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
            bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
            str = (String) rVar.l(a);
            kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
            c0136oO = C0114d.O(rVar);
            interfaceC0119f0P = C0114d.P(aVar2, rVar);
            z2 = false;
            uuid = (UUID) p031l0.c.O(new Object[0], null, f.f2778l, rVar, 3072, 6);
            objK = rVar.K();
            z3 = C0132m.a;
            if (objK == z3) {
                z4 = true;
                z zVar4 = new z(aVar4, c2, str, view, bVar, b2, uuid);
                zVar4.h(c0136oO, new R.a(1302892335, new C0081k(zVar4, 3, interfaceC0119f0P), true));
                rVar.e0(zVar4);
                objK = zVar4;
            } else {
                z4 = true;
            }
            zVar = (z) objK;
            boolean zI14 = rVar.i(zVar);
            i6 = i5 & 112;
            if (i6 == 32) {
                z5 = z4;
            } else {
                z5 = false;
            }
            boolean z16 = zI14 | z5;
            i7 = i5 & 896;
            if (i7 == 256) {
                z6 = z4;
            } else {
                z6 = false;
            }
            zG = z16 | z6 | rVar.g(str) | rVar.g(kVar);
            objK2 = rVar.K();
            if (zG) {
                obj = z3;
                if (objK2 == obj) {
                }
                C0114d.c(zVar, (E1.c) objK2, rVar);
                boolean zI15 = rVar.i(zVar);
                if (i6 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z17 = z7 | zI15;
                if (i7 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z17 | z8 | rVar.g(str) | rVar.g(kVar);
                objK3 = rVar.K();
                if (zG2) {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                } else {
                    objK3 = new i(zVar, aVar4, c2, str, kVar);
                    rVar.e0(objK3);
                }
                C0114d.g((E1.a) objK3, rVar);
                boolean zI16 = rVar.i(zVar);
                if ((i5 & 14) == 4) {
                    z2 = z4;
                }
                z9 = zI16 | z2;
                objK4 = rVar.K();
                if (z9) {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                } else {
                    objK4 = new C0034x(zVar, 14, b2);
                    rVar.e0(objK4);
                }
                C0114d.c(b2, (E1.c) objK4, rVar);
                zI = rVar.i(zVar);
                objK5 = rVar.K();
                if (zI) {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                } else {
                    th = null;
                    objK5 = new k(zVar, null);
                    rVar.e0(objK5);
                }
                C0114d.e((E1.e) objK5, rVar, zVar);
                V.l lVar5 = V.l.f3043b;
                zI2 = rVar.i(zVar);
                objK6 = rVar.K();
                if (zI2) {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                } else {
                    objK6 = new l(zVar, 0);
                    rVar.e0(objK6);
                }
                V.o oVarD6 = androidx.compose.ui.layout.a.d(lVar5, (E1.c) objK6);
                zI3 = rVar.i(zVar) | rVar.g(kVar);
                objK7 = rVar.K();
                if (zI3) {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                } else {
                    objK7 = new m(zVar, kVar);
                    rVar.e0(objK7);
                }
                h2 = (H) objK7;
                i8 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarD6);
                InterfaceC0538j.f6850e.getClass();
                aVar5 = C0537i.f6845b;
                if (rVar.a instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw th;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(aVar5);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, h2);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i8, rVar, i8, c0536h);
                } else {
                    B.j.m(i8, rVar, i8, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD);
                rVar.r(z4);
                aVar3 = aVar4;
            } else {
                obj = z3;
            }
            objK2 = new C0000a(zVar, aVar4, c2, str, kVar, 1);
            rVar.e0(objK2);
            C0114d.c(zVar, (E1.c) objK2, rVar);
            boolean zI17 = rVar.i(zVar);
            if (i6 == 32) {
                z7 = z4;
            } else {
                z7 = false;
            }
            boolean z18 = z7 | zI17;
            if (i7 == 256) {
                z8 = z4;
            } else {
                z8 = false;
            }
            zG2 = z18 | z8 | rVar.g(str) | rVar.g(kVar);
            objK3 = rVar.K();
            if (zG2) {
                objK3 = new i(zVar, aVar4, c2, str, kVar);
                rVar.e0(objK3);
            } else {
                objK3 = new i(zVar, aVar4, c2, str, kVar);
                rVar.e0(objK3);
            }
            C0114d.g((E1.a) objK3, rVar);
            boolean zI18 = rVar.i(zVar);
            if ((i5 & 14) == 4) {
                z2 = z4;
            }
            z9 = zI18 | z2;
            objK4 = rVar.K();
            if (z9) {
                objK4 = new C0034x(zVar, 14, b2);
                rVar.e0(objK4);
            } else {
                objK4 = new C0034x(zVar, 14, b2);
                rVar.e0(objK4);
            }
            C0114d.c(b2, (E1.c) objK4, rVar);
            zI = rVar.i(zVar);
            objK5 = rVar.K();
            if (zI) {
                th = null;
                objK5 = new k(zVar, null);
                rVar.e0(objK5);
            } else {
                th = null;
                objK5 = new k(zVar, null);
                rVar.e0(objK5);
            }
            C0114d.e((E1.e) objK5, rVar, zVar);
            V.l lVar6 = V.l.f3043b;
            zI2 = rVar.i(zVar);
            objK6 = rVar.K();
            if (zI2) {
                objK6 = new l(zVar, 0);
                rVar.e0(objK6);
            } else {
                objK6 = new l(zVar, 0);
                rVar.e0(objK6);
            }
            V.o oVarD7 = androidx.compose.ui.layout.a.d(lVar6, (E1.c) objK6);
            zI3 = rVar.i(zVar) | rVar.g(kVar);
            objK7 = rVar.K();
            if (zI3) {
                objK7 = new m(zVar, kVar);
                rVar.e0(objK7);
            } else {
                objK7 = new m(zVar, kVar);
                rVar.e0(objK7);
            }
            h2 = (H) objK7;
            i8 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarD7);
            InterfaceC0538j.f6850e.getClass();
            aVar5 = C0537i.f6845b;
            if (rVar.a instanceof InterfaceC0116e) {
                C0114d.H();
                throw th;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(aVar5);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, h2);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            c0536h = C0537i.f6849f;
            if (rVar.f1963O) {
                B.j.m(i8, rVar, i8, c0536h);
            } else {
                B.j.m(i8, rVar, i8, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.r(z4);
            aVar3 = aVar4;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new n(b2, aVar3, c2, aVar2, i2, i3);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
