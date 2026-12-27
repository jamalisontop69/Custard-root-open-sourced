package G;

import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0142r0;
import p006c0.C0316s;
import p052t0.C0542n;
import p055u0.AbstractC0596i0;

/* JADX INFO: renamed from: G.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0064b0 {
    public static final float a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1062b;

    static {
        long j2 = I.m.f1604l;
        if (!(!p031l0.c.J(j2))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        f1062b = p031l0.c.M(O0.m.c(j2) / 2, 1095216660480L & j2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02df  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:114:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0109  */
    /* JADX WARN: Code duplicated, block: B:76:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:87:0x0159  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0277  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x02bb  */
    public static final void a(String str, E1.c cVar, V.o oVar, boolean z2, boolean z3, C0.K k2, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, E1.e eVar5, E1.e eVar6, E1.e eVar7, boolean z4, C.r rVar, p066y.S s2, p066y.Q q2, boolean z5, int i2, int i3, p044q.j jVar, p006c0.N n2, B0 b2, J.r rVar2, int i4, int i5, int i6, int i7) {
        int i8;
        E1.e eVar8;
        int i9;
        E1.e eVar9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        C0096w c0096w;
        B0 b3;
        E1.e eVar10;
        p006c0.N n3;
        C.r rVar3;
        p066y.S s3;
        E1.e eVar11;
        B0 b4;
        p066y.Q q4;
        int i16;
        boolean z6;
        boolean z7;
        E1.e eVar12;
        E1.e eVar13;
        E1.e eVar14;
        E1.e eVar15;
        E1.e eVar16;
        boolean z8;
        int i17;
        p044q.j jVar2;
        C0.K k3;
        p044q.j jVar3;
        boolean z9;
        long jB;
        boolean z10;
        boolean z11;
        E1.e eVar17;
        E1.e eVar18;
        E1.e eVar19;
        E1.e eVar20;
        E1.e eVar21;
        E1.e eVar22;
        E1.e eVar23;
        boolean z12;
        C.r rVar4;
        p066y.S s4;
        p066y.Q q5;
        int i18;
        int i19;
        p044q.j jVar4;
        p006c0.N n4;
        B0 b5;
        C0.K k4;
        boolean zBooleanValue;
        long j2;
        Object objK;
        C0152w0 c0152w0T;
        rVar2.W(-1922450045);
        if ((i4 & 6) == 0) {
            i8 = (rVar2.g(str) ? 4 : 2) | i4;
        } else {
            i8 = i4;
        }
        if ((i4 & 48) == 0) {
            i8 |= rVar2.i(cVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i8 |= rVar2.g(oVar) ? 256 : 128;
        }
        int i20 = i8 | 27648;
        if ((196608 & i4) == 0) {
            i20 = 93184 | i8;
        }
        int i21 = i7 & 64;
        if (i21 == 0) {
            if ((1572864 & i4) == 0) {
                eVar8 = eVar;
                i20 |= rVar2.i(eVar8) ? 1048576 : 524288;
            }
            i9 = i7 & 128;
            if (i9 != 0) {
                i20 |= 12582912;
                eVar9 = eVar2;
            } else {
                eVar9 = eVar2;
                if ((i4 & 12582912) == 0) {
                    if (rVar2.i(eVar9)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i20 |= i10;
                }
            }
            i11 = i20 | 905969664;
            i12 = i5 | 1797558;
            if ((i5 & 12582912) == 0) {
                i12 |= rVar2.h(z5) ? 8388608 : 4194304;
            }
            if ((i5 & 100663296) == 0) {
                i12 |= 33554432;
            }
            int i22 = i12 | 805306368;
            i13 = i6 | 6;
            if ((i6 & 48) == 0) {
                i13 = i6 | 22;
            }
            i14 = i13;
            if ((i6 & 384) == 0) {
                i14 |= 128;
            }
            if ((i11 & 306783379) != 306783378 && (i22 & 306783379) == 306783378 && (i14 & 147) == 146 && rVar2.A()) {
                rVar2.P();
                z10 = z2;
                z11 = z3;
                eVar19 = eVar3;
                eVar20 = eVar4;
                eVar21 = eVar5;
                eVar22 = eVar6;
                eVar23 = eVar7;
                rVar4 = rVar;
                s4 = s2;
                q5 = q2;
                i18 = i2;
                i19 = i3;
                jVar4 = jVar;
                n4 = n2;
                b5 = b2;
                eVar18 = eVar9;
                eVar17 = eVar8;
                k4 = k2;
                z12 = z4;
            } else {
                rVar2.R();
                if ((i4 & 1) != 0 || rVar2.z()) {
                    C0.K k5 = (C0.K) rVar2.l(G0.a);
                    if (i21 != 0) {
                        eVar8 = null;
                    }
                    if (i9 != 0) {
                        eVar9 = null;
                    }
                    C.r rVar5 = I0.H.a;
                    p066y.S s5 = p066y.S.f7545g;
                    p066y.Q q6 = p066y.Q.f7539g;
                    if (z5) {
                        i15 = 1;
                    } else {
                        i15 = Integer.MAX_VALUE;
                    }
                    U u2 = U.a;
                    p006c0.N nA = u0.a(3, rVar2);
                    c0096w = (C0096w) rVar2.l(AbstractC0098y.a);
                    E1.e eVar24 = eVar9;
                    b3 = c0096w.f1277O;
                    rVar2.U(1540400102);
                    if (b3 == null) {
                        long jB2 = AbstractC0098y.b(c0096w, 18);
                        long jB3 = AbstractC0098y.b(c0096w, 18);
                        long jB4 = C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18));
                        long jB5 = AbstractC0098y.b(c0096w, 18);
                        long j3 = C0316s.f4448f;
                        b3 = new B0(jB2, jB3, jB4, jB5, j3, j3, j3, j3, AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 2), (C.h0) rVar2.l(C.i0.a), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 24), C0316s.b(0.12f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19));
                        c0096w.f1277O = b3;
                    }
                    rVar2.r(false);
                    eVar10 = eVar24;
                    n3 = nA;
                    rVar3 = rVar5;
                    s3 = s5;
                    eVar11 = eVar8;
                    b4 = b3;
                    q4 = q6;
                    i16 = i15;
                    z6 = true;
                    z7 = false;
                    eVar12 = null;
                    eVar13 = null;
                    eVar14 = null;
                    eVar15 = null;
                    eVar16 = null;
                    z8 = false;
                    i17 = 1;
                    jVar2 = null;
                    k3 = k5;
                } else {
                    rVar2.P();
                    z6 = z2;
                    z7 = z3;
                    k3 = k2;
                    eVar12 = eVar3;
                    eVar13 = eVar4;
                    eVar14 = eVar5;
                    eVar15 = eVar6;
                    eVar16 = eVar7;
                    z8 = z4;
                    rVar3 = rVar;
                    s3 = s2;
                    q4 = q2;
                    i16 = i2;
                    i17 = i3;
                    jVar2 = jVar;
                    n3 = n2;
                    eVar10 = eVar9;
                    eVar11 = eVar8;
                    b4 = b2;
                }
                rVar2.s();
                rVar2.U(30062948);
                if (jVar2 == null) {
                    objK = rVar2.K();
                    if (objK == C0132m.a) {
                        objK = new p044q.j();
                        rVar2.e0(objK);
                    }
                    jVar3 = (p044q.j) objK;
                } else {
                    jVar3 = jVar2;
                }
                z9 = false;
                rVar2.r(false);
                rVar2.U(30069058);
                jB = k3.b();
                if (jB == 16) {
                    zBooleanValue = ((Boolean) S1.a.t(jVar3, rVar2, 0).getValue()).booleanValue();
                    if (!z6) {
                        j2 = b4.f831c;
                    } else if (z8) {
                        j2 = b4.f832d;
                    } else if (zBooleanValue) {
                        j2 = b4.a;
                    } else {
                        j2 = b4.f830b;
                    }
                    jB = j2;
                    z9 = false;
                }
                rVar2.r(z9);
                C0.K k6 = k3;
                C0114d.a(C.i0.a.a(b4.f839k), R.f.b(-1886965181, new X(oVar, eVar11, (O0.b) rVar2.l(AbstractC0596i0.f7264f), z8, b4, str, cVar, z6, z7, k3.d(new C0.K(jB, 0L, null, 0L, 0, 0L, 16777214)), s3, q4, z5, i16, i17, rVar3, jVar3, eVar10, eVar12, eVar13, eVar14, eVar15, eVar16, n3), rVar2), rVar2, 56);
                z10 = z6;
                z11 = z7;
                eVar17 = eVar11;
                eVar18 = eVar10;
                eVar19 = eVar12;
                eVar20 = eVar13;
                eVar21 = eVar14;
                eVar22 = eVar15;
                eVar23 = eVar16;
                z12 = z8;
                rVar4 = rVar3;
                s4 = s3;
                q5 = q4;
                i18 = i16;
                i19 = i17;
                jVar4 = jVar2;
                n4 = n3;
                b5 = b4;
                k4 = k6;
            }
            c0152w0T = rVar2.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new Y(str, cVar, oVar, z10, z11, k4, eVar17, eVar18, eVar19, eVar20, eVar21, eVar22, eVar23, z12, rVar4, s4, q5, z5, i18, i19, jVar4, n4, b5, i4, i5, i6, i7);
            }
        }
        i20 |= 1572864;
        eVar8 = eVar;
        i9 = i7 & 128;
        if (i9 != 0) {
            i20 |= 12582912;
            eVar9 = eVar2;
        } else {
            eVar9 = eVar2;
            if ((i4 & 12582912) == 0) {
                if (rVar2.i(eVar9)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i20 |= i10;
            }
        }
        i11 = i20 | 905969664;
        i12 = i5 | 1797558;
        if ((i5 & 12582912) == 0) {
            i12 |= rVar2.h(z5) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i12 |= 33554432;
        }
        int i23 = i12 | 805306368;
        i13 = i6 | 6;
        if ((i6 & 48) == 0) {
            i13 = i6 | 22;
        }
        i14 = i13;
        if ((i6 & 384) == 0) {
            i14 |= 128;
        }
        if ((i11 & 306783379) != 306783378) {
            rVar2.R();
            if ((i4 & 1) != 0) {
                C0.K k7 = (C0.K) rVar2.l(G0.a);
                if (i21 != 0) {
                    eVar8 = null;
                }
                if (i9 != 0) {
                    eVar9 = null;
                }
                C.r rVar6 = I0.H.a;
                p066y.S s6 = p066y.S.f7545g;
                p066y.Q q7 = p066y.Q.f7539g;
                if (z5) {
                    i15 = 1;
                } else {
                    i15 = Integer.MAX_VALUE;
                }
                U u3 = U.a;
                p006c0.N nA2 = u0.a(3, rVar2);
                c0096w = (C0096w) rVar2.l(AbstractC0098y.a);
                E1.e eVar25 = eVar9;
                b3 = c0096w.f1277O;
                rVar2.U(1540400102);
                if (b3 == null) {
                    long jB6 = AbstractC0098y.b(c0096w, 18);
                    long jB7 = AbstractC0098y.b(c0096w, 18);
                    long jB8 = C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18));
                    long jB9 = AbstractC0098y.b(c0096w, 18);
                    long j4 = C0316s.f4448f;
                    b3 = new B0(jB6, jB7, jB8, jB9, j4, j4, j4, j4, AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 2), (C.h0) rVar2.l(C.i0.a), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 24), C0316s.b(0.12f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19));
                    c0096w.f1277O = b3;
                }
                rVar2.r(false);
                eVar10 = eVar25;
                n3 = nA2;
                rVar3 = rVar6;
                s3 = s6;
                eVar11 = eVar8;
                b4 = b3;
                q4 = q7;
                i16 = i15;
                z6 = true;
                z7 = false;
                eVar12 = null;
                eVar13 = null;
                eVar14 = null;
                eVar15 = null;
                eVar16 = null;
                z8 = false;
                i17 = 1;
                jVar2 = null;
                k3 = k7;
            } else {
                C0.K k8 = (C0.K) rVar2.l(G0.a);
                if (i21 != 0) {
                    eVar8 = null;
                }
                if (i9 != 0) {
                    eVar9 = null;
                }
                C.r rVar7 = I0.H.a;
                p066y.S s7 = p066y.S.f7545g;
                p066y.Q q8 = p066y.Q.f7539g;
                if (z5) {
                    i15 = 1;
                } else {
                    i15 = Integer.MAX_VALUE;
                }
                U u4 = U.a;
                p006c0.N nA3 = u0.a(3, rVar2);
                c0096w = (C0096w) rVar2.l(AbstractC0098y.a);
                E1.e eVar26 = eVar9;
                b3 = c0096w.f1277O;
                rVar2.U(1540400102);
                if (b3 == null) {
                    long jB10 = AbstractC0098y.b(c0096w, 18);
                    long jB11 = AbstractC0098y.b(c0096w, 18);
                    long jB12 = C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18));
                    long jB13 = AbstractC0098y.b(c0096w, 18);
                    long j5 = C0316s.f4448f;
                    b3 = new B0(jB10, jB11, jB12, jB13, j5, j5, j5, j5, AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 2), (C.h0) rVar2.l(C.i0.a), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 24), C0316s.b(0.12f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19));
                    c0096w.f1277O = b3;
                }
                rVar2.r(false);
                eVar10 = eVar26;
                n3 = nA3;
                rVar3 = rVar7;
                s3 = s7;
                eVar11 = eVar8;
                b4 = b3;
                q4 = q8;
                i16 = i15;
                z6 = true;
                z7 = false;
                eVar12 = null;
                eVar13 = null;
                eVar14 = null;
                eVar15 = null;
                eVar16 = null;
                z8 = false;
                i17 = 1;
                jVar2 = null;
                k3 = k8;
            }
            rVar2.s();
            rVar2.U(30062948);
            if (jVar2 == null) {
                objK = rVar2.K();
                if (objK == C0132m.a) {
                    objK = new p044q.j();
                    rVar2.e0(objK);
                }
                jVar3 = (p044q.j) objK;
            } else {
                jVar3 = jVar2;
            }
            z9 = false;
            rVar2.r(false);
            rVar2.U(30069058);
            jB = k3.b();
            if (jB == 16) {
                zBooleanValue = ((Boolean) S1.a.t(jVar3, rVar2, 0).getValue()).booleanValue();
                if (!z6) {
                    j2 = b4.f831c;
                } else if (z8) {
                    j2 = b4.f832d;
                } else if (zBooleanValue) {
                    j2 = b4.a;
                } else {
                    j2 = b4.f830b;
                }
                jB = j2;
                z9 = false;
            }
            rVar2.r(z9);
            C0.K k9 = k3;
            C0114d.a(C.i0.a.a(b4.f839k), R.f.b(-1886965181, new X(oVar, eVar11, (O0.b) rVar2.l(AbstractC0596i0.f7264f), z8, b4, str, cVar, z6, z7, k3.d(new C0.K(jB, 0L, null, 0L, 0, 0L, 16777214)), s3, q4, z5, i16, i17, rVar3, jVar3, eVar10, eVar12, eVar13, eVar14, eVar15, eVar16, n3), rVar2), rVar2, 56);
            z10 = z6;
            z11 = z7;
            eVar17 = eVar11;
            eVar18 = eVar10;
            eVar19 = eVar12;
            eVar20 = eVar13;
            eVar21 = eVar14;
            eVar22 = eVar15;
            eVar23 = eVar16;
            z12 = z8;
            rVar4 = rVar3;
            s4 = s3;
            q5 = q4;
            i18 = i16;
            i19 = i17;
            jVar4 = jVar2;
            n4 = n3;
            b5 = b4;
            k4 = k9;
        } else {
            rVar2.R();
            if ((i4 & 1) != 0) {
                C0.K k10 = (C0.K) rVar2.l(G0.a);
                if (i21 != 0) {
                    eVar8 = null;
                }
                if (i9 != 0) {
                    eVar9 = null;
                }
                C.r rVar8 = I0.H.a;
                p066y.S s8 = p066y.S.f7545g;
                p066y.Q q9 = p066y.Q.f7539g;
                if (z5) {
                    i15 = 1;
                } else {
                    i15 = Integer.MAX_VALUE;
                }
                U u5 = U.a;
                p006c0.N nA4 = u0.a(3, rVar2);
                c0096w = (C0096w) rVar2.l(AbstractC0098y.a);
                E1.e eVar27 = eVar9;
                b3 = c0096w.f1277O;
                rVar2.U(1540400102);
                if (b3 == null) {
                    long jB14 = AbstractC0098y.b(c0096w, 18);
                    long jB15 = AbstractC0098y.b(c0096w, 18);
                    long jB16 = C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18));
                    long jB17 = AbstractC0098y.b(c0096w, 18);
                    long j6 = C0316s.f4448f;
                    b3 = new B0(jB14, jB15, jB16, jB17, j6, j6, j6, j6, AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 2), (C.h0) rVar2.l(C.i0.a), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 24), C0316s.b(0.12f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19));
                    c0096w.f1277O = b3;
                }
                rVar2.r(false);
                eVar10 = eVar27;
                n3 = nA4;
                rVar3 = rVar8;
                s3 = s8;
                eVar11 = eVar8;
                b4 = b3;
                q4 = q9;
                i16 = i15;
                z6 = true;
                z7 = false;
                eVar12 = null;
                eVar13 = null;
                eVar14 = null;
                eVar15 = null;
                eVar16 = null;
                z8 = false;
                i17 = 1;
                jVar2 = null;
                k3 = k10;
            } else {
                C0.K k11 = (C0.K) rVar2.l(G0.a);
                if (i21 != 0) {
                    eVar8 = null;
                }
                if (i9 != 0) {
                    eVar9 = null;
                }
                C.r rVar9 = I0.H.a;
                p066y.S s9 = p066y.S.f7545g;
                p066y.Q q10 = p066y.Q.f7539g;
                if (z5) {
                    i15 = 1;
                } else {
                    i15 = Integer.MAX_VALUE;
                }
                U u6 = U.a;
                p006c0.N nA5 = u0.a(3, rVar2);
                c0096w = (C0096w) rVar2.l(AbstractC0098y.a);
                E1.e eVar28 = eVar9;
                b3 = c0096w.f1277O;
                rVar2.U(1540400102);
                if (b3 == null) {
                    long jB18 = AbstractC0098y.b(c0096w, 18);
                    long jB19 = AbstractC0098y.b(c0096w, 18);
                    long jB110 = C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18));
                    long jB111 = AbstractC0098y.b(c0096w, 18);
                    long j7 = C0316s.f4448f;
                    b3 = new B0(jB18, jB19, jB110, jB111, j7, j7, j7, j7, AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 2), (C.h0) rVar2.l(C.i0.a), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 24), C0316s.b(0.12f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 26), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)), AbstractC0098y.b(c0096w, 2), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), AbstractC0098y.b(c0096w, 19), C0316s.b(0.38f, AbstractC0098y.b(c0096w, 19)), AbstractC0098y.b(c0096w, 19));
                    c0096w.f1277O = b3;
                }
                rVar2.r(false);
                eVar10 = eVar28;
                n3 = nA5;
                rVar3 = rVar9;
                s3 = s9;
                eVar11 = eVar8;
                b4 = b3;
                q4 = q10;
                i16 = i15;
                z6 = true;
                z7 = false;
                eVar12 = null;
                eVar13 = null;
                eVar14 = null;
                eVar15 = null;
                eVar16 = null;
                z8 = false;
                i17 = 1;
                jVar2 = null;
                k3 = k11;
            }
            rVar2.s();
            rVar2.U(30062948);
            if (jVar2 == null) {
                objK = rVar2.K();
                if (objK == C0132m.a) {
                    objK = new p044q.j();
                    rVar2.e0(objK);
                }
                jVar3 = (p044q.j) objK;
            } else {
                jVar3 = jVar2;
            }
            z9 = false;
            rVar2.r(false);
            rVar2.U(30069058);
            jB = k3.b();
            if (jB == 16) {
                zBooleanValue = ((Boolean) S1.a.t(jVar3, rVar2, 0).getValue()).booleanValue();
                if (!z6) {
                    j2 = b4.f831c;
                } else if (z8) {
                    j2 = b4.f832d;
                } else if (zBooleanValue) {
                    j2 = b4.a;
                } else {
                    j2 = b4.f830b;
                }
                jB = j2;
                z9 = false;
            }
            rVar2.r(z9);
            C0.K k12 = k3;
            C0114d.a(C.i0.a.a(b4.f839k), R.f.b(-1886965181, new X(oVar, eVar11, (O0.b) rVar2.l(AbstractC0596i0.f7264f), z8, b4, str, cVar, z6, z7, k3.d(new C0.K(jB, 0L, null, 0L, 0, 0L, 16777214)), s3, q4, z5, i16, i17, rVar3, jVar3, eVar10, eVar12, eVar13, eVar14, eVar15, eVar16, n3), rVar2), rVar2, 56);
            z10 = z6;
            z11 = z7;
            eVar17 = eVar11;
            eVar18 = eVar10;
            eVar19 = eVar12;
            eVar20 = eVar13;
            eVar21 = eVar14;
            eVar22 = eVar15;
            eVar23 = eVar16;
            z12 = z8;
            rVar4 = rVar3;
            s4 = s3;
            q5 = q4;
            i18 = i16;
            i19 = i17;
            jVar4 = jVar2;
            n4 = n3;
            b5 = b4;
            k4 = k12;
        }
        c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new Y(str, cVar, oVar, z10, z11, k4, eVar17, eVar18, eVar19, eVar20, eVar21, eVar22, eVar23, z12, rVar4, s4, q5, z5, i18, i19, jVar4, n4, b5, i4, i5, i6, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    public static final void b(E1.e eVar, R.a aVar, R.a aVar2, R.a aVar3, R.a aVar4, R.a aVar5, R.a aVar6, boolean z2, float f2, E1.c cVar, R.a aVar7, R.a aVar8, p045r.J j2, J.r rVar, int i2, int i3) {
        int i4;
        int i5;
        p045r.J j3;
        ?? r3;
        C0542n c0542n;
        boolean z3;
        V.l lVar = V.l.f3043b;
        rVar.W(1408290209);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.i(eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.i(aVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.i(aVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.i(aVar3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= rVar.i(aVar4) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= rVar.i(aVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= rVar.i(aVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= rVar.h(z2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= rVar.d(f2) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = (rVar.i(cVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar.i(aVar7) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= rVar.i(aVar8) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            j3 = j2;
            i5 |= rVar.g(j3) ? 2048 : 1024;
        } else {
            j3 = j2;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            boolean z4 = ((i5 & 14) == 4) | ((234881024 & i4) == 67108864) | ((1879048192 & i4) == 536870912) | ((i5 & 7168) == 2048);
            Object objK = rVar.K();
            if (z4 || objK == C0132m.a) {
                objK = new C0070e0(cVar, z2, f2, j3);
                rVar.e0(objK);
            }
            C0070e0 c0070e0 = (C0070e0) objK;
            O0.k kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
            int i6 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0190: INVOKE (r10v1 'oVarD' V.o) = (r52v0 'rVar' J.r), (r23v0 ?? I:??[OBJECT, ARRAY]) STATIC call: V.a.d(J.r, V.o):V.o A[DECLARE_VAR, MD:(J.r, V.o):V.o (m)] in method: G.b0.b(E1.e, R.a, R.a, R.a, R.a, R.a, R.a, boolean, float, E1.c, R.a, R.a, r.J, J.r, int, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1495
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: G.AbstractC0064b0.b(E1.e, R.a, R.a, R.a, R.a, R.a, R.a, boolean, float, E1.c, R.a, R.a, r.J, J.r, int, int):void");
        }

        public static final int c(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f2, long j2, float f3, p045r.J j3) {
            int[] iArr = {i8, i4, i5, H1.a.L(f2, i7, 0)};
            for (int i10 = 0; i10 < 4; i10++) {
                i6 = Math.max(i6, iArr[i10]);
            }
            float f4 = j3.f6153b * f3;
            return Math.max(O0.a.i(j2), Math.max(i2, Math.max(i3, H1.a.O(H1.a.K(f4, Math.max(f4, i7 / 2.0f), f2) + i6 + (j3.f6155d * f3)))) + i9);
        }

        public static final int d(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2, long j2, float f3, p045r.J j3) {
            int i9 = i4 + i5;
            int iMax = Math.max(i6 + i9, Math.max(i8 + i9, H1.a.L(f2, i7, 0))) + i2 + i3;
            O0.k kVar = O0.k.f2388h;
            return Math.max(iMax, Math.max(H1.a.O((i7 + ((j3.b(kVar) + j3.a(kVar)) * f3)) * f2), O0.a.j(j2)));
        }

        public static final int e(boolean z2, int i2, int i3, p046r0.P p, p046r0.P p2) {
            if (z2) {
                i3 = Math.round((1 + 0.0f) * ((i2 - p2.f6275i) / 2.0f));
            }
            return Math.max(i3, H.q.e(p) / 2);
        }
    }
