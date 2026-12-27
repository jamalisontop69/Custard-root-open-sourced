package G;

import F.C0060h;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.X0;
import androidx.compose.material3.MinimumInteractiveModifier;
import p006c0.C0316s;
import p030l.C0376d;
import p030l.C0386n;
import p033m.C0416t;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static final C0060h a = new C0060h(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void a(E1.a aVar, R.a aVar2, V.o oVar, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, p006c0.N n2, long j2, long j3, long j4, long j5, float f2, S0.v vVar, J.r rVar, int i2, int i3, int i4) {
        int i5;
        E1.e eVar5;
        int i6;
        int i7;
        int i8;
        int i9;
        E1.e eVar6;
        p006c0.N n3;
        float f3;
        E1.e eVar7;
        long j6;
        S0.v vVar2;
        long j7;
        long j8;
        long j9;
        V.o oVar2;
        int i10;
        V.o oVar3;
        E1.e eVar8;
        E1.e eVar9;
        p006c0.N n4;
        long j10;
        long j11;
        long j12;
        long j13;
        float f4;
        S0.v vVar3;
        C0152w0 c0152w0T;
        int i11;
        int i12;
        rVar.W(-2081346864);
        if ((i2 & 6) == 0) {
            i5 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= rVar.i(aVar2) ? 32 : 16;
        }
        int i13 = i5 | 384;
        int i14 = i4 & 8;
        if (i14 == 0) {
            if ((i2 & 3072) == 0) {
                eVar5 = eVar;
                i13 |= rVar.i(eVar5) ? 2048 : 1024;
            }
            i6 = i13 | 24576;
            if ((196608 & i2) == 0) {
                if (rVar.i(eVar3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            if ((1572864 & i2) == 0) {
                if (rVar.i(eVar4)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            if ((12582912 & i2) == 0) {
                i6 |= 4194304;
            }
            if ((100663296 & i2) == 0) {
                i6 |= 33554432;
            }
            if ((805306368 & i2) == 0) {
                i6 |= 268435456;
            }
            if ((i3 & 6) == 0) {
                i7 = i3 | 2;
            } else {
                i7 = i3;
            }
            if ((i3 & 48) == 0) {
                i7 |= 16;
            }
            i8 = i7 | 3456;
            if ((306783379 & i6) != 306783378 && (i8 & 1171) == 1170 && rVar.A()) {
                rVar.P();
                oVar3 = oVar;
                eVar9 = eVar2;
                n4 = n2;
                j10 = j2;
                j11 = j3;
                j12 = j4;
                j13 = j5;
                f4 = f2;
                vVar3 = vVar;
                eVar8 = eVar5;
            } else {
                rVar.R();
                if ((i2 & 1) != 0 || rVar.z()) {
                    V.l lVar = V.l.f3043b;
                    if (i14 != 0) {
                        eVar5 = null;
                    }
                    float f5 = AbstractC0061a.a;
                    p006c0.N nA = u0.a(I.c.a, rVar);
                    long jC = AbstractC0098y.c(38, rVar);
                    long jC2 = AbstractC0098y.c(I.c.f1501f, rVar);
                    long jC3 = AbstractC0098y.c(I.c.f1497b, rVar);
                    long jC4 = AbstractC0098y.c(I.c.f1499d, rVar);
                    i9 = i8 & (-127);
                    eVar6 = eVar5;
                    n3 = nA;
                    f3 = AbstractC0061a.a;
                    eVar7 = null;
                    j6 = jC;
                    vVar2 = new S0.v();
                    j7 = jC2;
                    j8 = jC3;
                    j9 = jC4;
                    oVar2 = lVar;
                    i10 = i6 & (-2143289345);
                } else {
                    rVar.P();
                    i10 = i6 & (-2143289345);
                    i9 = i8 & (-127);
                    oVar2 = oVar;
                    eVar7 = eVar2;
                    n3 = n2;
                    j6 = j2;
                    j7 = j3;
                    j8 = j4;
                    j9 = j5;
                    f3 = f2;
                    vVar2 = vVar;
                    eVar6 = eVar5;
                }
                rVar.s();
                AbstractC0085m.c(aVar, aVar2, oVar2, eVar6, eVar7, eVar3, eVar4, n3, j6, j7, j8, j9, f3, vVar2, rVar, i10 & 2147483646, i9 & 8190);
                oVar3 = oVar2;
                eVar8 = eVar6;
                eVar9 = eVar7;
                n4 = n3;
                j10 = j6;
                j11 = j7;
                j12 = j8;
                j13 = j9;
                f4 = f3;
                vVar3 = vVar2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0087n(aVar, aVar2, oVar3, eVar8, eVar9, eVar3, eVar4, n4, j10, j11, j12, j13, f4, vVar3, i2, i3, i4);
            }
        }
        i13 = i5 | 3456;
        eVar5 = eVar;
        i6 = i13 | 24576;
        if ((196608 & i2) == 0) {
            if (rVar.i(eVar3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i6 |= i12;
        }
        if ((1572864 & i2) == 0) {
            if (rVar.i(eVar4)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i6 |= i11;
        }
        if ((12582912 & i2) == 0) {
            i6 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i6 |= 33554432;
        }
        if ((805306368 & i2) == 0) {
            i6 |= 268435456;
        }
        if ((i3 & 6) == 0) {
            i7 = i3 | 2;
        } else {
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= 16;
        }
        i8 = i7 | 3456;
        if ((306783379 & i6) != 306783378) {
            rVar.R();
            if ((i2 & 1) != 0) {
                V.l lVar2 = V.l.f3043b;
                if (i14 != 0) {
                    eVar5 = null;
                }
                float f6 = AbstractC0061a.a;
                p006c0.N nA2 = u0.a(I.c.a, rVar);
                long jC5 = AbstractC0098y.c(38, rVar);
                long jC6 = AbstractC0098y.c(I.c.f1501f, rVar);
                long jC7 = AbstractC0098y.c(I.c.f1497b, rVar);
                long jC8 = AbstractC0098y.c(I.c.f1499d, rVar);
                i9 = i8 & (-127);
                eVar6 = eVar5;
                n3 = nA2;
                f3 = AbstractC0061a.a;
                eVar7 = null;
                j6 = jC5;
                vVar2 = new S0.v();
                j7 = jC6;
                j8 = jC7;
                j9 = jC8;
                oVar2 = lVar2;
                i10 = i6 & (-2143289345);
            } else {
                V.l lVar3 = V.l.f3043b;
                if (i14 != 0) {
                    eVar5 = null;
                }
                float f7 = AbstractC0061a.a;
                p006c0.N nA3 = u0.a(I.c.a, rVar);
                long jC9 = AbstractC0098y.c(38, rVar);
                long jC10 = AbstractC0098y.c(I.c.f1501f, rVar);
                long jC11 = AbstractC0098y.c(I.c.f1497b, rVar);
                long jC12 = AbstractC0098y.c(I.c.f1499d, rVar);
                i9 = i8 & (-127);
                eVar6 = eVar5;
                n3 = nA3;
                f3 = AbstractC0061a.a;
                eVar7 = null;
                j6 = jC9;
                vVar2 = new S0.v();
                j7 = jC10;
                j8 = jC11;
                j9 = jC12;
                oVar2 = lVar3;
                i10 = i6 & (-2143289345);
            }
            rVar.s();
            AbstractC0085m.c(aVar, aVar2, oVar2, eVar6, eVar7, eVar3, eVar4, n3, j6, j7, j8, j9, f3, vVar2, rVar, i10 & 2147483646, i9 & 8190);
            oVar3 = oVar2;
            eVar8 = eVar6;
            eVar9 = eVar7;
            n4 = n3;
            j10 = j6;
            j11 = j7;
            j12 = j8;
            j13 = j9;
            f4 = f3;
            vVar3 = vVar2;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                V.l lVar4 = V.l.f3043b;
                if (i14 != 0) {
                    eVar5 = null;
                }
                float f8 = AbstractC0061a.a;
                p006c0.N nA4 = u0.a(I.c.a, rVar);
                long jC13 = AbstractC0098y.c(38, rVar);
                long jC14 = AbstractC0098y.c(I.c.f1501f, rVar);
                long jC15 = AbstractC0098y.c(I.c.f1497b, rVar);
                long jC16 = AbstractC0098y.c(I.c.f1499d, rVar);
                i9 = i8 & (-127);
                eVar6 = eVar5;
                n3 = nA4;
                f3 = AbstractC0061a.a;
                eVar7 = null;
                j6 = jC13;
                vVar2 = new S0.v();
                j7 = jC14;
                j8 = jC15;
                j9 = jC16;
                oVar2 = lVar4;
                i10 = i6 & (-2143289345);
            } else {
                V.l lVar5 = V.l.f3043b;
                if (i14 != 0) {
                    eVar5 = null;
                }
                float f9 = AbstractC0061a.a;
                p006c0.N nA5 = u0.a(I.c.a, rVar);
                long jC17 = AbstractC0098y.c(38, rVar);
                long jC18 = AbstractC0098y.c(I.c.f1501f, rVar);
                long jC19 = AbstractC0098y.c(I.c.f1497b, rVar);
                long jC110 = AbstractC0098y.c(I.c.f1499d, rVar);
                i9 = i8 & (-127);
                eVar6 = eVar5;
                n3 = nA5;
                f3 = AbstractC0061a.a;
                eVar7 = null;
                j6 = jC17;
                vVar2 = new S0.v();
                j7 = jC18;
                j8 = jC19;
                j9 = jC110;
                oVar2 = lVar5;
                i10 = i6 & (-2143289345);
            }
            rVar.s();
            AbstractC0085m.c(aVar, aVar2, oVar2, eVar6, eVar7, eVar3, eVar4, n3, j6, j7, j8, j9, f3, vVar2, rVar, i10 & 2147483646, i9 & 8190);
            oVar3 = oVar2;
            eVar8 = eVar6;
            eVar9 = eVar7;
            n4 = n3;
            j10 = j6;
            j11 = j7;
            j12 = j8;
            j13 = j9;
            f4 = f3;
            vVar3 = vVar2;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0087n(aVar, aVar2, oVar3, eVar8, eVar9, eVar3, eVar4, n4, j10, j11, j12, j13, f4, vVar3, i2, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x0147  */
    /* JADX WARN: Code duplicated, block: B:123:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0175  */
    /* JADX WARN: Code duplicated, block: B:125:0x0178  */
    /* JADX WARN: Code duplicated, block: B:127:0x017b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0180  */
    /* JADX WARN: Code duplicated, block: B:132:0x018d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0192  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:155:0x0201  */
    /* JADX WARN: Code duplicated, block: B:158:0x0209  */
    /* JADX WARN: Code duplicated, block: B:160:0x020d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0212  */
    /* JADX WARN: Code duplicated, block: B:164:0x0217  */
    /* JADX WARN: Code duplicated, block: B:167:0x0222  */
    /* JADX WARN: Code duplicated, block: B:168:0x022a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0239  */
    /* JADX WARN: Code duplicated, block: B:173:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x0254  */
    /* JADX WARN: Code duplicated, block: B:179:0x026d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0270  */
    /* JADX WARN: Code duplicated, block: B:182:0x0274  */
    /* JADX WARN: Code duplicated, block: B:183:0x0277  */
    /* JADX WARN: Code duplicated, block: B:185:0x027b  */
    /* JADX WARN: Code duplicated, block: B:186:0x027e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0282  */
    /* JADX WARN: Code duplicated, block: B:189:0x0285  */
    /* JADX WARN: Code duplicated, block: B:192:0x028d  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:196:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:198:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:204:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:206:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:217:0x0313  */
    /* JADX WARN: Code duplicated, block: B:219:0x031f  */
    /* JADX WARN: Code duplicated, block: B:223:0x037b  */
    /* JADX WARN: Code duplicated, block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    public static final void b(E1.a aVar, V.o oVar, boolean z2, p006c0.N n2, C0089o c0089o, C0092s c0092s, C0416t c0416t, p045r.J j2, p044q.j jVar, R.a aVar2, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        int i5;
        boolean z3;
        int i6;
        p006c0.N n3;
        C0092s c0092s2;
        int i7;
        C0416t c0416t2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        V.o oVar3;
        p006c0.N nA;
        C0089o c0089oB;
        p045r.J j3;
        p044q.j jVar2;
        p045r.J j4;
        V.o oVar4;
        p006c0.N n4;
        C0416t c0416t3;
        C0089o c0089o2;
        C0092s c0092s3;
        Object obj;
        p044q.j jVar3;
        long j5;
        long j6;
        Object objK;
        T.q qVar;
        boolean zG;
        Object c0091q;
        p044q.i iVar;
        float f2;
        Object objK2;
        C0376d c0376d;
        boolean zI;
        Object objK3;
        C0386n c0386n;
        ?? r2;
        float f3;
        V.o oVar5;
        p006c0.N n5;
        C0416t c0416t4;
        p045r.J j7;
        C0089o c0089o3;
        p044q.j jVar4;
        boolean z4;
        Object objK4;
        C0152w0 c0152w0T;
        int i13;
        int i14;
        rVar.W(650121315);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i15 = 2 & i3;
        if (i15 == 0) {
            if ((i2 & 48) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z3 = z2;
                    if (rVar.h(z3)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        n3 = n2;
                        int i16 = rVar.g(n3) ? 2048 : 1024;
                        i4 |= i16;
                    } else {
                        n3 = n2;
                    }
                    i4 |= i16;
                } else {
                    n3 = n2;
                }
                if ((i2 & 24576) != 0) {
                    i4 |= ((i3 & 16) == 0 || !rVar.g(c0089o)) ? 8192 : 16384;
                }
                if ((i2 & 196608) == 0) {
                    c0092s2 = c0092s;
                    if ((i3 & 32) == 0 || !rVar.g(c0092s2)) {
                        i14 = 65536;
                    } else {
                        i14 = 131072;
                    }
                    i4 |= i14;
                } else {
                    c0092s2 = c0092s;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    i4 |= 1572864;
                    c0416t2 = c0416t;
                } else {
                    c0416t2 = c0416t;
                    if ((i2 & 1572864) == 0) {
                        if (rVar.g(c0416t2)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                }
                i9 = 128 & i3;
                if (i9 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (rVar.g(j2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (rVar.g(jVar)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i2 & 805306368) == 0) {
                    if (rVar.i(aVar2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378 || !rVar.A()) {
                    rVar.R();
                    if ((i2 & 1) != 0 || rVar.z()) {
                        if (i15 != 0) {
                            oVar3 = V.l.f3043b;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j8 = AbstractC0090p.a;
                            nA = u0.a(I.f.f1503b, rVar);
                            i4 &= -7169;
                        } else {
                            nA = n3;
                        }
                        if ((16 & i3) != 0) {
                            p045r.J j9 = AbstractC0090p.a;
                            c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                            i4 &= -57345;
                        } else {
                            c0089oB = c0089o;
                        }
                        if ((32 & i3) != 0) {
                            p045r.J j10 = AbstractC0090p.a;
                            c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                            i4 &= -458753;
                        }
                        if (i7 != 0) {
                            c0416t2 = null;
                        }
                        if (i9 != 0) {
                            j3 = AbstractC0090p.a;
                        } else {
                            j3 = j2;
                        }
                        if (i11 != 0) {
                            j4 = j3;
                            oVar4 = oVar3;
                            n4 = nA;
                            c0416t3 = c0416t2;
                            c0089o2 = c0089oB;
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                            j4 = j3;
                            oVar4 = oVar3;
                            n4 = nA;
                            c0416t3 = c0416t2;
                            c0089o2 = c0089oB;
                        }
                    } else {
                        rVar.P();
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        if ((16 & i3) != 0) {
                            i4 &= -57345;
                        }
                        if ((32 & i3) != 0) {
                            i4 &= -458753;
                        }
                        c0089o2 = c0089o;
                        j4 = j2;
                        jVar2 = jVar;
                        c0416t3 = c0416t2;
                        n4 = n3;
                        oVar4 = oVar2;
                    }
                    c0092s3 = c0092s2;
                    rVar.s();
                    rVar.U(-239156623);
                    obj = C0132m.a;
                    if (jVar2 == null) {
                        objK4 = rVar.K();
                        if (objK4 == obj) {
                            objK4 = new p044q.j();
                            rVar.e0(objK4);
                        }
                        jVar3 = (p044q.j) objK4;
                    } else {
                        jVar3 = jVar2;
                    }
                    rVar.r(false);
                    if (z3) {
                        j5 = c0089o2.a;
                    } else {
                        j5 = c0089o2.f1213c;
                    }
                    long j11 = j5;
                    if (z3) {
                        j6 = c0089o2.f1212b;
                    } else {
                        j6 = c0089o2.f1214d;
                    }
                    long j12 = j6;
                    rVar.U(-239150048);
                    if (c0092s3 == null) {
                        jVar3 = jVar3;
                        c0089o2 = c0089o2;
                        r2 = 0;
                        c0386n = null;
                    } else {
                        int i17 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                        objK = rVar.K();
                        if (objK == obj) {
                            objK = new T.q();
                            rVar.e0(objK);
                        }
                        qVar = (T.q) objK;
                        zG = rVar.g(jVar3);
                        Object objK5 = rVar.K();
                        if (!zG || objK5 == obj) {
                            c0091q = new C0091q(jVar3, qVar, null);
                            rVar.e0(c0091q);
                        } else {
                            c0091q = objK5;
                        }
                        C0114d.e((E1.e) c0091q, rVar, jVar3);
                        iVar = (p044q.i) p053t1.l.q0(qVar);
                        if (!z3) {
                            f2 = c0092s3.f1235e;
                        } else if (iVar instanceof p044q.l) {
                            f2 = c0092s3.f1232b;
                        } else if (iVar instanceof p044q.g) {
                            f2 = c0092s3.f1234d;
                        } else if (iVar instanceof p044q.d) {
                            f2 = c0092s3.f1233c;
                        } else {
                            f2 = c0092s3.a;
                        }
                        objK2 = rVar.K();
                        if (objK2 == obj) {
                            objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                            rVar.e0(objK2);
                        }
                        c0376d = (C0376d) objK2;
                        O0.e eVar = new O0.e(f2);
                        zI = rVar.i(c0376d) | rVar.d(f2) | ((((i17 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i17 & 6) == 4) | ((((i17 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i17 & 384) == 256) | rVar.i(iVar);
                        objK3 = rVar.K();
                        if (zI || objK3 == obj) {
                            objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                            rVar.e0(objK3);
                        }
                        C0114d.e((E1.e) objK3, rVar, eVar);
                        c0386n = c0376d.f5210c;
                        r2 = 0;
                    }
                    rVar.r(r2);
                    if (c0386n != null) {
                        f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
                    } else {
                        f3 = (float) r2;
                    }
                    y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j11, j12, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j12, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
                    oVar5 = oVar4;
                    n5 = n4;
                    c0416t4 = c0416t3;
                    j7 = j4;
                    c0092s2 = c0092s3;
                    c0089o3 = c0089o2;
                    jVar4 = jVar2;
                    z4 = z3;
                } else {
                    rVar.P();
                    jVar4 = jVar;
                    c0416t4 = c0416t2;
                    oVar5 = oVar2;
                    z4 = z3;
                    n5 = n3;
                    c0089o3 = c0089o;
                    j7 = j2;
                }
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new C0095v(aVar, oVar5, z4, n5, c0089o3, c0092s2, c0416t4, j7, jVar4, aVar2, i2, i3, 0);
                }
            }
            i4 |= 384;
            z3 = z2;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    n3 = n2;
                    if (rVar.g(n3)) {
                    }
                    i4 |= i16;
                } else {
                    n3 = n2;
                }
                i4 |= i16;
            } else {
                n3 = n2;
            }
            if ((i2 & 24576) != 0) {
                i4 |= ((i3 & 16) == 0 || !rVar.g(c0089o)) ? 8192 : 16384;
            }
            if ((i2 & 196608) == 0) {
                c0092s2 = c0092s;
                if ((i3 & 32) == 0) {
                    i14 = 65536;
                } else {
                    i14 = 65536;
                }
                i4 |= i14;
            } else {
                c0092s2 = c0092s;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i4 |= 1572864;
                c0416t2 = c0416t;
            } else {
                c0416t2 = c0416t;
                if ((i2 & 1572864) == 0) {
                    if (rVar.g(c0416t2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            i9 = 128 & i3;
            if (i9 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (rVar.g(j2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (rVar.g(jVar)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i2 & 805306368) == 0) {
                if (rVar.i(aVar2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            if ((i4 & 306783379) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j13 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j14 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j15 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                } else {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j16 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j17 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j18 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                }
                c0092s3 = c0092s2;
                rVar.s();
                rVar.U(-239156623);
                obj = C0132m.a;
                if (jVar2 == null) {
                    objK4 = rVar.K();
                    if (objK4 == obj) {
                        objK4 = new p044q.j();
                        rVar.e0(objK4);
                    }
                    jVar3 = (p044q.j) objK4;
                } else {
                    jVar3 = jVar2;
                }
                rVar.r(false);
                if (z3) {
                    j5 = c0089o2.a;
                } else {
                    j5 = c0089o2.f1213c;
                }
                long j19 = j5;
                if (z3) {
                    j6 = c0089o2.f1212b;
                } else {
                    j6 = c0089o2.f1214d;
                }
                long j110 = j6;
                rVar.U(-239150048);
                if (c0092s3 == null) {
                    jVar3 = jVar3;
                    c0089o2 = c0089o2;
                    r2 = 0;
                    c0386n = null;
                } else {
                    int i18 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                    objK = rVar.K();
                    if (objK == obj) {
                        objK = new T.q();
                        rVar.e0(objK);
                    }
                    qVar = (T.q) objK;
                    zG = rVar.g(jVar3);
                    Object objK6 = rVar.K();
                    if (zG) {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    } else {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    }
                    C0114d.e((E1.e) c0091q, rVar, jVar3);
                    iVar = (p044q.i) p053t1.l.q0(qVar);
                    if (!z3) {
                        f2 = c0092s3.f1235e;
                    } else if (iVar instanceof p044q.l) {
                        f2 = c0092s3.f1232b;
                    } else if (iVar instanceof p044q.g) {
                        f2 = c0092s3.f1234d;
                    } else if (iVar instanceof p044q.d) {
                        f2 = c0092s3.f1233c;
                    } else {
                        f2 = c0092s3.a;
                    }
                    objK2 = rVar.K();
                    if (objK2 == obj) {
                        objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                        rVar.e0(objK2);
                    }
                    c0376d = (C0376d) objK2;
                    O0.e eVar2 = new O0.e(f2);
                    zI = rVar.i(c0376d) | rVar.d(f2) | ((((i18 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i18 & 6) == 4) | ((((i18 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i18 & 384) == 256) | rVar.i(iVar);
                    objK3 = rVar.K();
                    if (zI) {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    } else {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    }
                    C0114d.e((E1.e) objK3, rVar, eVar2);
                    c0386n = c0376d.f5210c;
                    r2 = 0;
                }
                rVar.r(r2);
                if (c0386n != null) {
                    f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
                } else {
                    f3 = (float) r2;
                }
                y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j19, j110, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j110, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
                oVar5 = oVar4;
                n5 = n4;
                c0416t4 = c0416t3;
                j7 = j4;
                c0092s2 = c0092s3;
                c0089o3 = c0089o2;
                jVar4 = jVar2;
                z4 = z3;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j111 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j112 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j113 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                } else {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j114 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j115 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j116 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                }
                c0092s3 = c0092s2;
                rVar.s();
                rVar.U(-239156623);
                obj = C0132m.a;
                if (jVar2 == null) {
                    objK4 = rVar.K();
                    if (objK4 == obj) {
                        objK4 = new p044q.j();
                        rVar.e0(objK4);
                    }
                    jVar3 = (p044q.j) objK4;
                } else {
                    jVar3 = jVar2;
                }
                rVar.r(false);
                if (z3) {
                    j5 = c0089o2.a;
                } else {
                    j5 = c0089o2.f1213c;
                }
                long j117 = j5;
                if (z3) {
                    j6 = c0089o2.f1212b;
                } else {
                    j6 = c0089o2.f1214d;
                }
                long j118 = j6;
                rVar.U(-239150048);
                if (c0092s3 == null) {
                    jVar3 = jVar3;
                    c0089o2 = c0089o2;
                    r2 = 0;
                    c0386n = null;
                } else {
                    int i19 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                    objK = rVar.K();
                    if (objK == obj) {
                        objK = new T.q();
                        rVar.e0(objK);
                    }
                    qVar = (T.q) objK;
                    zG = rVar.g(jVar3);
                    Object objK7 = rVar.K();
                    if (zG) {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    } else {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    }
                    C0114d.e((E1.e) c0091q, rVar, jVar3);
                    iVar = (p044q.i) p053t1.l.q0(qVar);
                    if (!z3) {
                        f2 = c0092s3.f1235e;
                    } else if (iVar instanceof p044q.l) {
                        f2 = c0092s3.f1232b;
                    } else if (iVar instanceof p044q.g) {
                        f2 = c0092s3.f1234d;
                    } else if (iVar instanceof p044q.d) {
                        f2 = c0092s3.f1233c;
                    } else {
                        f2 = c0092s3.a;
                    }
                    objK2 = rVar.K();
                    if (objK2 == obj) {
                        objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                        rVar.e0(objK2);
                    }
                    c0376d = (C0376d) objK2;
                    O0.e eVar3 = new O0.e(f2);
                    zI = rVar.i(c0376d) | rVar.d(f2) | ((((i19 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i19 & 6) == 4) | ((((i19 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i19 & 384) == 256) | rVar.i(iVar);
                    objK3 = rVar.K();
                    if (zI) {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    } else {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    }
                    C0114d.e((E1.e) objK3, rVar, eVar3);
                    c0386n = c0376d.f5210c;
                    r2 = 0;
                }
                rVar.r(r2);
                if (c0386n != null) {
                    f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
                } else {
                    f3 = (float) r2;
                }
                y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j117, j118, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j118, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
                oVar5 = oVar4;
                n5 = n4;
                c0416t4 = c0416t3;
                j7 = j4;
                c0092s2 = c0092s3;
                c0089o3 = c0089o2;
                jVar4 = jVar2;
                z4 = z3;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar5, z4, n5, c0089o3, c0092s2, c0416t4, j7, jVar4, aVar2, i2, i3, 0);
            }
        }
        i4 |= 48;
        oVar2 = oVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                if (rVar.h(z3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    n3 = n2;
                    if (rVar.g(n3)) {
                    }
                    i4 |= i16;
                } else {
                    n3 = n2;
                }
                i4 |= i16;
            } else {
                n3 = n2;
            }
            if ((i2 & 24576) != 0) {
                i4 |= ((i3 & 16) == 0 || !rVar.g(c0089o)) ? 8192 : 16384;
            }
            if ((i2 & 196608) == 0) {
                c0092s2 = c0092s;
                if ((i3 & 32) == 0) {
                    i14 = 65536;
                } else {
                    i14 = 65536;
                }
                i4 |= i14;
            } else {
                c0092s2 = c0092s;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i4 |= 1572864;
                c0416t2 = c0416t;
            } else {
                c0416t2 = c0416t;
                if ((i2 & 1572864) == 0) {
                    if (rVar.g(c0416t2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            i9 = 128 & i3;
            if (i9 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (rVar.g(j2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (rVar.g(jVar)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i2 & 805306368) == 0) {
                if (rVar.i(aVar2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            if ((i4 & 306783379) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j119 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j1110 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j1111 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                } else {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j1112 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j1113 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j1114 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                }
                c0092s3 = c0092s2;
                rVar.s();
                rVar.U(-239156623);
                obj = C0132m.a;
                if (jVar2 == null) {
                    objK4 = rVar.K();
                    if (objK4 == obj) {
                        objK4 = new p044q.j();
                        rVar.e0(objK4);
                    }
                    jVar3 = (p044q.j) objK4;
                } else {
                    jVar3 = jVar2;
                }
                rVar.r(false);
                if (z3) {
                    j5 = c0089o2.a;
                } else {
                    j5 = c0089o2.f1213c;
                }
                long j1115 = j5;
                if (z3) {
                    j6 = c0089o2.f1212b;
                } else {
                    j6 = c0089o2.f1214d;
                }
                long j1116 = j6;
                rVar.U(-239150048);
                if (c0092s3 == null) {
                    jVar3 = jVar3;
                    c0089o2 = c0089o2;
                    r2 = 0;
                    c0386n = null;
                } else {
                    int i110 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                    objK = rVar.K();
                    if (objK == obj) {
                        objK = new T.q();
                        rVar.e0(objK);
                    }
                    qVar = (T.q) objK;
                    zG = rVar.g(jVar3);
                    Object objK8 = rVar.K();
                    if (zG) {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    } else {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    }
                    C0114d.e((E1.e) c0091q, rVar, jVar3);
                    iVar = (p044q.i) p053t1.l.q0(qVar);
                    if (!z3) {
                        f2 = c0092s3.f1235e;
                    } else if (iVar instanceof p044q.l) {
                        f2 = c0092s3.f1232b;
                    } else if (iVar instanceof p044q.g) {
                        f2 = c0092s3.f1234d;
                    } else if (iVar instanceof p044q.d) {
                        f2 = c0092s3.f1233c;
                    } else {
                        f2 = c0092s3.a;
                    }
                    objK2 = rVar.K();
                    if (objK2 == obj) {
                        objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                        rVar.e0(objK2);
                    }
                    c0376d = (C0376d) objK2;
                    O0.e eVar4 = new O0.e(f2);
                    zI = rVar.i(c0376d) | rVar.d(f2) | ((((i110 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i110 & 6) == 4) | ((((i110 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i110 & 384) == 256) | rVar.i(iVar);
                    objK3 = rVar.K();
                    if (zI) {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    } else {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    }
                    C0114d.e((E1.e) objK3, rVar, eVar4);
                    c0386n = c0376d.f5210c;
                    r2 = 0;
                }
                rVar.r(r2);
                if (c0386n != null) {
                    f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
                } else {
                    f3 = (float) r2;
                }
                y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j1115, j1116, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j1116, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
                oVar5 = oVar4;
                n5 = n4;
                c0416t4 = c0416t3;
                j7 = j4;
                c0092s2 = c0092s3;
                c0089o3 = c0089o2;
                jVar4 = jVar2;
                z4 = z3;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j1117 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j1118 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j1119 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                } else {
                    if (i15 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11110 = AbstractC0090p.a;
                        nA = u0.a(I.f.f1503b, rVar);
                        i4 &= -7169;
                    } else {
                        nA = n3;
                    }
                    if ((16 & i3) != 0) {
                        p045r.J j11111 = AbstractC0090p.a;
                        c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                        i4 &= -57345;
                    } else {
                        c0089oB = c0089o;
                    }
                    if ((32 & i3) != 0) {
                        p045r.J j11112 = AbstractC0090p.a;
                        c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                        i4 &= -458753;
                    }
                    if (i7 != 0) {
                        c0416t2 = null;
                    }
                    if (i9 != 0) {
                        j3 = AbstractC0090p.a;
                    } else {
                        j3 = j2;
                    }
                    if (i11 != 0) {
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                        j4 = j3;
                        oVar4 = oVar3;
                        n4 = nA;
                        c0416t3 = c0416t2;
                        c0089o2 = c0089oB;
                    }
                }
                c0092s3 = c0092s2;
                rVar.s();
                rVar.U(-239156623);
                obj = C0132m.a;
                if (jVar2 == null) {
                    objK4 = rVar.K();
                    if (objK4 == obj) {
                        objK4 = new p044q.j();
                        rVar.e0(objK4);
                    }
                    jVar3 = (p044q.j) objK4;
                } else {
                    jVar3 = jVar2;
                }
                rVar.r(false);
                if (z3) {
                    j5 = c0089o2.a;
                } else {
                    j5 = c0089o2.f1213c;
                }
                long j11113 = j5;
                if (z3) {
                    j6 = c0089o2.f1212b;
                } else {
                    j6 = c0089o2.f1214d;
                }
                long j11114 = j6;
                rVar.U(-239150048);
                if (c0092s3 == null) {
                    jVar3 = jVar3;
                    c0089o2 = c0089o2;
                    r2 = 0;
                    c0386n = null;
                } else {
                    int i111 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                    objK = rVar.K();
                    if (objK == obj) {
                        objK = new T.q();
                        rVar.e0(objK);
                    }
                    qVar = (T.q) objK;
                    zG = rVar.g(jVar3);
                    Object objK9 = rVar.K();
                    if (zG) {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    } else {
                        c0091q = new C0091q(jVar3, qVar, null);
                        rVar.e0(c0091q);
                    }
                    C0114d.e((E1.e) c0091q, rVar, jVar3);
                    iVar = (p044q.i) p053t1.l.q0(qVar);
                    if (!z3) {
                        f2 = c0092s3.f1235e;
                    } else if (iVar instanceof p044q.l) {
                        f2 = c0092s3.f1232b;
                    } else if (iVar instanceof p044q.g) {
                        f2 = c0092s3.f1234d;
                    } else if (iVar instanceof p044q.d) {
                        f2 = c0092s3.f1233c;
                    } else {
                        f2 = c0092s3.a;
                    }
                    objK2 = rVar.K();
                    if (objK2 == obj) {
                        objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                        rVar.e0(objK2);
                    }
                    c0376d = (C0376d) objK2;
                    O0.e eVar5 = new O0.e(f2);
                    zI = rVar.i(c0376d) | rVar.d(f2) | ((((i111 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i111 & 6) == 4) | ((((i111 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i111 & 384) == 256) | rVar.i(iVar);
                    objK3 = rVar.K();
                    if (zI) {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    } else {
                        objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                        rVar.e0(objK3);
                    }
                    C0114d.e((E1.e) objK3, rVar, eVar5);
                    c0386n = c0376d.f5210c;
                    r2 = 0;
                }
                rVar.r(r2);
                if (c0386n != null) {
                    f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
                } else {
                    f3 = (float) r2;
                }
                y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j11113, j11114, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j11114, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
                oVar5 = oVar4;
                n5 = n4;
                c0416t4 = c0416t3;
                j7 = j4;
                c0092s2 = c0092s3;
                c0089o3 = c0089o2;
                jVar4 = jVar2;
                z4 = z3;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar5, z4, n5, c0089o3, c0092s2, c0416t4, j7, jVar4, aVar2, i2, i3, 0);
            }
        }
        i4 |= 384;
        z3 = z2;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                n3 = n2;
                if (rVar.g(n3)) {
                }
                i4 |= i16;
            } else {
                n3 = n2;
            }
            i4 |= i16;
        } else {
            n3 = n2;
        }
        if ((i2 & 24576) != 0) {
            i4 |= ((i3 & 16) == 0 || !rVar.g(c0089o)) ? 8192 : 16384;
        }
        if ((i2 & 196608) == 0) {
            c0092s2 = c0092s;
            if ((i3 & 32) == 0) {
                i14 = 65536;
            } else {
                i14 = 65536;
            }
            i4 |= i14;
        } else {
            c0092s2 = c0092s;
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
            c0416t2 = c0416t;
        } else {
            c0416t2 = c0416t;
            if ((i2 & 1572864) == 0) {
                if (rVar.g(c0416t2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
        }
        i9 = 128 & i3;
        if (i9 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (rVar.g(j2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (rVar.g(jVar)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i4 |= i12;
        }
        if ((i2 & 805306368) == 0) {
            if (rVar.i(aVar2)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i4 |= i13;
        }
        if ((i4 & 306783379) == 306783378) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j11115 = AbstractC0090p.a;
                    nA = u0.a(I.f.f1503b, rVar);
                    i4 &= -7169;
                } else {
                    nA = n3;
                }
                if ((16 & i3) != 0) {
                    p045r.J j11116 = AbstractC0090p.a;
                    c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                    i4 &= -57345;
                } else {
                    c0089oB = c0089o;
                }
                if ((32 & i3) != 0) {
                    p045r.J j11117 = AbstractC0090p.a;
                    c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                    i4 &= -458753;
                }
                if (i7 != 0) {
                    c0416t2 = null;
                }
                if (i9 != 0) {
                    j3 = AbstractC0090p.a;
                } else {
                    j3 = j2;
                }
                if (i11 != 0) {
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                }
            } else {
                if (i15 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j11118 = AbstractC0090p.a;
                    nA = u0.a(I.f.f1503b, rVar);
                    i4 &= -7169;
                } else {
                    nA = n3;
                }
                if ((16 & i3) != 0) {
                    p045r.J j11119 = AbstractC0090p.a;
                    c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                    i4 &= -57345;
                } else {
                    c0089oB = c0089o;
                }
                if ((32 & i3) != 0) {
                    p045r.J j111110 = AbstractC0090p.a;
                    c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                    i4 &= -458753;
                }
                if (i7 != 0) {
                    c0416t2 = null;
                }
                if (i9 != 0) {
                    j3 = AbstractC0090p.a;
                } else {
                    j3 = j2;
                }
                if (i11 != 0) {
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                }
            }
            c0092s3 = c0092s2;
            rVar.s();
            rVar.U(-239156623);
            obj = C0132m.a;
            if (jVar2 == null) {
                objK4 = rVar.K();
                if (objK4 == obj) {
                    objK4 = new p044q.j();
                    rVar.e0(objK4);
                }
                jVar3 = (p044q.j) objK4;
            } else {
                jVar3 = jVar2;
            }
            rVar.r(false);
            if (z3) {
                j5 = c0089o2.a;
            } else {
                j5 = c0089o2.f1213c;
            }
            long j111111 = j5;
            if (z3) {
                j6 = c0089o2.f1212b;
            } else {
                j6 = c0089o2.f1214d;
            }
            long j111112 = j6;
            rVar.U(-239150048);
            if (c0092s3 == null) {
                jVar3 = jVar3;
                c0089o2 = c0089o2;
                r2 = 0;
                c0386n = null;
            } else {
                int i112 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                objK = rVar.K();
                if (objK == obj) {
                    objK = new T.q();
                    rVar.e0(objK);
                }
                qVar = (T.q) objK;
                zG = rVar.g(jVar3);
                Object objK10 = rVar.K();
                if (zG) {
                    c0091q = new C0091q(jVar3, qVar, null);
                    rVar.e0(c0091q);
                } else {
                    c0091q = new C0091q(jVar3, qVar, null);
                    rVar.e0(c0091q);
                }
                C0114d.e((E1.e) c0091q, rVar, jVar3);
                iVar = (p044q.i) p053t1.l.q0(qVar);
                if (!z3) {
                    f2 = c0092s3.f1235e;
                } else if (iVar instanceof p044q.l) {
                    f2 = c0092s3.f1232b;
                } else if (iVar instanceof p044q.g) {
                    f2 = c0092s3.f1234d;
                } else if (iVar instanceof p044q.d) {
                    f2 = c0092s3.f1233c;
                } else {
                    f2 = c0092s3.a;
                }
                objK2 = rVar.K();
                if (objK2 == obj) {
                    objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                    rVar.e0(objK2);
                }
                c0376d = (C0376d) objK2;
                O0.e eVar6 = new O0.e(f2);
                zI = rVar.i(c0376d) | rVar.d(f2) | ((((i112 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i112 & 6) == 4) | ((((i112 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i112 & 384) == 256) | rVar.i(iVar);
                objK3 = rVar.K();
                if (zI) {
                    objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                    rVar.e0(objK3);
                } else {
                    objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                    rVar.e0(objK3);
                }
                C0114d.e((E1.e) objK3, rVar, eVar6);
                c0386n = c0376d.f5210c;
                r2 = 0;
            }
            rVar.r(r2);
            if (c0386n != null) {
                f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
            } else {
                f3 = (float) r2;
            }
            y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j111111, j111112, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j111112, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
            oVar5 = oVar4;
            n5 = n4;
            c0416t4 = c0416t3;
            j7 = j4;
            c0092s2 = c0092s3;
            c0089o3 = c0089o2;
            jVar4 = jVar2;
            z4 = z3;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j111113 = AbstractC0090p.a;
                    nA = u0.a(I.f.f1503b, rVar);
                    i4 &= -7169;
                } else {
                    nA = n3;
                }
                if ((16 & i3) != 0) {
                    p045r.J j111114 = AbstractC0090p.a;
                    c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                    i4 &= -57345;
                } else {
                    c0089oB = c0089o;
                }
                if ((32 & i3) != 0) {
                    p045r.J j111115 = AbstractC0090p.a;
                    c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                    i4 &= -458753;
                }
                if (i7 != 0) {
                    c0416t2 = null;
                }
                if (i9 != 0) {
                    j3 = AbstractC0090p.a;
                } else {
                    j3 = j2;
                }
                if (i11 != 0) {
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                }
            } else {
                if (i15 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j111116 = AbstractC0090p.a;
                    nA = u0.a(I.f.f1503b, rVar);
                    i4 &= -7169;
                } else {
                    nA = n3;
                }
                if ((16 & i3) != 0) {
                    p045r.J j111117 = AbstractC0090p.a;
                    c0089oB = AbstractC0090p.b((C0096w) rVar.l(AbstractC0098y.a));
                    i4 &= -57345;
                } else {
                    c0089oB = c0089o;
                }
                if ((32 & i3) != 0) {
                    p045r.J j111118 = AbstractC0090p.a;
                    c0092s2 = new C0092s(I.f.a, I.f.f1510i, I.f.f1507f, I.f.f1508g, I.f.f1505d);
                    i4 &= -458753;
                }
                if (i7 != 0) {
                    c0416t2 = null;
                }
                if (i9 != 0) {
                    j3 = AbstractC0090p.a;
                } else {
                    j3 = j2;
                }
                if (i11 != 0) {
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                    j4 = j3;
                    oVar4 = oVar3;
                    n4 = nA;
                    c0416t3 = c0416t2;
                    c0089o2 = c0089oB;
                }
            }
            c0092s3 = c0092s2;
            rVar.s();
            rVar.U(-239156623);
            obj = C0132m.a;
            if (jVar2 == null) {
                objK4 = rVar.K();
                if (objK4 == obj) {
                    objK4 = new p044q.j();
                    rVar.e0(objK4);
                }
                jVar3 = (p044q.j) objK4;
            } else {
                jVar3 = jVar2;
            }
            rVar.r(false);
            if (z3) {
                j5 = c0089o2.a;
            } else {
                j5 = c0089o2.f1213c;
            }
            long j111119 = j5;
            if (z3) {
                j6 = c0089o2.f1212b;
            } else {
                j6 = c0089o2.f1214d;
            }
            long j1111110 = j6;
            rVar.U(-239150048);
            if (c0092s3 == null) {
                jVar3 = jVar3;
                c0089o2 = c0089o2;
                r2 = 0;
                c0386n = null;
            } else {
                int i113 = ((i4 >> 6) & 14) | ((i4 >> 9) & 896);
                objK = rVar.K();
                if (objK == obj) {
                    objK = new T.q();
                    rVar.e0(objK);
                }
                qVar = (T.q) objK;
                zG = rVar.g(jVar3);
                Object objK11 = rVar.K();
                if (zG) {
                    c0091q = new C0091q(jVar3, qVar, null);
                    rVar.e0(c0091q);
                } else {
                    c0091q = new C0091q(jVar3, qVar, null);
                    rVar.e0(c0091q);
                }
                C0114d.e((E1.e) c0091q, rVar, jVar3);
                iVar = (p044q.i) p053t1.l.q0(qVar);
                if (!z3) {
                    f2 = c0092s3.f1235e;
                } else if (iVar instanceof p044q.l) {
                    f2 = c0092s3.f1232b;
                } else if (iVar instanceof p044q.g) {
                    f2 = c0092s3.f1234d;
                } else if (iVar instanceof p044q.d) {
                    f2 = c0092s3.f1233c;
                } else {
                    f2 = c0092s3.a;
                }
                objK2 = rVar.K();
                if (objK2 == obj) {
                    objK2 = new C0376d(new O0.e(f2), p030l.p0.f5289c, null, 12);
                    rVar.e0(objK2);
                }
                c0376d = (C0376d) objK2;
                O0.e eVar7 = new O0.e(f2);
                zI = rVar.i(c0376d) | rVar.d(f2) | ((((i113 & 14) ^ 6) <= 4 && rVar.h(z3)) || (i113 & 6) == 4) | ((((i113 & 896) ^ 384) <= 256 && rVar.g(c0092s3)) || (i113 & 384) == 256) | rVar.i(iVar);
                objK3 = rVar.K();
                if (zI) {
                    objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                    rVar.e0(objK3);
                } else {
                    objK3 = new r(c0376d, f2, z3, c0092s3, iVar, null);
                    rVar.e0(objK3);
                }
                C0114d.e((E1.e) objK3, rVar, eVar7);
                c0386n = c0376d.f5210c;
                r2 = 0;
            }
            rVar.r(r2);
            if (c0386n != null) {
                f3 = ((O0.e) c0386n.f5279i.getValue()).f2383h;
            } else {
                f3 = (float) r2;
            }
            y0.b(aVar, A0.j.a(oVar4, r2, C0093t.f1240j), z3, n4, j111119, j1111110, f3, c0416t3, jVar3, R.f.b(956488494, new C0094u(j1111110, j4, aVar2, 0), rVar), rVar, (i4 & 8078) | (234881024 & (i4 << 6)), 64);
            oVar5 = oVar4;
            n5 = n4;
            c0416t4 = c0416t3;
            j7 = j4;
            c0092s2 = c0092s3;
            c0089o3 = c0089o2;
            jVar4 = jVar2;
            z4 = z3;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0095v(aVar, oVar5, z4, n5, c0089o3, c0092s2, c0416t4, j7, jVar4, aVar2, i2, i3, 0);
        }
    }

    public static final void c(V.o oVar, float f2, long j2, J.r rVar, int i2) {
        V.o oVar2;
        float f3;
        V.o oVar3;
        float f4;
        rVar.W(75144485);
        int i3 = i2 | 54;
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(j2) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
            oVar3 = oVar;
            f4 = f2;
        } else {
            rVar.R();
            if ((i2 & 1) == 0 || rVar.z()) {
                oVar2 = V.l.f3043b;
                f3 = E.a;
            } else {
                rVar.P();
                oVar2 = oVar;
                f3 = f2;
            }
            rVar.s();
            V.o oVarB = androidx.compose.foundation.layout.d.b(oVar2.g(androidx.compose.foundation.layout.d.a), f3);
            boolean z2 = true;
            boolean z3 = (i3 & 112) == 32;
            if ((((i3 & 896) ^ 384) <= 256 || !rVar.f(j2)) && (i3 & 384) != 256) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objK = rVar.K();
            if (z4 || objK == C0132m.a) {
                objK = new F(f3, j2);
                rVar.e0(objK);
            }
            S1.b.k(oVarB, (E1.c) objK, rVar, 0);
            oVar3 = oVar2;
            f4 = f3;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new G(oVar3, f4, j2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x012d  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0178  */
    /* JADX WARN: Code duplicated, block: B:74:0x018b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0199  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01de  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void d(E1.a aVar, V.o oVar, boolean z2, H h2, p044q.j jVar, R.a aVar2, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        int i5;
        int i6;
        V.o oVar3;
        long j2;
        C0096w c0096w;
        H h3;
        long j3;
        long jB;
        long j4;
        long j5;
        int i7;
        V.o oVar4;
        H h4;
        boolean z3;
        p044q.j jVar2;
        long j6;
        p046r0.H hE;
        int i8;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        C0542n c0542n;
        C0536h c0536h;
        long j7;
        boolean z4;
        V.o oVar5;
        C0152w0 c0152w0T;
        int i9;
        rVar.W(-1142896114);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 32 : 16;
            }
            i5 = i4 | 384;
            if ((i2 & 3072) == 0) {
                i5 = i4 | 1408;
            }
            i6 = i5 | 24576;
            if ((196608 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((74899 & i6) == 74898 || !rVar.A()) {
                rVar.R();
                if ((i2 & 1) != 0 || rVar.z()) {
                    if (i10 != 0) {
                        oVar3 = V.l.f3043b;
                    } else {
                        oVar3 = oVar2;
                    }
                    rVar.U(-1519621781);
                    j2 = ((C0316s) rVar.l(A.a)).a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    h3 = c0096w.f1276N;
                    if (h3 == null) {
                        long j8 = C0316s.f4448f;
                        h3 = new H(j8, j2, j8, C0316s.b(0.38f, j2));
                        c0096w.f1276N = h3;
                    }
                    j3 = h3.f890b;
                    if (C0316s.c(j3, j2)) {
                        rVar.r(false);
                    } else {
                        jB = C0316s.b(0.38f, j2);
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jB != 16) {
                            j5 = jB;
                        } else {
                            j5 = h3.f892d;
                        }
                        H h5 = new H(h3.a, j4, h3.f891c, j5);
                        rVar.r(false);
                        h3 = h5;
                    }
                    i7 = i6 & (-7169);
                    oVar4 = oVar3;
                    h4 = h3;
                    z3 = true;
                    jVar2 = null;
                } else {
                    rVar.P();
                    z3 = z2;
                    jVar2 = jVar;
                    i7 = i6 & (-7169);
                    oVar4 = oVar2;
                    h4 = h2;
                }
                rVar.s();
                X0 x2 = M.a;
                V.o oVarG = oVar4.g(MinimumInteractiveModifier.f4140b);
                float f2 = I.g.f1511b;
                V.o oVarR = S1.a.r(androidx.compose.foundation.layout.d.g(oVarG, f2), u0.a(5, rVar));
                if (z3) {
                    j6 = h4.a;
                } else {
                    j6 = h4.f891c;
                }
                V.o oVarC = androidx.compose.foundation.a.c(androidx.compose.foundation.a.a(oVarR, j6, p006c0.I.a), jVar2, q0.a(f2 / 2, rVar, 54, 4), z3, new A0.f(0), aVar, 8);
                hE = AbstractC0492o.e(V.b.f3025l, false);
                i8 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarC);
                InterfaceC0538j.f6850e.getClass();
                c0542n = C0537i.f6845b;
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
                C0114d.T(C0537i.f6848e, rVar, hE);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                    B.j.m(i8, rVar, i8, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD);
                if (z3) {
                    j7 = h4.f890b;
                } else {
                    j7 = h4.f892d;
                }
                C0114d.a(A.a.a(new C0316s(j7)), aVar2, rVar, ((i7 >> 12) & 112) | 8);
                rVar.r(true);
                z4 = z3;
                oVar5 = oVar4;
            } else {
                rVar.P();
                z4 = z2;
                h4 = h2;
                jVar2 = jVar;
                oVar5 = oVar2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new I(aVar, oVar5, z4, h4, jVar2, aVar2, i2, i3);
            }
        }
        i4 |= 48;
        oVar2 = oVar;
        i5 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i5 = i4 | 1408;
        }
        i6 = i5 | 24576;
        if ((196608 & i2) == 0) {
            if (rVar.i(aVar2)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i6 |= i9;
        }
        if ((74899 & i6) == 74898) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                rVar.U(-1519621781);
                j2 = ((C0316s) rVar.l(A.a)).a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                h3 = c0096w.f1276N;
                if (h3 == null) {
                    long j9 = C0316s.f4448f;
                    h3 = new H(j9, j2, j9, C0316s.b(0.38f, j2));
                    c0096w.f1276N = h3;
                }
                j3 = h3.f890b;
                if (C0316s.c(j3, j2)) {
                    rVar.r(false);
                } else {
                    jB = C0316s.b(0.38f, j2);
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB != 16) {
                        j5 = jB;
                    } else {
                        j5 = h3.f892d;
                    }
                    H h6 = new H(h3.a, j4, h3.f891c, j5);
                    rVar.r(false);
                    h3 = h6;
                }
                i7 = i6 & (-7169);
                oVar4 = oVar3;
                h4 = h3;
                z3 = true;
                jVar2 = null;
            } else {
                if (i10 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                rVar.U(-1519621781);
                j2 = ((C0316s) rVar.l(A.a)).a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                h3 = c0096w.f1276N;
                if (h3 == null) {
                    long j10 = C0316s.f4448f;
                    h3 = new H(j10, j2, j10, C0316s.b(0.38f, j2));
                    c0096w.f1276N = h3;
                }
                j3 = h3.f890b;
                if (C0316s.c(j3, j2)) {
                    rVar.r(false);
                } else {
                    jB = C0316s.b(0.38f, j2);
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB != 16) {
                        j5 = jB;
                    } else {
                        j5 = h3.f892d;
                    }
                    H h7 = new H(h3.a, j4, h3.f891c, j5);
                    rVar.r(false);
                    h3 = h7;
                }
                i7 = i6 & (-7169);
                oVar4 = oVar3;
                h4 = h3;
                z3 = true;
                jVar2 = null;
            }
            rVar.s();
            X0 x3 = M.a;
            V.o oVarG2 = oVar4.g(MinimumInteractiveModifier.f4140b);
            float f3 = I.g.f1511b;
            V.o oVarR2 = S1.a.r(androidx.compose.foundation.layout.d.g(oVarG2, f3), u0.a(5, rVar));
            if (z3) {
                j6 = h4.a;
            } else {
                j6 = h4.f891c;
            }
            V.o oVarC2 = androidx.compose.foundation.a.c(androidx.compose.foundation.a.a(oVarR2, j6, p006c0.I.a), jVar2, q0.a(f3 / 2, rVar, 54, 4), z3, new A0.f(0), aVar, 8);
            hE = AbstractC0492o.e(V.b.f3025l, false);
            i8 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarC2);
            InterfaceC0538j.f6850e.getClass();
            c0542n = C0537i.f6845b;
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
            C0114d.T(C0537i.f6848e, rVar, hE);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            c0536h = C0537i.f6849f;
            if (rVar.f1963O) {
                B.j.m(i8, rVar, i8, c0536h);
            } else {
                B.j.m(i8, rVar, i8, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            if (z3) {
                j7 = h4.f890b;
            } else {
                j7 = h4.f892d;
            }
            C0114d.a(A.a.a(new C0316s(j7)), aVar2, rVar, ((i7 >> 12) & 112) | 8);
            rVar.r(true);
            z4 = z3;
            oVar5 = oVar4;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                rVar.U(-1519621781);
                j2 = ((C0316s) rVar.l(A.a)).a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                h3 = c0096w.f1276N;
                if (h3 == null) {
                    long j11 = C0316s.f4448f;
                    h3 = new H(j11, j2, j11, C0316s.b(0.38f, j2));
                    c0096w.f1276N = h3;
                }
                j3 = h3.f890b;
                if (C0316s.c(j3, j2)) {
                    rVar.r(false);
                } else {
                    jB = C0316s.b(0.38f, j2);
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB != 16) {
                        j5 = jB;
                    } else {
                        j5 = h3.f892d;
                    }
                    H h8 = new H(h3.a, j4, h3.f891c, j5);
                    rVar.r(false);
                    h3 = h8;
                }
                i7 = i6 & (-7169);
                oVar4 = oVar3;
                h4 = h3;
                z3 = true;
                jVar2 = null;
            } else {
                if (i10 != 0) {
                    oVar3 = V.l.f3043b;
                } else {
                    oVar3 = oVar2;
                }
                rVar.U(-1519621781);
                j2 = ((C0316s) rVar.l(A.a)).a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                h3 = c0096w.f1276N;
                if (h3 == null) {
                    long j12 = C0316s.f4448f;
                    h3 = new H(j12, j2, j12, C0316s.b(0.38f, j2));
                    c0096w.f1276N = h3;
                }
                j3 = h3.f890b;
                if (C0316s.c(j3, j2)) {
                    rVar.r(false);
                } else {
                    jB = C0316s.b(0.38f, j2);
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB != 16) {
                        j5 = jB;
                    } else {
                        j5 = h3.f892d;
                    }
                    H h9 = new H(h3.a, j4, h3.f891c, j5);
                    rVar.r(false);
                    h3 = h9;
                }
                i7 = i6 & (-7169);
                oVar4 = oVar3;
                h4 = h3;
                z3 = true;
                jVar2 = null;
            }
            rVar.s();
            X0 x4 = M.a;
            V.o oVarG3 = oVar4.g(MinimumInteractiveModifier.f4140b);
            float f4 = I.g.f1511b;
            V.o oVarR3 = S1.a.r(androidx.compose.foundation.layout.d.g(oVarG3, f4), u0.a(5, rVar));
            if (z3) {
                j6 = h4.a;
            } else {
                j6 = h4.f891c;
            }
            V.o oVarC3 = androidx.compose.foundation.a.c(androidx.compose.foundation.a.a(oVarR3, j6, p006c0.I.a), jVar2, q0.a(f4 / 2, rVar, 54, 4), z3, new A0.f(0), aVar, 8);
            hE = AbstractC0492o.e(V.b.f3025l, false);
            i8 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarC3);
            InterfaceC0538j.f6850e.getClass();
            c0542n = C0537i.f6845b;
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
            C0114d.T(C0537i.f6848e, rVar, hE);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            c0536h = C0537i.f6849f;
            if (rVar.f1963O) {
                B.j.m(i8, rVar, i8, c0536h);
            } else {
                B.j.m(i8, rVar, i8, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            if (z3) {
                j7 = h4.f890b;
            } else {
                j7 = h4.f892d;
            }
            C0114d.a(A.a.a(new C0316s(j7)), aVar2, rVar, ((i7 >> 12) & 112) | 8);
            rVar.r(true);
            z4 = z3;
            oVar5 = oVar4;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new I(aVar, oVar5, z4, h4, jVar2, aVar2, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0108  */
    /* JADX WARN: Code duplicated, block: B:89:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x0160  */
    public static final void e(E1.a aVar, V.o oVar, boolean z2, p006c0.N n2, C0089o c0089o, C0092s c0092s, C0416t c0416t, p045r.J j2, p044q.j jVar, R.a aVar2, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        int i5;
        boolean z3;
        int i6;
        p006c0.N nA;
        int i7;
        int i8;
        p045r.J j3;
        int i9;
        int i10;
        C0096w c0096w;
        C0089o c0089o2;
        long jB;
        C0416t c0416t2;
        C0092s c0092s2;
        p044q.j jVar2;
        C0089o c0089o3;
        int i11;
        V.o oVar3;
        boolean z4;
        p006c0.N n3;
        C0089o c0089o4;
        C0092s c0092s3;
        C0416t c0416t3;
        p045r.J j4;
        p044q.j jVar3;
        C0152w0 c0152w0T;
        int i12;
        rVar.W(-1694808287);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i13 = 2 & i3;
        if (i13 == 0) {
            if ((i2 & 48) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 32 : 16;
            }
            i5 = 4 & i3;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z3 = z2;
                    if (rVar.h(z3)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        nA = n2;
                        int i14 = rVar.g(nA) ? 2048 : 1024;
                        i4 |= i14;
                    } else {
                        nA = n2;
                    }
                    i4 |= i14;
                } else {
                    nA = n2;
                }
                if ((i2 & 24576) == 0) {
                    i4 |= 8192;
                }
                i7 = 196608 | i4;
                if ((1572864 & i2) == 0) {
                    i7 = 720896 | i4;
                }
                i8 = 128 & i3;
                if (i8 != 0) {
                    if ((12582912 & i2) == 0) {
                        j3 = j2;
                        if (rVar.g(j3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i7 |= i9;
                    }
                    i10 = i7 | 100663296;
                    if ((805306368 & i2) == 0) {
                        if (rVar.i(aVar2)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i10 |= i12;
                    }
                    if ((306783379 & i10) == 306783378 || !rVar.A()) {
                        rVar.R();
                        if ((i2 & 1) != 0 || rVar.z()) {
                            if (i13 != 0) {
                                oVar2 = V.l.f3043b;
                            }
                            if (i5 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 8) != 0) {
                                p045r.J j5 = AbstractC0090p.a;
                                float f2 = I.h.a;
                                i10 &= -7169;
                                nA = u0.a(5, rVar);
                            }
                            p045r.J j6 = AbstractC0090p.a;
                            c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                            c0089o2 = c0096w.f1274L;
                            if (c0089o2 == null) {
                                long j7 = C0316s.f4448f;
                                float f3 = I.h.a;
                                c0089o2 = new C0089o(j7, AbstractC0098y.b(c0096w, 26), j7, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                                c0096w.f1274L = c0089o2;
                            }
                            float f4 = I.h.a;
                            if (z3) {
                                rVar.U(-855870548);
                                jB = AbstractC0098y.c(24, rVar);
                                rVar.r(false);
                            } else {
                                rVar.U(-855783004);
                                jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                                rVar.r(false);
                            }
                            C0416t c0416tB = S1.a.b(f4, jB);
                            int i15 = (-3727361) & i10;
                            if (i8 != 0) {
                                j3 = AbstractC0090p.a;
                            }
                            c0416t2 = c0416tB;
                            c0092s2 = null;
                            jVar2 = null;
                            c0089o3 = c0089o2;
                            i11 = i15;
                        } else {
                            rVar.P();
                            if ((i3 & 8) != 0) {
                                i10 &= -7169;
                            }
                            i11 = i10 & (-3727361);
                            c0089o3 = c0089o;
                            c0092s2 = c0092s;
                            c0416t2 = c0416t;
                            jVar2 = jVar;
                        }
                        p045r.J j8 = j3;
                        V.o oVar4 = oVar2;
                        boolean z5 = z3;
                        p006c0.N n4 = nA;
                        rVar.s();
                        b(aVar, oVar4, z5, n4, c0089o3, c0092s2, c0416t2, j8, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                        oVar3 = oVar4;
                        z4 = z5;
                        n3 = n4;
                        c0089o4 = c0089o3;
                        c0092s3 = c0092s2;
                        c0416t3 = c0416t2;
                        j4 = j8;
                        jVar3 = jVar2;
                    } else {
                        rVar.P();
                        jVar3 = jVar;
                        j4 = j3;
                        oVar3 = oVar2;
                        z4 = z3;
                        n3 = nA;
                        c0089o4 = c0089o;
                        c0092s3 = c0092s;
                        c0416t3 = c0416t;
                    }
                    c0152w0T = rVar.t();
                    if (c0152w0T != null) {
                        c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
                    }
                }
                i7 |= 12582912;
                j3 = j2;
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (rVar.i(aVar2)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) == 306783378) {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j9 = AbstractC0090p.a;
                            float f5 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j10 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j11 = C0316s.f4448f;
                            float f6 = I.h.a;
                            c0089o2 = new C0089o(j11, AbstractC0098y.b(c0096w, 26), j11, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f7 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB2 = S1.a.b(f7, jB);
                        int i16 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB2;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i16;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j12 = AbstractC0090p.a;
                            float f8 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j13 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j14 = C0316s.f4448f;
                            float f9 = I.h.a;
                            c0089o2 = new C0089o(j14, AbstractC0098y.b(c0096w, 26), j14, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f10 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB3 = S1.a.b(f10, jB);
                        int i17 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB3;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i17;
                    }
                    p045r.J j15 = j3;
                    V.o oVar5 = oVar2;
                    boolean z6 = z3;
                    p006c0.N n5 = nA;
                    rVar.s();
                    b(aVar, oVar5, z6, n5, c0089o3, c0092s2, c0416t2, j15, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar5;
                    z4 = z6;
                    n3 = n5;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j15;
                    jVar3 = jVar2;
                } else {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j16 = AbstractC0090p.a;
                            float f11 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j17 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j18 = C0316s.f4448f;
                            float f12 = I.h.a;
                            c0089o2 = new C0089o(j18, AbstractC0098y.b(c0096w, 26), j18, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f13 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB4 = S1.a.b(f13, jB);
                        int i18 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB4;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i18;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j19 = AbstractC0090p.a;
                            float f14 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j110 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j111 = C0316s.f4448f;
                            float f15 = I.h.a;
                            c0089o2 = new C0089o(j111, AbstractC0098y.b(c0096w, 26), j111, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f16 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB5 = S1.a.b(f16, jB);
                        int i19 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB5;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i19;
                    }
                    p045r.J j112 = j3;
                    V.o oVar6 = oVar2;
                    boolean z7 = z3;
                    p006c0.N n6 = nA;
                    rVar.s();
                    b(aVar, oVar6, z7, n6, c0089o3, c0092s2, c0416t2, j112, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar6;
                    z4 = z7;
                    n3 = n6;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j112;
                    jVar3 = jVar2;
                }
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
                }
            }
            i4 |= 384;
            z3 = z2;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    nA = n2;
                    if (rVar.g(nA)) {
                    }
                    i4 |= i14;
                } else {
                    nA = n2;
                }
                i4 |= i14;
            } else {
                nA = n2;
            }
            if ((i2 & 24576) == 0) {
                i4 |= 8192;
            }
            i7 = 196608 | i4;
            if ((1572864 & i2) == 0) {
                i7 = 720896 | i4;
            }
            i8 = 128 & i3;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    j3 = j2;
                    if (rVar.g(j3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (rVar.i(aVar2)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) == 306783378) {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j113 = AbstractC0090p.a;
                            float f17 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j114 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j115 = C0316s.f4448f;
                            float f18 = I.h.a;
                            c0089o2 = new C0089o(j115, AbstractC0098y.b(c0096w, 26), j115, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f19 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB6 = S1.a.b(f19, jB);
                        int i110 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB6;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i110;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j116 = AbstractC0090p.a;
                            float f110 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j117 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j118 = C0316s.f4448f;
                            float f111 = I.h.a;
                            c0089o2 = new C0089o(j118, AbstractC0098y.b(c0096w, 26), j118, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f112 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB7 = S1.a.b(f112, jB);
                        int i111 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB7;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i111;
                    }
                    p045r.J j119 = j3;
                    V.o oVar7 = oVar2;
                    boolean z8 = z3;
                    p006c0.N n7 = nA;
                    rVar.s();
                    b(aVar, oVar7, z8, n7, c0089o3, c0092s2, c0416t2, j119, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar7;
                    z4 = z8;
                    n3 = n7;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j119;
                    jVar3 = jVar2;
                } else {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j1110 = AbstractC0090p.a;
                            float f113 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j1111 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j1112 = C0316s.f4448f;
                            float f114 = I.h.a;
                            c0089o2 = new C0089o(j1112, AbstractC0098y.b(c0096w, 26), j1112, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f115 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB8 = S1.a.b(f115, jB);
                        int i112 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB8;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i112;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j1113 = AbstractC0090p.a;
                            float f116 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j1114 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j1115 = C0316s.f4448f;
                            float f117 = I.h.a;
                            c0089o2 = new C0089o(j1115, AbstractC0098y.b(c0096w, 26), j1115, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f118 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB9 = S1.a.b(f118, jB);
                        int i113 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB9;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i113;
                    }
                    p045r.J j1116 = j3;
                    V.o oVar8 = oVar2;
                    boolean z9 = z3;
                    p006c0.N n8 = nA;
                    rVar.s();
                    b(aVar, oVar8, z9, n8, c0089o3, c0092s2, c0416t2, j1116, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar8;
                    z4 = z9;
                    n3 = n8;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j1116;
                    jVar3 = jVar2;
                }
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
                }
            }
            i7 |= 12582912;
            j3 = j2;
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j1117 = AbstractC0090p.a;
                        float f119 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j1118 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j1119 = C0316s.f4448f;
                        float f1110 = I.h.a;
                        c0089o2 = new C0089o(j1119, AbstractC0098y.b(c0096w, 26), j1119, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1111 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB10 = S1.a.b(f1111, jB);
                    int i114 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB10;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i114;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11110 = AbstractC0090p.a;
                        float f1112 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j11111 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11112 = C0316s.f4448f;
                        float f1113 = I.h.a;
                        c0089o2 = new C0089o(j11112, AbstractC0098y.b(c0096w, 26), j11112, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1114 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB11 = S1.a.b(f1114, jB);
                    int i115 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB11;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i115;
                }
                p045r.J j11113 = j3;
                V.o oVar9 = oVar2;
                boolean z10 = z3;
                p006c0.N n9 = nA;
                rVar.s();
                b(aVar, oVar9, z10, n9, c0089o3, c0092s2, c0416t2, j11113, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar9;
                z4 = z10;
                n3 = n9;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j11113;
                jVar3 = jVar2;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11114 = AbstractC0090p.a;
                        float f1115 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j11115 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11116 = C0316s.f4448f;
                        float f1116 = I.h.a;
                        c0089o2 = new C0089o(j11116, AbstractC0098y.b(c0096w, 26), j11116, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1117 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB12 = S1.a.b(f1117, jB);
                    int i116 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB12;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i116;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11117 = AbstractC0090p.a;
                        float f1118 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j11118 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11119 = C0316s.f4448f;
                        float f1119 = I.h.a;
                        c0089o2 = new C0089o(j11119, AbstractC0098y.b(c0096w, 26), j11119, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f11110 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB13 = S1.a.b(f11110, jB);
                    int i117 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB13;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i117;
                }
                p045r.J j111110 = j3;
                V.o oVar10 = oVar2;
                boolean z11 = z3;
                p006c0.N n10 = nA;
                rVar.s();
                b(aVar, oVar10, z11, n10, c0089o3, c0092s2, c0416t2, j111110, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar10;
                z4 = z11;
                n3 = n10;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j111110;
                jVar3 = jVar2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
            }
        }
        i4 |= 48;
        oVar2 = oVar;
        i5 = 4 & i3;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                if (rVar.h(z3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    nA = n2;
                    if (rVar.g(nA)) {
                    }
                    i4 |= i14;
                } else {
                    nA = n2;
                }
                i4 |= i14;
            } else {
                nA = n2;
            }
            if ((i2 & 24576) == 0) {
                i4 |= 8192;
            }
            i7 = 196608 | i4;
            if ((1572864 & i2) == 0) {
                i7 = 720896 | i4;
            }
            i8 = 128 & i3;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    j3 = j2;
                    if (rVar.g(j3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (rVar.i(aVar2)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) == 306783378) {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j111111 = AbstractC0090p.a;
                            float f11111 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j111112 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j111113 = C0316s.f4448f;
                            float f11112 = I.h.a;
                            c0089o2 = new C0089o(j111113, AbstractC0098y.b(c0096w, 26), j111113, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f11113 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB14 = S1.a.b(f11113, jB);
                        int i118 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB14;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i118;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j111114 = AbstractC0090p.a;
                            float f11114 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j111115 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j111116 = C0316s.f4448f;
                            float f11115 = I.h.a;
                            c0089o2 = new C0089o(j111116, AbstractC0098y.b(c0096w, 26), j111116, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f11116 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB15 = S1.a.b(f11116, jB);
                        int i119 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB15;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i119;
                    }
                    p045r.J j111117 = j3;
                    V.o oVar11 = oVar2;
                    boolean z12 = z3;
                    p006c0.N n11 = nA;
                    rVar.s();
                    b(aVar, oVar11, z12, n11, c0089o3, c0092s2, c0416t2, j111117, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar11;
                    z4 = z12;
                    n3 = n11;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j111117;
                    jVar3 = jVar2;
                } else {
                    rVar.R();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j111118 = AbstractC0090p.a;
                            float f11117 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j111119 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j1111110 = C0316s.f4448f;
                            float f11118 = I.h.a;
                            c0089o2 = new C0089o(j1111110, AbstractC0098y.b(c0096w, 26), j1111110, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f11119 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB16 = S1.a.b(f11119, jB);
                        int i1110 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB16;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i1110;
                    } else {
                        if (i13 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            p045r.J j1111111 = AbstractC0090p.a;
                            float f111110 = I.h.a;
                            i10 &= -7169;
                            nA = u0.a(5, rVar);
                        }
                        p045r.J j1111112 = AbstractC0090p.a;
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1274L;
                        if (c0089o2 == null) {
                            long j1111113 = C0316s.f4448f;
                            float f111111 = I.h.a;
                            c0089o2 = new C0089o(j1111113, AbstractC0098y.b(c0096w, 26), j1111113, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1274L = c0089o2;
                        }
                        float f111112 = I.h.a;
                        if (z3) {
                            rVar.U(-855870548);
                            jB = AbstractC0098y.c(24, rVar);
                            rVar.r(false);
                        } else {
                            rVar.U(-855783004);
                            jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                            rVar.r(false);
                        }
                        C0416t c0416tB17 = S1.a.b(f111112, jB);
                        int i1111 = (-3727361) & i10;
                        if (i8 != 0) {
                            j3 = AbstractC0090p.a;
                        }
                        c0416t2 = c0416tB17;
                        c0092s2 = null;
                        jVar2 = null;
                        c0089o3 = c0089o2;
                        i11 = i1111;
                    }
                    p045r.J j1111114 = j3;
                    V.o oVar12 = oVar2;
                    boolean z13 = z3;
                    p006c0.N n12 = nA;
                    rVar.s();
                    b(aVar, oVar12, z13, n12, c0089o3, c0092s2, c0416t2, j1111114, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                    oVar3 = oVar12;
                    z4 = z13;
                    n3 = n12;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j4 = j1111114;
                    jVar3 = jVar2;
                }
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
                }
            }
            i7 |= 12582912;
            j3 = j2;
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j1111115 = AbstractC0090p.a;
                        float f111113 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j1111116 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j1111117 = C0316s.f4448f;
                        float f111114 = I.h.a;
                        c0089o2 = new C0089o(j1111117, AbstractC0098y.b(c0096w, 26), j1111117, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f111115 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB18 = S1.a.b(f111115, jB);
                    int i1112 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB18;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1112;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j1111118 = AbstractC0090p.a;
                        float f111116 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j1111119 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11111110 = C0316s.f4448f;
                        float f111117 = I.h.a;
                        c0089o2 = new C0089o(j11111110, AbstractC0098y.b(c0096w, 26), j11111110, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f111118 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB19 = S1.a.b(f111118, jB);
                    int i1113 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB19;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1113;
                }
                p045r.J j11111111 = j3;
                V.o oVar13 = oVar2;
                boolean z14 = z3;
                p006c0.N n13 = nA;
                rVar.s();
                b(aVar, oVar13, z14, n13, c0089o3, c0092s2, c0416t2, j11111111, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar13;
                z4 = z14;
                n3 = n13;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j11111111;
                jVar3 = jVar2;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11111112 = AbstractC0090p.a;
                        float f111119 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j11111113 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11111114 = C0316s.f4448f;
                        float f1111110 = I.h.a;
                        c0089o2 = new C0089o(j11111114, AbstractC0098y.b(c0096w, 26), j11111114, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1111111 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB110 = S1.a.b(f1111111, jB);
                    int i1114 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB110;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1114;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11111115 = AbstractC0090p.a;
                        float f1111112 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j11111116 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j11111117 = C0316s.f4448f;
                        float f1111113 = I.h.a;
                        c0089o2 = new C0089o(j11111117, AbstractC0098y.b(c0096w, 26), j11111117, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1111114 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB111 = S1.a.b(f1111114, jB);
                    int i1115 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB111;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1115;
                }
                p045r.J j11111118 = j3;
                V.o oVar14 = oVar2;
                boolean z15 = z3;
                p006c0.N n14 = nA;
                rVar.s();
                b(aVar, oVar14, z15, n14, c0089o3, c0092s2, c0416t2, j11111118, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar14;
                z4 = z15;
                n3 = n14;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j11111118;
                jVar3 = jVar2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
            }
        }
        i4 |= 384;
        z3 = z2;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                nA = n2;
                if (rVar.g(nA)) {
                }
                i4 |= i14;
            } else {
                nA = n2;
            }
            i4 |= i14;
        } else {
            nA = n2;
        }
        if ((i2 & 24576) == 0) {
            i4 |= 8192;
        }
        i7 = 196608 | i4;
        if ((1572864 & i2) == 0) {
            i7 = 720896 | i4;
        }
        i8 = 128 & i3;
        if (i8 != 0) {
            if ((12582912 & i2) == 0) {
                j3 = j2;
                if (rVar.g(j3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i7 |= i9;
            }
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j11111119 = AbstractC0090p.a;
                        float f1111115 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j111111110 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j111111111 = C0316s.f4448f;
                        float f1111116 = I.h.a;
                        c0089o2 = new C0089o(j111111111, AbstractC0098y.b(c0096w, 26), j111111111, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f1111117 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB112 = S1.a.b(f1111117, jB);
                    int i1116 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB112;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1116;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j111111112 = AbstractC0090p.a;
                        float f1111118 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j111111113 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j111111114 = C0316s.f4448f;
                        float f1111119 = I.h.a;
                        c0089o2 = new C0089o(j111111114, AbstractC0098y.b(c0096w, 26), j111111114, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f11111110 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB113 = S1.a.b(f11111110, jB);
                    int i1117 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB113;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1117;
                }
                p045r.J j111111115 = j3;
                V.o oVar15 = oVar2;
                boolean z16 = z3;
                p006c0.N n15 = nA;
                rVar.s();
                b(aVar, oVar15, z16, n15, c0089o3, c0092s2, c0416t2, j111111115, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar15;
                z4 = z16;
                n3 = n15;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j111111115;
                jVar3 = jVar2;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j111111116 = AbstractC0090p.a;
                        float f11111111 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j111111117 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j111111118 = C0316s.f4448f;
                        float f11111112 = I.h.a;
                        c0089o2 = new C0089o(j111111118, AbstractC0098y.b(c0096w, 26), j111111118, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f11111113 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB114 = S1.a.b(f11111113, jB);
                    int i1118 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB114;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1118;
                } else {
                    if (i13 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        p045r.J j111111119 = AbstractC0090p.a;
                        float f11111114 = I.h.a;
                        i10 &= -7169;
                        nA = u0.a(5, rVar);
                    }
                    p045r.J j1111111110 = AbstractC0090p.a;
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1274L;
                    if (c0089o2 == null) {
                        long j1111111111 = C0316s.f4448f;
                        float f11111115 = I.h.a;
                        c0089o2 = new C0089o(j1111111111, AbstractC0098y.b(c0096w, 26), j1111111111, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1274L = c0089o2;
                    }
                    float f11111116 = I.h.a;
                    if (z3) {
                        rVar.U(-855870548);
                        jB = AbstractC0098y.c(24, rVar);
                        rVar.r(false);
                    } else {
                        rVar.U(-855783004);
                        jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                        rVar.r(false);
                    }
                    C0416t c0416tB115 = S1.a.b(f11111116, jB);
                    int i1119 = (-3727361) & i10;
                    if (i8 != 0) {
                        j3 = AbstractC0090p.a;
                    }
                    c0416t2 = c0416tB115;
                    c0092s2 = null;
                    jVar2 = null;
                    c0089o3 = c0089o2;
                    i11 = i1119;
                }
                p045r.J j1111111112 = j3;
                V.o oVar16 = oVar2;
                boolean z17 = z3;
                p006c0.N n16 = nA;
                rVar.s();
                b(aVar, oVar16, z17, n16, c0089o3, c0092s2, c0416t2, j1111111112, jVar2, aVar2, rVar, i11 & 2147483646, 0);
                oVar3 = oVar16;
                z4 = z17;
                n3 = n16;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j4 = j1111111112;
                jVar3 = jVar2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
            }
        }
        i7 |= 12582912;
        j3 = j2;
        i10 = i7 | 100663296;
        if ((805306368 & i2) == 0) {
            if (rVar.i(aVar2)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i10 |= i12;
        }
        if ((306783379 & i10) == 306783378) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    oVar2 = V.l.f3043b;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j1111111113 = AbstractC0090p.a;
                    float f11111117 = I.h.a;
                    i10 &= -7169;
                    nA = u0.a(5, rVar);
                }
                p045r.J j1111111114 = AbstractC0090p.a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1274L;
                if (c0089o2 == null) {
                    long j1111111115 = C0316s.f4448f;
                    float f11111118 = I.h.a;
                    c0089o2 = new C0089o(j1111111115, AbstractC0098y.b(c0096w, 26), j1111111115, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1274L = c0089o2;
                }
                float f11111119 = I.h.a;
                if (z3) {
                    rVar.U(-855870548);
                    jB = AbstractC0098y.c(24, rVar);
                    rVar.r(false);
                } else {
                    rVar.U(-855783004);
                    jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                    rVar.r(false);
                }
                C0416t c0416tB116 = S1.a.b(f11111119, jB);
                int i11110 = (-3727361) & i10;
                if (i8 != 0) {
                    j3 = AbstractC0090p.a;
                }
                c0416t2 = c0416tB116;
                c0092s2 = null;
                jVar2 = null;
                c0089o3 = c0089o2;
                i11 = i11110;
            } else {
                if (i13 != 0) {
                    oVar2 = V.l.f3043b;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j1111111116 = AbstractC0090p.a;
                    float f111111110 = I.h.a;
                    i10 &= -7169;
                    nA = u0.a(5, rVar);
                }
                p045r.J j1111111117 = AbstractC0090p.a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1274L;
                if (c0089o2 == null) {
                    long j1111111118 = C0316s.f4448f;
                    float f111111111 = I.h.a;
                    c0089o2 = new C0089o(j1111111118, AbstractC0098y.b(c0096w, 26), j1111111118, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1274L = c0089o2;
                }
                float f111111112 = I.h.a;
                if (z3) {
                    rVar.U(-855870548);
                    jB = AbstractC0098y.c(24, rVar);
                    rVar.r(false);
                } else {
                    rVar.U(-855783004);
                    jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                    rVar.r(false);
                }
                C0416t c0416tB117 = S1.a.b(f111111112, jB);
                int i11111 = (-3727361) & i10;
                if (i8 != 0) {
                    j3 = AbstractC0090p.a;
                }
                c0416t2 = c0416tB117;
                c0092s2 = null;
                jVar2 = null;
                c0089o3 = c0089o2;
                i11 = i11111;
            }
            p045r.J j1111111119 = j3;
            V.o oVar17 = oVar2;
            boolean z18 = z3;
            p006c0.N n17 = nA;
            rVar.s();
            b(aVar, oVar17, z18, n17, c0089o3, c0092s2, c0416t2, j1111111119, jVar2, aVar2, rVar, i11 & 2147483646, 0);
            oVar3 = oVar17;
            z4 = z18;
            n3 = n17;
            c0089o4 = c0089o3;
            c0092s3 = c0092s2;
            c0416t3 = c0416t2;
            j4 = j1111111119;
            jVar3 = jVar2;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    oVar2 = V.l.f3043b;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j11111111110 = AbstractC0090p.a;
                    float f111111113 = I.h.a;
                    i10 &= -7169;
                    nA = u0.a(5, rVar);
                }
                p045r.J j11111111111 = AbstractC0090p.a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1274L;
                if (c0089o2 == null) {
                    long j11111111112 = C0316s.f4448f;
                    float f111111114 = I.h.a;
                    c0089o2 = new C0089o(j11111111112, AbstractC0098y.b(c0096w, 26), j11111111112, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1274L = c0089o2;
                }
                float f111111115 = I.h.a;
                if (z3) {
                    rVar.U(-855870548);
                    jB = AbstractC0098y.c(24, rVar);
                    rVar.r(false);
                } else {
                    rVar.U(-855783004);
                    jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                    rVar.r(false);
                }
                C0416t c0416tB118 = S1.a.b(f111111115, jB);
                int i11112 = (-3727361) & i10;
                if (i8 != 0) {
                    j3 = AbstractC0090p.a;
                }
                c0416t2 = c0416tB118;
                c0092s2 = null;
                jVar2 = null;
                c0089o3 = c0089o2;
                i11 = i11112;
            } else {
                if (i13 != 0) {
                    oVar2 = V.l.f3043b;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    p045r.J j11111111113 = AbstractC0090p.a;
                    float f111111116 = I.h.a;
                    i10 &= -7169;
                    nA = u0.a(5, rVar);
                }
                p045r.J j11111111114 = AbstractC0090p.a;
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1274L;
                if (c0089o2 == null) {
                    long j11111111115 = C0316s.f4448f;
                    float f111111117 = I.h.a;
                    c0089o2 = new C0089o(j11111111115, AbstractC0098y.b(c0096w, 26), j11111111115, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1274L = c0089o2;
                }
                float f111111118 = I.h.a;
                if (z3) {
                    rVar.U(-855870548);
                    jB = AbstractC0098y.c(24, rVar);
                    rVar.r(false);
                } else {
                    rVar.U(-855783004);
                    jB = C0316s.b(0.12f, AbstractC0098y.c(24, rVar));
                    rVar.r(false);
                }
                C0416t c0416tB119 = S1.a.b(f111111118, jB);
                int i11113 = (-3727361) & i10;
                if (i8 != 0) {
                    j3 = AbstractC0090p.a;
                }
                c0416t2 = c0416tB119;
                c0092s2 = null;
                jVar2 = null;
                c0089o3 = c0089o2;
                i11 = i11113;
            }
            p045r.J j11111111116 = j3;
            V.o oVar18 = oVar2;
            boolean z19 = z3;
            p006c0.N n18 = nA;
            rVar.s();
            b(aVar, oVar18, z19, n18, c0089o3, c0092s2, c0416t2, j11111111116, jVar2, aVar2, rVar, i11 & 2147483646, 0);
            oVar3 = oVar18;
            z4 = z19;
            n3 = n18;
            c0089o4 = c0089o3;
            c0092s3 = c0092s2;
            c0416t3 = c0416t2;
            j4 = j11111111116;
            jVar3 = jVar2;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0095v(aVar, oVar3, z4, n3, c0089o4, c0092s3, c0416t3, j4, jVar3, aVar2, i2, i3, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x0104  */
    /* JADX WARN: Code duplicated, block: B:69:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void f(E1.a aVar, V.o oVar, boolean z2, p006c0.N n2, C0089o c0089o, C0092s c0092s, C0416t c0416t, p045r.J j2, p044q.j jVar, R.a aVar2, J.r rVar, int i2, int i3) {
        int i4;
        V.o oVar2;
        int i5;
        int i6;
        int i7;
        p045r.J j3;
        int i8;
        int i9;
        C0096w c0096w;
        C0089o c0089o2;
        int i10;
        p006c0.N n3;
        C0092s c0092s2;
        C0416t c0416t2;
        p044q.j jVar2;
        V.o oVar3;
        p045r.J j4;
        C0089o c0089o3;
        boolean z3;
        V.o oVar4;
        p006c0.N n4;
        C0089o c0089o4;
        C0092s c0092s3;
        C0416t c0416t3;
        p045r.J j5;
        p044q.j jVar3;
        boolean z4;
        C0152w0 c0152w0T;
        int i11;
        rVar.W(-2106428362);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = 2 & i3;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                oVar2 = oVar;
                i4 |= rVar.g(oVar2) ? 32 : 16;
            }
            i5 = i4 | 384;
            if ((i2 & 3072) == 0) {
                i5 = i4 | 1408;
            }
            if ((i2 & 24576) == 0) {
                i5 |= 8192;
            }
            i6 = 1769472 | i5;
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((12582912 & i2) == 0) {
                    j3 = j2;
                    if (rVar.g(j3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i6 |= i8;
                }
                i9 = i6 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (rVar.i(aVar2)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i9 |= i11;
                }
                if ((306783379 & i9) == 306783378 || !rVar.A()) {
                    rVar.R();
                    if ((i2 & 1) != 0 || rVar.z()) {
                        if (i12 != 0) {
                            oVar2 = V.l.f3043b;
                        }
                        p045r.J j6 = AbstractC0090p.a;
                        p006c0.N nA = u0.a(5, rVar);
                        c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                        c0089o2 = c0096w.f1275M;
                        if (c0089o2 == null) {
                            long j7 = C0316s.f4448f;
                            c0089o2 = new C0089o(j7, AbstractC0098y.b(c0096w, 26), j7, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                            c0096w.f1275M = c0089o2;
                        }
                        i10 = i9 & (-64513);
                        if (i7 != 0) {
                            j3 = AbstractC0090p.f1216b;
                        }
                        n3 = nA;
                        c0092s2 = null;
                        c0416t2 = null;
                        jVar2 = null;
                        oVar3 = oVar2;
                        j4 = j3;
                        c0089o3 = c0089o2;
                        z3 = true;
                    } else {
                        rVar.P();
                        i10 = i9 & (-64513);
                        z3 = z2;
                        n3 = n2;
                        c0089o3 = c0089o;
                        c0092s2 = c0092s;
                        c0416t2 = c0416t;
                        jVar2 = jVar;
                        oVar3 = oVar2;
                        j4 = j3;
                    }
                    rVar.s();
                    b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
                    oVar4 = oVar3;
                    n4 = n3;
                    c0089o4 = c0089o3;
                    c0092s3 = c0092s2;
                    c0416t3 = c0416t2;
                    j5 = j4;
                    jVar3 = jVar2;
                    z4 = z3;
                } else {
                    rVar.P();
                    c0089o4 = c0089o;
                    c0092s3 = c0092s;
                    c0416t3 = c0416t;
                    jVar3 = jVar;
                    oVar4 = oVar2;
                    j5 = j3;
                    z4 = z2;
                    n4 = n2;
                }
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new C0095v(aVar, oVar4, z4, n4, c0089o4, c0092s3, c0416t3, j5, jVar3, aVar2, i2, i3, 2);
                }
            }
            i6 = 14352384 | i5;
            j3 = j2;
            i9 = i6 | 100663296;
            if ((805306368 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i9 |= i11;
            }
            if ((306783379 & i9) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j8 = AbstractC0090p.a;
                    p006c0.N nA2 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j9 = C0316s.f4448f;
                        c0089o2 = new C0089o(j9, AbstractC0098y.b(c0096w, 26), j9, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA2;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                } else {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j10 = AbstractC0090p.a;
                    p006c0.N nA3 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j11 = C0316s.f4448f;
                        c0089o2 = new C0089o(j11, AbstractC0098y.b(c0096w, 26), j11, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA3;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                }
                rVar.s();
                b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
                oVar4 = oVar3;
                n4 = n3;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j5 = j4;
                jVar3 = jVar2;
                z4 = z3;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j12 = AbstractC0090p.a;
                    p006c0.N nA4 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j13 = C0316s.f4448f;
                        c0089o2 = new C0089o(j13, AbstractC0098y.b(c0096w, 26), j13, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA4;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                } else {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j14 = AbstractC0090p.a;
                    p006c0.N nA5 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j15 = C0316s.f4448f;
                        c0089o2 = new C0089o(j15, AbstractC0098y.b(c0096w, 26), j15, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA5;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                }
                rVar.s();
                b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
                oVar4 = oVar3;
                n4 = n3;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j5 = j4;
                jVar3 = jVar2;
                z4 = z3;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar4, z4, n4, c0089o4, c0092s3, c0416t3, j5, jVar3, aVar2, i2, i3, 2);
            }
        }
        i4 |= 48;
        oVar2 = oVar;
        i5 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i5 = i4 | 1408;
        }
        if ((i2 & 24576) == 0) {
            i5 |= 8192;
        }
        i6 = 1769472 | i5;
        i7 = i3 & 128;
        if (i7 != 0) {
            if ((12582912 & i2) == 0) {
                j3 = j2;
                if (rVar.g(j3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i6 |= i8;
            }
            i9 = i6 | 100663296;
            if ((805306368 & i2) == 0) {
                if (rVar.i(aVar2)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i9 |= i11;
            }
            if ((306783379 & i9) == 306783378) {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j16 = AbstractC0090p.a;
                    p006c0.N nA6 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j17 = C0316s.f4448f;
                        c0089o2 = new C0089o(j17, AbstractC0098y.b(c0096w, 26), j17, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA6;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                } else {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j18 = AbstractC0090p.a;
                    p006c0.N nA7 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j19 = C0316s.f4448f;
                        c0089o2 = new C0089o(j19, AbstractC0098y.b(c0096w, 26), j19, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA7;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                }
                rVar.s();
                b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
                oVar4 = oVar3;
                n4 = n3;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j5 = j4;
                jVar3 = jVar2;
                z4 = z3;
            } else {
                rVar.R();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j110 = AbstractC0090p.a;
                    p006c0.N nA8 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j111 = C0316s.f4448f;
                        c0089o2 = new C0089o(j111, AbstractC0098y.b(c0096w, 26), j111, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA8;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                } else {
                    if (i12 != 0) {
                        oVar2 = V.l.f3043b;
                    }
                    p045r.J j112 = AbstractC0090p.a;
                    p006c0.N nA9 = u0.a(5, rVar);
                    c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                    c0089o2 = c0096w.f1275M;
                    if (c0089o2 == null) {
                        long j113 = C0316s.f4448f;
                        c0089o2 = new C0089o(j113, AbstractC0098y.b(c0096w, 26), j113, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                        c0096w.f1275M = c0089o2;
                    }
                    i10 = i9 & (-64513);
                    if (i7 != 0) {
                        j3 = AbstractC0090p.f1216b;
                    }
                    n3 = nA9;
                    c0092s2 = null;
                    c0416t2 = null;
                    jVar2 = null;
                    oVar3 = oVar2;
                    j4 = j3;
                    c0089o3 = c0089o2;
                    z3 = true;
                }
                rVar.s();
                b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
                oVar4 = oVar3;
                n4 = n3;
                c0089o4 = c0089o3;
                c0092s3 = c0092s2;
                c0416t3 = c0416t2;
                j5 = j4;
                jVar3 = jVar2;
                z4 = z3;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new C0095v(aVar, oVar4, z4, n4, c0089o4, c0092s3, c0416t3, j5, jVar3, aVar2, i2, i3, 2);
            }
        }
        i6 = 14352384 | i5;
        j3 = j2;
        i9 = i6 | 100663296;
        if ((805306368 & i2) == 0) {
            if (rVar.i(aVar2)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i9 |= i11;
        }
        if ((306783379 & i9) == 306783378) {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    oVar2 = V.l.f3043b;
                }
                p045r.J j114 = AbstractC0090p.a;
                p006c0.N nA10 = u0.a(5, rVar);
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1275M;
                if (c0089o2 == null) {
                    long j115 = C0316s.f4448f;
                    c0089o2 = new C0089o(j115, AbstractC0098y.b(c0096w, 26), j115, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1275M = c0089o2;
                }
                i10 = i9 & (-64513);
                if (i7 != 0) {
                    j3 = AbstractC0090p.f1216b;
                }
                n3 = nA10;
                c0092s2 = null;
                c0416t2 = null;
                jVar2 = null;
                oVar3 = oVar2;
                j4 = j3;
                c0089o3 = c0089o2;
                z3 = true;
            } else {
                if (i12 != 0) {
                    oVar2 = V.l.f3043b;
                }
                p045r.J j116 = AbstractC0090p.a;
                p006c0.N nA11 = u0.a(5, rVar);
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1275M;
                if (c0089o2 == null) {
                    long j117 = C0316s.f4448f;
                    c0089o2 = new C0089o(j117, AbstractC0098y.b(c0096w, 26), j117, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1275M = c0089o2;
                }
                i10 = i9 & (-64513);
                if (i7 != 0) {
                    j3 = AbstractC0090p.f1216b;
                }
                n3 = nA11;
                c0092s2 = null;
                c0416t2 = null;
                jVar2 = null;
                oVar3 = oVar2;
                j4 = j3;
                c0089o3 = c0089o2;
                z3 = true;
            }
            rVar.s();
            b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
            oVar4 = oVar3;
            n4 = n3;
            c0089o4 = c0089o3;
            c0092s3 = c0092s2;
            c0416t3 = c0416t2;
            j5 = j4;
            jVar3 = jVar2;
            z4 = z3;
        } else {
            rVar.R();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    oVar2 = V.l.f3043b;
                }
                p045r.J j118 = AbstractC0090p.a;
                p006c0.N nA12 = u0.a(5, rVar);
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1275M;
                if (c0089o2 == null) {
                    long j119 = C0316s.f4448f;
                    c0089o2 = new C0089o(j119, AbstractC0098y.b(c0096w, 26), j119, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1275M = c0089o2;
                }
                i10 = i9 & (-64513);
                if (i7 != 0) {
                    j3 = AbstractC0090p.f1216b;
                }
                n3 = nA12;
                c0092s2 = null;
                c0416t2 = null;
                jVar2 = null;
                oVar3 = oVar2;
                j4 = j3;
                c0089o3 = c0089o2;
                z3 = true;
            } else {
                if (i12 != 0) {
                    oVar2 = V.l.f3043b;
                }
                p045r.J j1110 = AbstractC0090p.a;
                p006c0.N nA13 = u0.a(5, rVar);
                c0096w = (C0096w) rVar.l(AbstractC0098y.a);
                c0089o2 = c0096w.f1275M;
                if (c0089o2 == null) {
                    long j1111 = C0316s.f4448f;
                    c0089o2 = new C0089o(j1111, AbstractC0098y.b(c0096w, 26), j1111, C0316s.b(0.38f, AbstractC0098y.b(c0096w, 18)));
                    c0096w.f1275M = c0089o2;
                }
                i10 = i9 & (-64513);
                if (i7 != 0) {
                    j3 = AbstractC0090p.f1216b;
                }
                n3 = nA13;
                c0092s2 = null;
                c0416t2 = null;
                jVar2 = null;
                oVar3 = oVar2;
                j4 = j3;
                c0089o3 = c0089o2;
                z3 = true;
            }
            rVar.s();
            b(aVar, oVar3, z3, n3, c0089o3, c0092s2, c0416t2, j4, jVar2, aVar2, rVar, i10 & 2147483646, 0);
            oVar4 = oVar3;
            n4 = n3;
            c0089o4 = c0089o3;
            c0092s3 = c0092s2;
            c0416t3 = c0416t2;
            j5 = j4;
            jVar3 = jVar2;
            z4 = z3;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0095v(aVar, oVar4, z4, n4, c0089o4, c0092s3, c0416t3, j5, jVar3, aVar2, i2, i3, 2);
        }
    }

    public static C0096w g(J.r rVar) {
        return (C0096w) rVar.l(AbstractC0098y.a);
    }

    public static M0 h(J.r rVar) {
        return (M0) rVar.l(N0.a);
    }
}
