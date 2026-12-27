package H;

import A.I;
import C.H;
import C0.C0043g;
import C0.K;
import G.A;
import G.AbstractC0064b0;
import G.B0;
import G.C0094u;
import G.M0;
import G.N0;
import I0.G;
import I0.s;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.InterfaceC0119f0;
import J.W0;
import J.Z;
import M1.C0183q;
import p006c0.C0316s;
import p027k.C0357c;
import p030l.AbstractC0377e;
import p030l.C;
import p030l.h0;
import p030l.k0;
import p030l.m0;
import p030l.n0;
import p030l.o0;
import p030l.p0;
import p045r.J;
import p046r0.C0520s;
import p046r0.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f1415b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f1420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f1421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V.o f1422i;
    public static final long a = p031l0.c.a(0, 0, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1416c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f1417d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f1418e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f1419f = 24;

    static {
        float f2 = 16;
        f1415b = f2;
        f1420g = f2;
        f1421h = f2;
        float f3 = 48;
        f1422i = androidx.compose.foundation.layout.d.a(V.l.f3043b, f3, f3);
    }

    /* JADX WARN: Code duplicated, block: B:195:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:199:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:201:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:206:0x0311  */
    /* JADX WARN: Code duplicated, block: B:208:0x0314  */
    /* JADX WARN: Code duplicated, block: B:212:0x031b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0321 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0324  */
    /* JADX WARN: Code duplicated, block: B:219:0x0340  */
    /* JADX WARN: Code duplicated, block: B:221:0x0343  */
    /* JADX WARN: Code duplicated, block: B:225:0x034a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0350 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x0353  */
    /* JADX WARN: Code duplicated, block: B:232:0x038b  */
    /* JADX WARN: Code duplicated, block: B:234:0x038e  */
    /* JADX WARN: Code duplicated, block: B:236:0x0391  */
    /* JADX WARN: Code duplicated, block: B:238:0x0395  */
    /* JADX WARN: Code duplicated, block: B:240:0x039b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x039d  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:246:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:248:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:252:0x03c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x0408  */
    /* JADX WARN: Code duplicated, block: B:258:0x040c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0426  */
    /* JADX WARN: Code duplicated, block: B:267:0x0453  */
    /* JADX WARN: Code duplicated, block: B:269:0x0458  */
    /* JADX WARN: Code duplicated, block: B:272:0x0479  */
    /* JADX WARN: Code duplicated, block: B:274:0x047d  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:281:0x0537  */
    /* JADX WARN: Code duplicated, block: B:282:0x0549  */
    /* JADX WARN: Code duplicated, block: B:285:0x0588  */
    /* JADX WARN: Code duplicated, block: B:286:0x0598  */
    /* JADX WARN: Code duplicated, block: B:294:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:297:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:298:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:304:0x0620  */
    /* JADX WARN: Code duplicated, block: B:310:0x0656  */
    /* JADX WARN: Code duplicated, block: B:313:0x066a  */
    /* JADX WARN: Code duplicated, block: B:314:0x066d  */
    /* JADX WARN: Code duplicated, block: B:317:0x068d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0691  */
    /* JADX WARN: Code duplicated, block: B:321:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:322:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:325:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:329:0x0700  */
    public static final void a(int i2, int i3, C.r rVar, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, E1.e eVar5, E1.e eVar6, E1.e eVar7, E1.e eVar8, E1.e eVar9, B0 b2, J.r rVar2, String str, p044q.j jVar, J j2, boolean z2, boolean z3, boolean z4) {
        int i4;
        int i5;
        Object g2;
        c cVar;
        long j3;
        float f2;
        int iOrdinal;
        float f3;
        int iOrdinal2;
        float f4;
        int iOrdinal3;
        float f5;
        boolean z5;
        h0 h0VarB;
        int iOrdinal4;
        float f6;
        int iOrdinal5;
        h0 h0VarB2;
        c cVar2;
        int[] iArr;
        long j4;
        p008d0.c cVarF;
        boolean zG;
        Object objK;
        c cVar3;
        long j5;
        c cVar4;
        long j6;
        h0 h0VarB3;
        p008d0.c cVarF2;
        boolean zG2;
        Object objK2;
        boolean z6;
        h0 h0VarB4;
        float fFloatValue;
        boolean z7;
        J.r rVar3;
        boolean z8;
        R.a aVarB;
        Object objK3;
        Z z9;
        h0 h0Var;
        R.a aVarB2;
        Object objK4;
        h0 h0Var2;
        boolean z10;
        R.a aVarB3;
        boolean z11;
        R.a aVarB4;
        long jB;
        R.a aVarB5;
        boolean z12;
        long jG;
        R.a aVarB6;
        boolean z13;
        long jF;
        R.a aVarB7;
        Object objE;
        InterfaceC0119f0 interfaceC0119f0;
        boolean zD;
        Object objK5;
        r rVar4 = r.f1423h;
        rVar2.W(1514469103);
        if ((i2 & 6) == 0) {
            i4 = (rVar2.g(rVar4) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar2.i(eVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar2.g(rVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar2.i(eVar2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= rVar2.i(eVar3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= rVar2.i(eVar4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= rVar2.i(eVar5) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= rVar2.i(eVar6) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= rVar2.i(eVar7) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (rVar2.i(eVar8) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar2.h(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= rVar2.h(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= rVar2.h(z4) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= rVar2.g(jVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= rVar2.g(j2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= rVar2.g(b2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= rVar2.i(eVar9) ? 8388608 : 4194304;
        }
        int i6 = i5;
        if ((i4 & 306783379) == 306783378 && (i6 & 4793491) == 4793490 && rVar2.A()) {
            rVar2.P();
        } else {
            int i7 = i4;
            boolean z14 = ((i4 & 112) == 32) | ((i4 & 7168) == 2048);
            Object objK6 = rVar2.K();
            Z z15 = C0132m.a;
            if (z14 || objK6 == z15) {
                C0043g c0043g = new C0043g(str, null, 6);
                rVar.getClass();
                g2 = new G(c0043g, s.a);
                rVar2.e0(g2);
            } else {
                g2 = objK6;
            }
            String str2 = ((G) g2).a.a;
            boolean zBooleanValue = ((Boolean) S1.a.t(jVar, rVar2, (i6 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                cVar = c.f1355h;
            } else {
                cVar = str2.length() == 0 ? c.f1356i : c.f1357j;
            }
            long jA = b2.a(z3, z4, zBooleanValue);
            M0 m2 = (M0) rVar2.l(N0.a);
            K k2 = m2.f938j;
            long jB2 = k2.b();
            long j7 = C0316s.f4449g;
            boolean zC = C0316s.c(jB2, j7);
            K k3 = m2.f940l;
            boolean z16 = (zC && !C0316s.c(k3.b(), j7)) || (!C0316s.c(k2.b(), j7) && C0316s.c(k3.b(), j7));
            long jB3 = k3.b();
            if (z16 && jB3 == 16) {
                jB3 = jA;
            }
            long jB4 = k2.b();
            long j8 = (z16 && jB4 == 16) ? jA : jB4;
            boolean z17 = eVar2 != null;
            k0 k0VarC = m0.c(cVar, "TextFieldInputState", rVar2, 48);
            o0 o0Var = p0.a;
            c cVar5 = (c) k0VarC.c();
            rVar2.U(-2036730335);
            int iOrdinal6 = cVar5.ordinal();
            float f7 = 0.0f;
            if (iOrdinal6 != 0) {
                j3 = jB3;
                if (iOrdinal6 == 1) {
                    f2 = 0.0f;
                } else if (iOrdinal6 != 2) {
                    throw new C0183q();
                }
                rVar2.r(false);
                Float fValueOf = Float.valueOf(f2);
                C0135n0 c0135n0 = k0VarC.f5261d;
                c cVar6 = (c) c0135n0.getValue();
                rVar2.U(-2036730335);
                iOrdinal = cVar6.ordinal();
                if (iOrdinal == 0) {
                    f3 = 1.0f;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C0183q();
                    }
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                rVar2.r(false);
                Float fValueOf2 = Float.valueOf(f3);
                k0VarC.f();
                rVar2.U(1276209157);
                n0 n0VarM = AbstractC0377e.m(150, 0, null, 6);
                rVar2.r(false);
                h0 h0VarB5 = m0.b(k0VarC, fValueOf, fValueOf2, n0VarM, o0Var, rVar2);
                o oVar = o.f1414i;
                c cVar7 = (c) k0VarC.c();
                rVar2.U(1435837472);
                iOrdinal2 = cVar7.ordinal();
                if (iOrdinal2 == 0) {
                    f4 = 1.0f;
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            throw new C0183q();
                        }
                    } else if (z17) {
                        f4 = 1.0f;
                    }
                    f4 = 0.0f;
                }
                rVar2.r(false);
                Float fValueOf3 = Float.valueOf(f4);
                c cVar8 = (c) c0135n0.getValue();
                rVar2.U(1435837472);
                iOrdinal3 = cVar8.ordinal();
                if (iOrdinal3 == 0) {
                    f5 = 1.0f;
                } else {
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            throw new C0183q();
                        }
                    } else if (z17) {
                        f5 = 1.0f;
                    }
                    f5 = 0.0f;
                }
                rVar2.r(false);
                z5 = z16;
                h0VarB = m0.b(k0VarC, fValueOf3, Float.valueOf(f5), (C) oVar.g(k0VarC.f(), rVar2, 0), o0Var, rVar2);
                c cVar9 = (c) k0VarC.c();
                rVar2.U(1128033978);
                iOrdinal4 = cVar9.ordinal();
                if (iOrdinal4 == 0) {
                    f6 = 1.0f;
                } else {
                    if (iOrdinal4 != 1) {
                        if (iOrdinal4 != 2) {
                            throw new C0183q();
                        }
                    } else if (z17) {
                        f6 = 0.0f;
                    }
                    f6 = 1.0f;
                }
                rVar2.r(false);
                Float fValueOf4 = Float.valueOf(f6);
                c cVar10 = (c) c0135n0.getValue();
                rVar2.U(1128033978);
                iOrdinal5 = cVar10.ordinal();
                if (iOrdinal5 == 0) {
                    f7 = 1.0f;
                } else {
                    if (iOrdinal5 != 1) {
                        if (iOrdinal5 != 2) {
                            throw new C0183q();
                        }
                    } else if (!z17) {
                    }
                    f7 = 1.0f;
                }
                rVar2.r(false);
                Float fValueOf5 = Float.valueOf(f7);
                k0VarC.f();
                rVar2.U(-1868044898);
                n0 n0VarM2 = AbstractC0377e.m(150, 0, null, 6);
                rVar2.r(false);
                h0VarB2 = m0.b(k0VarC, fValueOf4, fValueOf5, n0VarM2, o0Var, rVar2);
                cVar2 = (c) c0135n0.getValue();
                rVar2.U(-107432127);
                iArr = p.a;
                if (iArr[cVar2.ordinal()] == 1) {
                    j4 = j3;
                } else {
                    j4 = j8;
                }
                rVar2.r(false);
                cVarF = C0316s.f(j4);
                zG = rVar2.g(cVarF);
                objK = rVar2.K();
                if (zG || objK == z15) {
                    o0 o0Var2 = new o0(C0357c.f5029k, new I(cVarF, 17));
                    rVar2.e0(o0Var2);
                    objK = o0Var2;
                }
                o0 o0Var3 = (o0) objK;
                cVar3 = (c) k0VarC.c();
                rVar2.U(-107432127);
                if (iArr[cVar3.ordinal()] == 1) {
                    j5 = j3;
                } else {
                    j5 = j8;
                }
                rVar2.r(false);
                C0316s c0316s = new C0316s(j5);
                cVar4 = (c) c0135n0.getValue();
                rVar2.U(-107432127);
                if (iArr[cVar4.ordinal()] == 1) {
                    j6 = j3;
                } else {
                    j6 = j8;
                }
                rVar2.r(false);
                C0316s c0316s2 = new C0316s(j6);
                k0VarC.f();
                rVar2.U(1528582156);
                n0 n0VarM3 = AbstractC0377e.m(150, 0, null, 6);
                rVar2.r(false);
                h0VarB3 = m0.b(k0VarC, c0316s, c0316s2, n0VarM3, o0Var3, rVar2);
                rVar2.U(1023351670);
                rVar2.r(false);
                cVarF2 = C0316s.f(jA);
                zG2 = rVar2.g(cVarF2);
                objK2 = rVar2.K();
                if (zG2 || objK2 == z15) {
                    o0 o0Var4 = new o0(C0357c.f5029k, new I(cVarF2, 17));
                    rVar2.e0(o0Var4);
                    objK2 = o0Var4;
                }
                o0 o0Var5 = (o0) objK2;
                rVar2.U(1023351670);
                z6 = false;
                rVar2.r(false);
                C0316s c0316s3 = new C0316s(jA);
                rVar2.U(1023351670);
                rVar2.r(false);
                C0316s c0316s4 = new C0316s(jA);
                k0VarC.f();
                rVar2.U(-543659263);
                n0 n0VarM4 = AbstractC0377e.m(150, 0, null, 6);
                rVar2.r(false);
                h0VarB4 = m0.b(k0VarC, c0316s3, c0316s4, n0VarM4, o0Var5, rVar2);
                fFloatValue = ((Number) h0VarB5.f5249o.getValue()).floatValue();
                rVar2.U(-156998101);
                if (eVar2 == null) {
                    aVarB = null;
                    z7 = z3;
                    rVar3 = rVar2;
                    z8 = z4;
                } else {
                    z7 = z3;
                    rVar3 = rVar2;
                    z8 = z4;
                    z6 = false;
                    aVarB = R.f.b(-1236585568, new h(k2, k3, fFloatValue, h0VarB4, eVar2, z5, h0VarB3), rVar3);
                }
                rVar3.r(z6);
                long jC = b2.c(z7, z8, zBooleanValue);
                objK3 = rVar2.K();
                z9 = Z.f1892m;
                if (objK3 == z15) {
                    h0Var = h0VarB;
                    objK3 = C0114d.E(new H(h0Var, 3), z9);
                    rVar3.e0(objK3);
                } else {
                    h0Var = h0VarB;
                }
                W0 w2 = (W0) objK3;
                rVar3.U(-156965270);
                if (eVar3 == null && str2.length() == 0 && ((Boolean) w2.getValue()).booleanValue()) {
                    aVarB2 = R.f.b(-660524084, new k(h0Var, jC, k2, eVar3), rVar3);
                } else {
                    aVarB2 = null;
                }
                rVar3.r(z6);
                long jD = b2.d(z7, z8, zBooleanValue);
                objK4 = rVar2.K();
                if (objK4 == z15) {
                    h0Var2 = h0VarB2;
                    objK4 = C0114d.E(new H(h0Var2, 4), z9);
                    rVar3.e0(objK4);
                } else {
                    h0Var2 = h0VarB2;
                }
                W0 w3 = (W0) objK4;
                rVar3.U(-156940524);
                if (eVar6 == null && ((Boolean) w3.getValue()).booleanValue()) {
                    aVarB3 = R.f.b(274398694, new l(h0Var2, jD, k2, eVar6, 0), rVar3);
                    z10 = false;
                } else {
                    z10 = false;
                    aVarB3 = null;
                }
                rVar3.r(z10);
                long jE = b2.e(z7, z8, zBooleanValue);
                rVar3.U(-156921964);
                if (eVar7 == null && ((Boolean) w3.getValue()).booleanValue()) {
                    aVarB4 = R.f.b(-1526229403, new l(h0Var2, jE, k2, eVar7, 1), rVar3);
                    z11 = false;
                } else {
                    z11 = false;
                    aVarB4 = null;
                }
                rVar3.r(z11);
                jB = b2.b(z7, z8, zBooleanValue);
                rVar3.U(-156902962);
                if (eVar4 == null) {
                    z12 = false;
                    aVarB5 = null;
                } else {
                    aVarB5 = R.f.b(-130107406, new i(0, jB, eVar4), rVar3);
                    z12 = false;
                }
                rVar3.r(z12);
                jG = b2.g(z7, z8, zBooleanValue);
                rVar3.U(-156893937);
                if (eVar5 == null) {
                    z13 = false;
                    aVarB6 = null;
                } else {
                    aVarB6 = R.f.b(2079816678, new i(1, jG, eVar5), rVar3);
                    z13 = false;
                }
                rVar3.r(z13);
                jF = b2.f(z7, z8, zBooleanValue);
                rVar3.U(-156884470);
                if (eVar8 == null) {
                    aVarB7 = null;
                } else {
                    aVarB7 = R.f.b(1263707005, new C0094u(jF, k3, eVar8, 1), rVar3);
                }
                objE = B.j.e(rVar3, false, -567018607);
                if (objE == z15) {
                    objE = C0114d.M(new p003b0.f(0L), z9);
                    rVar3.e0(objE);
                }
                interfaceC0119f0 = (InterfaceC0119f0) objE;
                R.a aVarB8 = R.f.b(157291737, new g(interfaceC0119f0, j2, eVar9, 0), rVar3);
                zD = rVar3.d(fFloatValue);
                objK5 = rVar2.K();
                if (zD || objK5 == z15) {
                    objK5 = new e(fFloatValue, interfaceC0119f0);
                    rVar3.e0(objK5);
                }
                AbstractC0064b0.b(eVar, aVarB2, aVarB, aVarB5, aVarB6, aVarB3, aVarB4, z2, fFloatValue, (E1.c) objK5, aVarB8, aVarB7, j2, rVar2, ((i7 >> 3) & 112) | 6 | ((i6 << 21) & 234881024), ((i6 >> 6) & 7168) | 48);
                rVar3.r(false);
            } else {
                j3 = jB3;
            }
            f2 = 1.0f;
            rVar2.r(false);
            Float fValueOf6 = Float.valueOf(f2);
            C0135n0 c0135n1 = k0VarC.f5261d;
            c cVar11 = (c) c0135n1.getValue();
            rVar2.U(-2036730335);
            iOrdinal = cVar11.ordinal();
            if (iOrdinal == 0) {
                f3 = 1.0f;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new C0183q();
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            rVar2.r(false);
            Float fValueOf7 = Float.valueOf(f3);
            k0VarC.f();
            rVar2.U(1276209157);
            n0 n0VarM5 = AbstractC0377e.m(150, 0, null, 6);
            rVar2.r(false);
            h0 h0VarB6 = m0.b(k0VarC, fValueOf6, fValueOf7, n0VarM5, o0Var, rVar2);
            o oVar2 = o.f1414i;
            c cVar12 = (c) k0VarC.c();
            rVar2.U(1435837472);
            iOrdinal2 = cVar12.ordinal();
            if (iOrdinal2 == 0) {
                f4 = 1.0f;
            } else {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C0183q();
                    }
                } else if (z17) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            rVar2.r(false);
            Float fValueOf8 = Float.valueOf(f4);
            c cVar13 = (c) c0135n1.getValue();
            rVar2.U(1435837472);
            iOrdinal3 = cVar13.ordinal();
            if (iOrdinal3 == 0) {
                f5 = 1.0f;
            } else {
                if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        throw new C0183q();
                    }
                } else if (z17) {
                    f5 = 1.0f;
                }
                f5 = 0.0f;
            }
            rVar2.r(false);
            z5 = z16;
            h0VarB = m0.b(k0VarC, fValueOf8, Float.valueOf(f5), (C) oVar2.g(k0VarC.f(), rVar2, 0), o0Var, rVar2);
            c cVar14 = (c) k0VarC.c();
            rVar2.U(1128033978);
            iOrdinal4 = cVar14.ordinal();
            if (iOrdinal4 == 0) {
                f6 = 1.0f;
            } else {
                if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        throw new C0183q();
                    }
                } else if (z17) {
                    f6 = 0.0f;
                }
                f6 = 1.0f;
            }
            rVar2.r(false);
            Float fValueOf9 = Float.valueOf(f6);
            c cVar15 = (c) c0135n1.getValue();
            rVar2.U(1128033978);
            iOrdinal5 = cVar15.ordinal();
            if (iOrdinal5 == 0) {
                f7 = 1.0f;
            } else {
                if (iOrdinal5 != 1) {
                    if (iOrdinal5 != 2) {
                        throw new C0183q();
                    }
                } else if (!z17) {
                }
                f7 = 1.0f;
            }
            rVar2.r(false);
            Float fValueOf10 = Float.valueOf(f7);
            k0VarC.f();
            rVar2.U(-1868044898);
            n0 n0VarM6 = AbstractC0377e.m(150, 0, null, 6);
            rVar2.r(false);
            h0VarB2 = m0.b(k0VarC, fValueOf9, fValueOf10, n0VarM6, o0Var, rVar2);
            cVar2 = (c) c0135n1.getValue();
            rVar2.U(-107432127);
            iArr = p.a;
            if (iArr[cVar2.ordinal()] == 1) {
                j4 = j3;
            } else {
                j4 = j8;
            }
            rVar2.r(false);
            cVarF = C0316s.f(j4);
            zG = rVar2.g(cVarF);
            objK = rVar2.K();
            if (zG) {
                o0 o0Var6 = new o0(C0357c.f5029k, new I(cVarF, 17));
                rVar2.e0(o0Var6);
                objK = o0Var6;
            } else {
                o0 o0Var7 = new o0(C0357c.f5029k, new I(cVarF, 17));
                rVar2.e0(o0Var7);
                objK = o0Var7;
            }
            o0 o0Var8 = (o0) objK;
            cVar3 = (c) k0VarC.c();
            rVar2.U(-107432127);
            if (iArr[cVar3.ordinal()] == 1) {
                j5 = j3;
            } else {
                j5 = j8;
            }
            rVar2.r(false);
            C0316s c0316s5 = new C0316s(j5);
            cVar4 = (c) c0135n1.getValue();
            rVar2.U(-107432127);
            if (iArr[cVar4.ordinal()] == 1) {
                j6 = j3;
            } else {
                j6 = j8;
            }
            rVar2.r(false);
            C0316s c0316s6 = new C0316s(j6);
            k0VarC.f();
            rVar2.U(1528582156);
            n0 n0VarM7 = AbstractC0377e.m(150, 0, null, 6);
            rVar2.r(false);
            h0VarB3 = m0.b(k0VarC, c0316s5, c0316s6, n0VarM7, o0Var8, rVar2);
            rVar2.U(1023351670);
            rVar2.r(false);
            cVarF2 = C0316s.f(jA);
            zG2 = rVar2.g(cVarF2);
            objK2 = rVar2.K();
            if (zG2) {
                o0 o0Var9 = new o0(C0357c.f5029k, new I(cVarF2, 17));
                rVar2.e0(o0Var9);
                objK2 = o0Var9;
            } else {
                o0 o0Var10 = new o0(C0357c.f5029k, new I(cVarF2, 17));
                rVar2.e0(o0Var10);
                objK2 = o0Var10;
            }
            o0 o0Var11 = (o0) objK2;
            rVar2.U(1023351670);
            z6 = false;
            rVar2.r(false);
            C0316s c0316s7 = new C0316s(jA);
            rVar2.U(1023351670);
            rVar2.r(false);
            C0316s c0316s8 = new C0316s(jA);
            k0VarC.f();
            rVar2.U(-543659263);
            n0 n0VarM8 = AbstractC0377e.m(150, 0, null, 6);
            rVar2.r(false);
            h0VarB4 = m0.b(k0VarC, c0316s7, c0316s8, n0VarM8, o0Var11, rVar2);
            fFloatValue = ((Number) h0VarB6.f5249o.getValue()).floatValue();
            rVar2.U(-156998101);
            if (eVar2 == null) {
                aVarB = null;
                z7 = z3;
                rVar3 = rVar2;
                z8 = z4;
            } else {
                z7 = z3;
                rVar3 = rVar2;
                z8 = z4;
                z6 = false;
                aVarB = R.f.b(-1236585568, new h(k2, k3, fFloatValue, h0VarB4, eVar2, z5, h0VarB3), rVar3);
            }
            rVar3.r(z6);
            long jC2 = b2.c(z7, z8, zBooleanValue);
            objK3 = rVar2.K();
            z9 = Z.f1892m;
            if (objK3 == z15) {
                h0Var = h0VarB;
                objK3 = C0114d.E(new H(h0Var, 3), z9);
                rVar3.e0(objK3);
            } else {
                h0Var = h0VarB;
            }
            W0 w4 = (W0) objK3;
            rVar3.U(-156965270);
            if (eVar3 == null) {
                aVarB2 = null;
            } else {
                aVarB2 = null;
            }
            rVar3.r(z6);
            long jD2 = b2.d(z7, z8, zBooleanValue);
            objK4 = rVar2.K();
            if (objK4 == z15) {
                h0Var2 = h0VarB2;
                objK4 = C0114d.E(new H(h0Var2, 4), z9);
                rVar3.e0(objK4);
            } else {
                h0Var2 = h0VarB2;
            }
            W0 w5 = (W0) objK4;
            rVar3.U(-156940524);
            if (eVar6 == null) {
                z10 = false;
                aVarB3 = null;
            } else {
                z10 = false;
                aVarB3 = null;
            }
            rVar3.r(z10);
            long jE2 = b2.e(z7, z8, zBooleanValue);
            rVar3.U(-156921964);
            if (eVar7 == null) {
                z11 = false;
                aVarB4 = null;
            } else {
                z11 = false;
                aVarB4 = null;
            }
            rVar3.r(z11);
            jB = b2.b(z7, z8, zBooleanValue);
            rVar3.U(-156902962);
            if (eVar4 == null) {
                z12 = false;
                aVarB5 = null;
            } else {
                aVarB5 = R.f.b(-130107406, new i(0, jB, eVar4), rVar3);
                z12 = false;
            }
            rVar3.r(z12);
            jG = b2.g(z7, z8, zBooleanValue);
            rVar3.U(-156893937);
            if (eVar5 == null) {
                z13 = false;
                aVarB6 = null;
            } else {
                aVarB6 = R.f.b(2079816678, new i(1, jG, eVar5), rVar3);
                z13 = false;
            }
            rVar3.r(z13);
            jF = b2.f(z7, z8, zBooleanValue);
            rVar3.U(-156884470);
            if (eVar8 == null) {
                aVarB7 = null;
            } else {
                aVarB7 = R.f.b(1263707005, new C0094u(jF, k3, eVar8, 1), rVar3);
            }
            objE = B.j.e(rVar3, false, -567018607);
            if (objE == z15) {
                objE = C0114d.M(new p003b0.f(0L), z9);
                rVar3.e0(objE);
            }
            interfaceC0119f0 = (InterfaceC0119f0) objE;
            R.a aVarB9 = R.f.b(157291737, new g(interfaceC0119f0, j2, eVar9, 0), rVar3);
            zD = rVar3.d(fFloatValue);
            objK5 = rVar2.K();
            if (zD) {
                objK5 = new e(fFloatValue, interfaceC0119f0);
                rVar3.e0(objK5);
            } else {
                objK5 = new e(fFloatValue, interfaceC0119f0);
                rVar3.e0(objK5);
            }
            AbstractC0064b0.b(eVar, aVarB2, aVarB, aVarB5, aVarB6, aVarB3, aVarB4, z2, fFloatValue, (E1.c) objK5, aVarB9, aVarB7, j2, rVar2, ((i7 >> 3) & 112) | 6 | ((i6 << 21) & 234881024), ((i6 >> 6) & 7168) | 48);
            rVar3.r(false);
        }
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new m(str, eVar, rVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, z2, z3, z4, jVar, j2, b2, eVar9, i2, i3);
        }
    }

    public static final void b(long j2, K k2, E1.e eVar, J.r rVar, int i2) {
        int i3;
        rVar.W(1208685580);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(k2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(eVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            a.a(j2, k2, eVar, rVar, i3 & 1022);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new d(j2, k2, eVar, i2, 1);
        }
    }

    public static final void c(long j2, E1.e eVar, J.r rVar, int i2) {
        int i3;
        rVar.W(660142980);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(eVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            C0114d.a(A.a.a(new C0316s(j2)), eVar, rVar, (i3 & 112) | 8);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new n(j2, eVar, i2);
        }
    }

    public static final Object d(p046r0.G g2) {
        Object objN = g2.N();
        C0520s c0520s = objN instanceof C0520s ? (C0520s) objN : null;
        if (c0520s != null) {
            return c0520s.f6314u;
        }
        return null;
    }

    public static final int e(P p) {
        if (p != null) {
            return p.f6275i;
        }
        return 0;
    }

    public static final int f(P p) {
        if (p != null) {
            return p.f6274h;
        }
        return 0;
    }
}
