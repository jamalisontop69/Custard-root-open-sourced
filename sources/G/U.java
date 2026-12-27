package G;

import C.C0034x;
import J.C0114d;
import J.C0152w0;
import J.InterfaceC0119f0;
import J.W0;
import androidx.compose.foundation.BorderModifierNodeElement;
import p006c0.C0316s;
import p030l.AbstractC0377e;
import p030l.AbstractC0380h;
import p033m.C0416t;
import p045r.AbstractC0492o;

/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final U a = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f978b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f979c = 280;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f980d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f981e = 2;

    /* JADX WARN: Code duplicated, block: B:101:0x011b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0122  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x014b  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0150  */
    /* JADX WARN: Code duplicated, block: B:113:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x0160  */
    /* JADX WARN: Code duplicated, block: B:120:0x018b  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0206  */
    /* JADX WARN: Code duplicated, block: B:133:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x020f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x0217  */
    /* JADX WARN: Code duplicated, block: B:141:0x026f  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void a(boolean z2, boolean z3, p044q.j jVar, V.o oVar, B0 b2, p006c0.N n2, float f2, float f3, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        float f4;
        float f5;
        V.o oVar3;
        float f6;
        V.o oVar4;
        float f7;
        boolean zBooleanValue;
        long j2;
        ?? r2;
        W0 w0P;
        float f8;
        W0 w0P2;
        long j3;
        V.o oVar5;
        float f9;
        float f10;
        C0152w0 c0152w0T;
        int i5;
        int i6;
        int i7;
        rVar.W(1035477640);
        if ((i2 & 6) == 0) {
            i4 = (rVar.h(z2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.h(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.g(jVar) ? 256 : 128;
        }
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (rVar.g(b2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((196608 & i2) == 0) {
                if (rVar.g(n2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    f4 = f2;
                    int i9 = rVar.d(f4) ? 1048576 : 524288;
                    i4 |= i9;
                } else {
                    f4 = f2;
                }
                i4 |= i9;
            } else {
                f4 = f2;
            }
            if ((12582912 & i2) == 0) {
                if ((i3 & 128) == 0) {
                    f5 = f3;
                    int i10 = rVar.d(f5) ? 8388608 : 4194304;
                    i4 |= i10;
                } else {
                    f5 = f3;
                }
                i4 |= i10;
            } else {
                f5 = f3;
            }
            if ((i2 & 100663296) == 0) {
                if (rVar.g(this)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i4 |= i5;
            }
            if ((i4 & 38347923) == 38347922 || !rVar.A()) {
                rVar.R();
                if ((i2 & 1) != 0 || rVar.z()) {
                    if (i8 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        f6 = f981e;
                    } else {
                        f6 = f4;
                    }
                    if ((128 & i3) != 0) {
                        i4 &= -29360129;
                        oVar4 = oVar3;
                        f7 = f6;
                        f5 = f980d;
                    } else {
                        oVar4 = oVar3;
                        f7 = f6;
                    }
                } else {
                    rVar.P();
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                    }
                    if ((128 & i3) != 0) {
                        i4 &= -29360129;
                    }
                    oVar4 = oVar2;
                    f7 = f4;
                }
                rVar.s();
                zBooleanValue = ((Boolean) S1.a.t(jVar, rVar, (i4 >> 6) & 14).getValue()).booleanValue();
                float f11 = H.q.f1415b;
                if (!z2) {
                    j2 = b2.f842n;
                } else if (z3) {
                    j2 = b2.f843o;
                } else if (zBooleanValue) {
                    j2 = b2.f840l;
                } else {
                    j2 = b2.f841m;
                }
                if (z2) {
                    rVar.U(1023053998);
                    r2 = 0;
                    w0P = p027k.N.a(j2, AbstractC0377e.m(150, 0, null, 6), null, rVar, 48, 12);
                    rVar.r(false);
                } else {
                    r2 = 0;
                    rVar.U(1023165505);
                    w0P = C0114d.P(new C0316s(j2), rVar);
                    rVar.r(false);
                }
                W0 w2 = w0P;
                if (z2) {
                    rVar.U(1023269417);
                    if (zBooleanValue) {
                        f10 = f7;
                    } else {
                        f10 = f5;
                    }
                    p030l.n0 n0VarM = AbstractC0377e.m(150, r2, null, 6);
                    int i11 = AbstractC0380h.a;
                    w0P2 = AbstractC0380h.a(new O0.e(f10), p030l.p0.f5289c, n0VarM, "DpAnimation", null, rVar, 384);
                    rVar.r(r2);
                    f8 = f5;
                } else {
                    rVar.U(1023478388);
                    f8 = f5;
                    w0P2 = C0114d.P(new O0.e(f8), rVar);
                    rVar.r(r2);
                }
                InterfaceC0119f0 interfaceC0119f0P = C0114d.P(S1.a.b(((O0.e) w0P2.getValue()).f2383h, ((C0316s) w2.getValue()).a), rVar);
                if (!z2) {
                    j3 = b2.f835g;
                } else if (z3) {
                    j3 = b2.f836h;
                } else if (zBooleanValue) {
                    j3 = b2.f833e;
                } else {
                    j3 = b2.f834f;
                }
                W0 w0A = p027k.N.a(j3, AbstractC0377e.m(150, r2, null, 6), null, rVar, 48, 12);
                C0416t c0416t = (C0416t) interfaceC0119f0P.getValue();
                BorderModifierNodeElement borderModifierNodeElement = new BorderModifierNodeElement(c0416t.a, c0416t.f5559b, n2);
                oVar5 = oVar4;
                AbstractC0492o.a(androidx.compose.ui.draw.a.b(oVar5.g(borderModifierNodeElement), new C0034x(n2, 4, new C0(new Q(0, 0, W0.class, w0A, "value", "getValue()Ljava/lang/Object;")))), rVar, r2);
                f4 = f7;
                f9 = f8;
            } else {
                rVar.P();
                oVar5 = oVar2;
                f9 = f5;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new S(this, z2, z3, jVar, oVar5, b2, n2, f4, f9, i2, i3);
            }
        }
        i4 |= 3072;
        oVar2 = oVar;
        if ((i2 & 24576) == 0) {
            if (rVar.g(b2)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i4 |= i7;
        }
        if ((196608 & i2) == 0) {
            if (rVar.g(n2)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i4 |= i6;
        }
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                f4 = f2;
                if (rVar.d(f4)) {
                }
                i4 |= i9;
            } else {
                f4 = f2;
            }
            i4 |= i9;
        } else {
            f4 = f2;
        }
        if ((12582912 & i2) == 0) {
            if ((i3 & 128) == 0) {
                f5 = f3;
                if (rVar.d(f5)) {
                }
                i4 |= i10;
            } else {
                f5 = f3;
            }
            i4 |= i10;
        } else {
            f5 = f3;
        }
        if ((i2 & 100663296) == 0) {
            if (rVar.g(this)) {
                i5 = 67108864;
            } else {
                i5 = 33554432;
            }
            i4 |= i5;
        }
        if ((i4 & 38347923) == 38347922) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    f6 = f981e;
                } else {
                    f6 = f4;
                }
                if ((128 & i3) != 0) {
                    i4 &= -29360129;
                    oVar4 = oVar3;
                    f7 = f6;
                    f5 = f980d;
                } else {
                    oVar4 = oVar3;
                    f7 = f6;
                }
            } else {
                if (i8 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    f6 = f981e;
                } else {
                    f6 = f4;
                }
                if ((128 & i3) != 0) {
                    i4 &= -29360129;
                    oVar4 = oVar3;
                    f7 = f6;
                    f5 = f980d;
                } else {
                    oVar4 = oVar3;
                    f7 = f6;
                }
            }
            rVar.s();
            zBooleanValue = ((Boolean) S1.a.t(jVar, rVar, (i4 >> 6) & 14).getValue()).booleanValue();
            float f12 = H.q.f1415b;
            if (!z2) {
                j2 = b2.f842n;
            } else if (z3) {
                j2 = b2.f843o;
            } else if (zBooleanValue) {
                j2 = b2.f840l;
            } else {
                j2 = b2.f841m;
            }
            if (z2) {
                rVar.U(1023053998);
                r2 = 0;
                w0P = p027k.N.a(j2, AbstractC0377e.m(150, 0, null, 6), null, rVar, 48, 12);
                rVar.r(false);
            } else {
                r2 = 0;
                rVar.U(1023165505);
                w0P = C0114d.P(new C0316s(j2), rVar);
                rVar.r(false);
            }
            W0 w3 = w0P;
            if (z2) {
                rVar.U(1023269417);
                if (zBooleanValue) {
                    f10 = f7;
                } else {
                    f10 = f5;
                }
                p030l.n0 n0VarM2 = AbstractC0377e.m(150, r2, null, 6);
                int i12 = AbstractC0380h.a;
                w0P2 = AbstractC0380h.a(new O0.e(f10), p030l.p0.f5289c, n0VarM2, "DpAnimation", null, rVar, 384);
                rVar.r(r2);
                f8 = f5;
            } else {
                rVar.U(1023478388);
                f8 = f5;
                w0P2 = C0114d.P(new O0.e(f8), rVar);
                rVar.r(r2);
            }
            InterfaceC0119f0 interfaceC0119f0P2 = C0114d.P(S1.a.b(((O0.e) w0P2.getValue()).f2383h, ((C0316s) w3.getValue()).a), rVar);
            if (!z2) {
                j3 = b2.f835g;
            } else if (z3) {
                j3 = b2.f836h;
            } else if (zBooleanValue) {
                j3 = b2.f833e;
            } else {
                j3 = b2.f834f;
            }
            W0 w0A2 = p027k.N.a(j3, AbstractC0377e.m(150, r2, null, 6), null, rVar, 48, 12);
            C0416t c0416t2 = (C0416t) interfaceC0119f0P2.getValue();
            BorderModifierNodeElement borderModifierNodeElement2 = new BorderModifierNodeElement(c0416t2.a, c0416t2.f5559b, n2);
            oVar5 = oVar4;
            AbstractC0492o.a(androidx.compose.ui.draw.a.b(oVar5.g(borderModifierNodeElement2), new C0034x(n2, 4, new C0(new Q(0, 0, W0.class, w0A2, "value", "getValue()Ljava/lang/Object;")))), rVar, r2);
            f4 = f7;
            f9 = f8;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    f6 = f981e;
                } else {
                    f6 = f4;
                }
                if ((128 & i3) != 0) {
                    i4 &= -29360129;
                    oVar4 = oVar3;
                    f7 = f6;
                    f5 = f980d;
                } else {
                    oVar4 = oVar3;
                    f7 = f6;
                }
            } else {
                if (i8 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    f6 = f981e;
                } else {
                    f6 = f4;
                }
                if ((128 & i3) != 0) {
                    i4 &= -29360129;
                    oVar4 = oVar3;
                    f7 = f6;
                    f5 = f980d;
                } else {
                    oVar4 = oVar3;
                    f7 = f6;
                }
            }
            rVar.s();
            zBooleanValue = ((Boolean) S1.a.t(jVar, rVar, (i4 >> 6) & 14).getValue()).booleanValue();
            float f13 = H.q.f1415b;
            if (!z2) {
                j2 = b2.f842n;
            } else if (z3) {
                j2 = b2.f843o;
            } else if (zBooleanValue) {
                j2 = b2.f840l;
            } else {
                j2 = b2.f841m;
            }
            if (z2) {
                rVar.U(1023053998);
                r2 = 0;
                w0P = p027k.N.a(j2, AbstractC0377e.m(150, 0, null, 6), null, rVar, 48, 12);
                rVar.r(false);
            } else {
                r2 = 0;
                rVar.U(1023165505);
                w0P = C0114d.P(new C0316s(j2), rVar);
                rVar.r(false);
            }
            W0 w4 = w0P;
            if (z2) {
                rVar.U(1023269417);
                if (zBooleanValue) {
                    f10 = f7;
                } else {
                    f10 = f5;
                }
                p030l.n0 n0VarM3 = AbstractC0377e.m(150, r2, null, 6);
                int i13 = AbstractC0380h.a;
                w0P2 = AbstractC0380h.a(new O0.e(f10), p030l.p0.f5289c, n0VarM3, "DpAnimation", null, rVar, 384);
                rVar.r(r2);
                f8 = f5;
            } else {
                rVar.U(1023478388);
                f8 = f5;
                w0P2 = C0114d.P(new O0.e(f8), rVar);
                rVar.r(r2);
            }
            InterfaceC0119f0 interfaceC0119f0P3 = C0114d.P(S1.a.b(((O0.e) w0P2.getValue()).f2383h, ((C0316s) w4.getValue()).a), rVar);
            if (!z2) {
                j3 = b2.f835g;
            } else if (z3) {
                j3 = b2.f836h;
            } else if (zBooleanValue) {
                j3 = b2.f833e;
            } else {
                j3 = b2.f834f;
            }
            W0 w0A3 = p027k.N.a(j3, AbstractC0377e.m(150, r2, null, 6), null, rVar, 48, 12);
            C0416t c0416t3 = (C0416t) interfaceC0119f0P3.getValue();
            BorderModifierNodeElement borderModifierNodeElement3 = new BorderModifierNodeElement(c0416t3.a, c0416t3.f5559b, n2);
            oVar5 = oVar4;
            AbstractC0492o.a(androidx.compose.ui.draw.a.b(oVar5.g(borderModifierNodeElement3), new C0034x(n2, 4, new C0(new Q(0, 0, W0.class, w0A3, "value", "getValue()Ljava/lang/Object;")))), rVar, r2);
            f4 = f7;
            f9 = f8;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new S(this, z2, z3, jVar, oVar5, b2, n2, f4, f9, i2, i3);
        }
    }

    public final void b(int i2, int i3, C.r rVar, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, E1.e eVar5, E1.e eVar6, E1.e eVar7, E1.e eVar8, E1.e eVar9, B0 b2, J.r rVar2, String str, p044q.j jVar, p045r.J j2, boolean z2, boolean z3, boolean z4) {
        int i4;
        int i5;
        p045r.J j3;
        int i6;
        p045r.J j4;
        rVar2.W(-350442135);
        if ((i2 & 6) == 0) {
            i4 = (rVar2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar2.i(eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar2.h(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar2.g(rVar) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= rVar2.g(jVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= rVar2.h(z4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= rVar2.i(eVar2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= rVar2.i(eVar3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= rVar2.i(eVar4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = (rVar2.i(eVar5) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar2.i(eVar6) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= rVar2.i(eVar7) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= rVar2.i(eVar8) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= rVar2.g(b2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= rVar2.i(eVar9) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= rVar2.g(this) ? 8388608 : 4194304;
        }
        if ((i4 & 306783379) == 306783378 && (4793491 & i5) == 4793490 && rVar2.A()) {
            rVar2.P();
            j4 = j2;
        } else {
            rVar2.R();
            if ((i2 & 1) == 0 || rVar2.z()) {
                float f2 = H.q.f1415b;
                j3 = new p045r.J(f2, f2, f2, f2);
                i6 = (-458753) & i5;
            } else {
                rVar2.P();
                i6 = i5 & (-458753);
                j3 = j2;
            }
            rVar2.s();
            int i7 = i4 << 3;
            int i8 = i4 >> 3;
            int i9 = i4 >> 9;
            int i10 = i6 << 21;
            H.q.a((i7 & 112) | 6 | (i7 & 896) | (i8 & 7168) | (i9 & 57344) | (i9 & 458752) | (i9 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192), (i4 & 896) | ((i6 >> 9) & 14) | ((i4 >> 6) & 112) | (i9 & 7168) | (i8 & 57344) | ((i6 << 6) & 3670016) | ((i6 << 3) & 29360128), rVar, eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, b2, rVar2, str, jVar, j3, z3, z2, z4);
            j4 = j3;
        }
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new T(this, str, eVar, z2, z3, rVar, jVar, z4, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, b2, j4, eVar9, i2, i3);
        }
    }
}
