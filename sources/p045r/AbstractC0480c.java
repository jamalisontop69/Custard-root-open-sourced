package p045r;

import E1.e;
import F1.j;
import G.C0081k;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.r;
import R.a;
import V.b;
import V.c;
import V.o;
import java.util.List;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p046r0.V;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: r.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0480c {
    public static final C0479b a = new C0479b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0479b f6201b = new C0479b(1);

    public static final void a(o oVar, c cVar, boolean z2, a aVar, r rVar, int i2) {
        int i3;
        rVar.W(1781813501);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 432;
        if ((i2 & 3072) == 0) {
            i4 |= rVar.i(aVar) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            cVar = b.f3021h;
            z2 = false;
            H hE = AbstractC0492o.e(cVar, false);
            boolean zG = ((i4 & 7168) == 2048) | rVar.g(hE);
            Object objK = rVar.K();
            if (zG || objK == C0132m.a) {
                objK = new C0081k(hE, 6, aVar);
                rVar.e0(objK);
            }
            V.b(oVar, (e) objK, rVar, i4 & 14);
        }
        c cVar2 = cVar;
        boolean z3 = z2;
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0496t(oVar, cVar2, z3, aVar, i2);
        }
    }

    public static final void b(r rVar, o oVar) {
        C0491n c0491n = C0491n.f6220c;
        int i2 = rVar.f1964P;
        o oVarD = V.a.d(rVar, oVar);
        InterfaceC0142r0 interfaceC0142r0N = rVar.n();
        InterfaceC0538j.f6850e.getClass();
        C0542n c0542n = C0537i.f6845b;
        if (!(rVar.a instanceof InterfaceC0116e)) {
            C0114d.H();
            throw null;
        }
        rVar.Y();
        if (rVar.f1963O) {
            rVar.m(c0542n);
        } else {
            rVar.h0();
        }
        C0114d.T(C0537i.f6848e, rVar, c0491n);
        C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
        C0114d.T(C0537i.f6846c, rVar, oVarD);
        C0536h c0536h = C0537i.f6849f;
        if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i2))) {
            B.j.m(i2, rVar, i2, c0536h);
        }
        rVar.r(true);
    }

    public static final M c(G g2) {
        Object objN = g2.N();
        if (objN instanceof M) {
            return (M) objN;
        }
        return null;
    }

    public static final float d(M m2) {
        if (m2 != null) {
            return m2.a;
        }
        return 0.0f;
    }

    public static I e(L l2, int i2, int i3, int i4, int i5, int i6, J j2, List list, P[] pArr, int i7) throws Throwable {
        int i8;
        int[] iArr;
        String str;
        float f2;
        String str2;
        String str3;
        String str4;
        long j3;
        int i9;
        int i10;
        L l3;
        int i11;
        int i12;
        int iT;
        int i13;
        long j4;
        boolean z2;
        int i14 = i7;
        long j5 = i6;
        int[] iArr2 = new int[i14];
        float f3 = 0.0f;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int iMin = 0;
        int i18 = 0;
        while (i15 < i14) {
            G g2 = (G) list.get(i15);
            float fD = d(c(g2));
            if (fD > 0.0f) {
                f3 += fD;
                i16++;
                j5 = j5;
            } else {
                int i19 = i4 - i17;
                P pE = pArr[i15];
                if (pE == null) {
                    pE = g2.e(l2.j(0, i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i19 < 0 ? 0 : i19, i5, false));
                } else {
                    j5 = j5;
                }
                P p = pE;
                int i20 = l2.i(p);
                int iE = l2.e(p);
                iArr2[i15] = i20;
                int i21 = i19 - i20;
                if (i21 < 0) {
                    i21 = 0;
                }
                iMin = Math.min(i6, i21);
                i17 += i20 + iMin;
                int iMax = Math.max(i18, iE);
                pArr[i15] = p;
                i18 = iMax;
            }
            i15++;
            i14 = i7;
            j5 = j5;
        }
        long j6 = j5;
        int i22 = i18;
        if (i16 == 0) {
            i12 = i17 - iMin;
            i9 = i2;
            l3 = l2;
            i10 = i22;
            iArr = iArr2;
            i11 = 0;
            iT = 0;
        } else {
            int i23 = i4 != Integer.MAX_VALUE ? i4 : i2;
            long j7 = j6 * ((long) (i16 - 1));
            long j8 = ((long) (i23 - i17)) - j7;
            if (j8 < 0) {
                j8 = 0;
            }
            float f4 = j8 / f3;
            long jRound = j8;
            int i24 = 0;
            while (true) {
                i8 = i22;
                iArr = iArr2;
                str = "weightedSize ";
                f2 = f3;
                str2 = "weightChildrenCount ";
                str3 = "totalWeight ";
                str4 = "arrangementSpacingPx ";
                j3 = j8;
                if (i24 >= i7) {
                    break;
                }
                float fD2 = d(c((G) list.get(i24)));
                long j9 = j7;
                float f5 = f4 * fD2;
                try {
                    jRound -= (long) Math.round(f5);
                    i24++;
                    i22 = i8;
                    iArr2 = iArr;
                    f3 = f2;
                    j8 = j3;
                    j7 = j9;
                } catch (IllegalArgumentException e2) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i4 + "mainAxisMin " + i2 + "targetSpace " + i23 + "arrangementSpacingPx " + j6 + "weightChildrenCount " + i16 + "fixedSpace " + i17 + "arrangementSpacingTotal " + j9 + "remainingToTarget " + j3 + str3 + f2 + "weightUnitSpace " + f4 + "itemWeight " + fD2 + str + f5).initCause(e2);
                }
            }
            i9 = i2;
            long j10 = j7;
            long j11 = j6;
            String str5 = "weightUnitSpace ";
            long j12 = j3;
            String str6 = "remainingToTarget ";
            String str7 = "fixedSpace ";
            int i25 = i17;
            int i26 = 0;
            int i27 = 0;
            String str8 = "arrangementSpacingTotal ";
            i10 = i8;
            while (i26 < i7) {
                if (pArr[i26] == null) {
                    G g3 = (G) list.get(i26);
                    M mC = c(g3);
                    int i28 = i16;
                    float fD3 = d(mC);
                    if (fD3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    String str9 = str2;
                    int iSignum = Long.signum(jRound);
                    long j13 = j11;
                    jRound -= (long) iSignum;
                    float f6 = f4 * fD3;
                    int iMax2 = Math.max(0, Math.round(f6) + iSignum);
                    if (mC != null) {
                        try {
                            z2 = mC.f6157b;
                        } catch (IllegalArgumentException e3) {
                            e = e3;
                            f4 = f4;
                            str4 = str4;
                            fD3 = fD3;
                            str6 = str6;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i4 + "mainAxisMin " + i9 + "targetSpace " + i23 + str4 + j13 + str9 + i28 + str7 + i25 + str8 + j10 + str6 + j12 + str3 + f2 + str5 + f4 + "weight " + fD3 + str + f6 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                        }
                    } else {
                        z2 = true;
                    }
                    try {
                        P pE2 = g3.e(l2.j((!z2 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i5, true));
                        int i29 = l2.i(pE2);
                        int iE2 = l2.e(pE2);
                        iArr[i26] = i29;
                        i27 += i29;
                        int iMax3 = Math.max(i10, iE2);
                        pArr[i26] = pE2;
                        i10 = iMax3;
                        i13 = i28;
                        str2 = str9;
                        j4 = j13;
                        str4 = str4;
                    } catch (IllegalArgumentException e4) {
                        e = e4;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i4 + "mainAxisMin " + i9 + "targetSpace " + i23 + str4 + j13 + str9 + i28 + str7 + i25 + str8 + j10 + str6 + j12 + str3 + f2 + str5 + f4 + "weight " + fD3 + str + f6 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                    }
                } else {
                    i13 = i16;
                    str6 = str6;
                    j4 = j11;
                }
                i26++;
                i16 = i13;
                j10 = j10;
                j12 = j12;
                str = str;
                str5 = str5;
                str3 = str3;
                str7 = str7;
                f2 = f2;
                j11 = j4;
                str6 = str6;
                i25 = i25;
                f4 = f4;
                str8 = str8;
            }
            l3 = l2;
            int i30 = i25;
            i11 = 0;
            i12 = i30;
            iT = K1.j.t((int) (((long) i27) + j10), 0, i4 - i30);
        }
        int i31 = iT + i12;
        if (i31 < 0) {
            i31 = i11;
        }
        int iMax4 = Math.max(i31, i9);
        int iMax5 = Math.max(i10, Math.max(i3, i11));
        int[] iArr3 = new int[i7];
        for (int i32 = i11; i32 < i7; i32++) {
            iArr3[i32] = i11;
        }
        l3.b(iMax4, iArr, iArr3, j2);
        return l2.h(pArr, j2, iArr3, iMax4, iMax5);
    }

    public static final F f(X0.c cVar) {
        return new F(cVar.a, cVar.f3278b, cVar.f3279c, cVar.f3280d);
    }
}
