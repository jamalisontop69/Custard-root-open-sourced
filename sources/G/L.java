package G;

import J.C0132m;
import J.C0152w0;
import p006c0.C0310l;
import p006c0.C0311m;
import p006c0.C0316s;
import p019h0.AbstractC0337b;
import p019h0.C0341f;
import p045r.AbstractC0492o;
import p046r0.C0513k;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final V.o a;

    static {
        V.l lVar = V.l.f3043b;
        float f2 = I.g.a;
        a = androidx.compose.foundation.layout.d.g(lVar, I.g.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void a(C0341f c0341f, String str, V.o oVar, long j2, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        long j3;
        V.o oVar3;
        V.o oVar4;
        long j4;
        V.o oVar5;
        long j5;
        C0152w0 c0152w0T;
        rVar.W(-126890956);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(c0341f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.g(str) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    j3 = j2;
                    int i6 = rVar.f(j3) ? 2048 : 1024;
                    i4 |= i6;
                } else {
                    j3 = j2;
                }
                i4 |= i6;
            } else {
                j3 = j2;
            }
            if ((i4 & 1171) == 1170 || !rVar.A()) {
                rVar.R();
                if ((i2 & 1) != 0 || rVar.z()) {
                    if (i5 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        oVar4 = oVar3;
                        j4 = ((C0316s) rVar.l(A.a)).a;
                    } else {
                        oVar4 = oVar3;
                    }
                    rVar.s();
                    b(AbstractC0337b.c(c0341f, rVar), str, oVar4, j4, rVar, (i4 & 112) | 8 | (i4 & 896) | (i4 & 7168));
                    oVar5 = oVar4;
                    j5 = j4;
                } else {
                    rVar.P();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    oVar4 = oVar2;
                }
                j4 = j3;
                rVar.s();
                b(AbstractC0337b.c(c0341f, rVar), str, oVar4, j4, rVar, (i4 & 112) | 8 | (i4 & 896) | (i4 & 7168));
                oVar5 = oVar4;
                j5 = j4;
            } else {
                rVar.P();
                oVar5 = oVar2;
                j5 = j3;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new J(c0341f, str, oVar5, j5, i2, i3);
            }
        }
        i4 |= 384;
        oVar2 = oVar;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                j3 = j2;
                if (rVar.f(j3)) {
                }
                i4 |= i6;
            } else {
                j3 = j2;
            }
            i4 |= i6;
        } else {
            j3 = j2;
        }
        if ((i4 & 1171) == 1170) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i5 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    oVar4 = oVar3;
                    j4 = ((C0316s) rVar.l(A.a)).a;
                } else {
                    oVar4 = oVar3;
                    j4 = j3;
                }
            } else {
                if (i5 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    oVar4 = oVar3;
                    j4 = ((C0316s) rVar.l(A.a)).a;
                } else {
                    oVar4 = oVar3;
                    j4 = j3;
                }
            }
            rVar.s();
            b(AbstractC0337b.c(c0341f, rVar), str, oVar4, j4, rVar, (i4 & 112) | 8 | (i4 & 896) | (i4 & 7168));
            oVar5 = oVar4;
            j5 = j4;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i5 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    oVar4 = oVar3;
                    j4 = ((C0316s) rVar.l(A.a)).a;
                } else {
                    oVar4 = oVar3;
                    j4 = j3;
                }
            } else {
                if (i5 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    oVar4 = oVar3;
                    j4 = ((C0316s) rVar.l(A.a)).a;
                } else {
                    oVar4 = oVar3;
                    j4 = j3;
                }
            }
            rVar.s();
            b(AbstractC0337b.c(c0341f, rVar), str, oVar4, j4, rVar, (i4 & 112) | 8 | (i4 & 896) | (i4 & 7168));
            oVar5 = oVar4;
            j5 = j4;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new J(c0341f, str, oVar5, j5, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    public static final void b(p019h0.I i2, String str, V.o oVar, long j2, J.r rVar, int i3) {
        int i4;
        boolean z2;
        V.o oVarA;
        rVar.W(-2142239481);
        if ((i3 & 6) == 0) {
            i4 = (rVar.i(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.f(j2) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            rVar.R();
            if ((i3 & 1) != 0 && !rVar.z()) {
                rVar.P();
            }
            rVar.s();
            boolean z3 = (((i4 & 7168) ^ 3072) > 2048 && rVar.f(j2)) || (i4 & 3072) == 2048;
            Object objK = rVar.K();
            J.Z z4 = C0132m.a;
            if (z3 || objK == z4) {
                objK = C0316s.c(j2, C0316s.f4449g) ? null : new C0310l(j2, 5, C0311m.a.a(j2, 5));
                rVar.e0(objK);
            }
            C0310l c0310l = (C0310l) objK;
            rVar.U(-2144891392);
            V.o oVar2 = V.l.f3043b;
            if (str != null) {
                boolean z5 = (i4 & 112) == 32;
                Object objK2 = rVar.K();
                if (z5 || objK2 == z4) {
                    objK2 = new A0.k(str, 2);
                    rVar.e0(objK2);
                }
                z2 = false;
                oVarA = A0.j.a(oVar2, false, (E1.c) objK2);
            } else {
                z2 = false;
                oVarA = oVar2;
            }
            rVar.r(z2);
            if (p003b0.f.a(i2.d(), 9205357640488583168L)) {
                oVar2 = a;
            } else {
                long jD = i2.d();
                if (Float.isInfinite(p003b0.f.d(jD)) && Float.isInfinite(p003b0.f.b(jD))) {
                    oVar2 = a;
                }
            }
            AbstractC0492o.a(androidx.compose.ui.draw.a.d(0.0f, 22, null, oVar.g(oVar2), c0310l, i2, C0513k.a).g(oVarA), rVar, 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new K(i2, str, oVar, j2, i3);
        }
    }
}
