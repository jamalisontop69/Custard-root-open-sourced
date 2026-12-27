package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import android.graphics.Path;
import java.util.List;
import p006c0.C0307i;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public static final long a = p006c0.I.d(4286703037L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f3358b = p006c0.I.d(4294939535L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f3359c = p006c0.I.d(4294955898L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f3360d = p006c0.I.d(4287416575L);

    public static final void a(List list, V.o oVar, E1.a aVar, J.r rVar, int i2) {
        int i3;
        F1.j.e(list, "lines");
        F1.j.e(aVar, "onCopy");
        rVar.W(756437752);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            p048s.x xVarA = p048s.A.a(rVar);
            Integer numValueOf = Integer.valueOf(list.size());
            rVar.U(-1120253083);
            boolean zI = rVar.i(list) | rVar.g(xVarA);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                objK = new D(list, xVarA, null);
                rVar.e0(objK);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK, rVar, numValueOf);
            G.y0.a(oVar.g(androidx.compose.foundation.layout.d.f4069c), p063x.e.a(16), C0316s.b(0.9f, ((C0316s) e1.f3603k.getValue()).a), 0.0f, S1.a.b(1, C0316s.b(0.8f, ((C0316s) e1.f3600h.getValue()).a)), R.f.b(1670761555, new E(aVar, list, xVarA, 0), rVar), rVar, 12582912, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new B(list, oVar, aVar, i2, 0);
        }
    }

    public static final void b(final long j2, final V.o oVar, J.r rVar, final int i2) {
        int i3;
        rVar.W(1836896380);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i4 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            oVar = V.l.f3043b;
            V.o oVarG = androidx.compose.foundation.layout.d.g(oVar, 10);
            rVar.U(593182257);
            boolean z2 = (i4 & 14) == 4;
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new E1.c() { // from class: Y1.x
                    @Override // E1.c
                    public final Object k(Object obj) {
                        p010e0.d dVar = (p010e0.d) obj;
                        F1.j.e(dVar, "$this$Canvas");
                        long j3 = j2;
                        dVar.S(C0316s.b(0.25f, j3), p003b0.f.c(dVar.c()) / 2.0f, (120 & 4) != 0 ? dVar.P() : 0L, 1.0f, p010e0.g.a, null, 3);
                        dVar.S(j3, p003b0.f.c(dVar.c()) / 3.2f, (120 & 4) != 0 ? dVar.P() : 0L, 1.0f, p010e0.g.a, null, 3);
                        return p050s1.m.a;
                    }
                };
                rVar.e0(objK);
            }
            rVar.r(false);
            S1.b.k(oVarG, (E1.c) objK, rVar, 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.y
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iW = C0114d.W(i2 | 1);
                    F.b(j2, oVar, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static final void c(final boolean z2, final E1.c cVar, V.o oVar, boolean z3, J.r rVar, final int i2, final int i3) {
        int i4;
        boolean z4;
        final V.o oVar2;
        final boolean z5;
        C0152w0 c0152w0T;
        rVar.W(1654790089);
        if ((i2 & 6) == 0) {
            i4 = (rVar.h(z2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.i(cVar) ? 32 : 16;
        }
        int i5 = i4 | 384;
        int i6 = i3 & 8;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                z4 = z3;
                i5 |= rVar.h(z4) ? 2048 : 1024;
            }
            if ((i5 & 1171) == 1170 || !rVar.A()) {
                V.l lVar = V.l.f3043b;
                if (i6 != 0) {
                    z4 = true;
                }
                boolean z6 = z4;
                J.X0 x2 = AbstractC0098y.a;
                long j2 = ((C0096w) rVar.l(x2)).f1278b;
                long jD = e1.d();
                long jD2 = e1.d();
                long jF = e1.f();
                C0135n0 c0135n0 = e1.f3599g;
                long j3 = ((C0316s) c0135n0.getValue()).a;
                long jB = C0316s.b(0.6f, e1.f());
                long jB2 = C0316s.b(0.65f, ((C0096w) rVar.l(x2)).f1278b);
                long jB3 = C0316s.b(0.42f, e1.d());
                long jB4 = C0316s.b(0.42f, e1.d());
                long jB5 = C0316s.b(0.6f, e1.f());
                long jB6 = C0316s.b(0.7f, ((C0316s) c0135n0.getValue()).a);
                long jB7 = C0316s.b(0.36f, e1.f());
                float f2 = I.l.a;
                androidx.compose.material3.a.a(z2, cVar, lVar, null, z6, new G.z0(j2, jD, jD2, AbstractC0098y.c(11, rVar), jF, j3, jB, AbstractC0098y.c(39, rVar), jB2, jB3, jB4, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(18, rVar)), ((C0096w) rVar.l(x2)).p), jB5, jB6, jB7, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(39, rVar)), ((C0096w) rVar.l(x2)).p)), null, rVar, (i5 & 1022) | ((i5 << 3) & 57344));
                oVar2 = lVar;
                z5 = z6;
            } else {
                rVar.P();
                oVar2 = oVar;
                z5 = z4;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new E1.e() { // from class: Y1.C
                    @Override // E1.e
                    public final Object i(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        F.c(z2, cVar, oVar2, z5, (J.r) obj, C0114d.W(i2 | 1), i3);
                        return p050s1.m.a;
                    }
                };
            }
        }
        i5 = i4 | 3456;
        z4 = z3;
        if ((i5 & 1171) == 1170) {
            V.l lVar2 = V.l.f3043b;
            if (i6 != 0) {
                z4 = true;
            }
            boolean z7 = z4;
            J.X0 x3 = AbstractC0098y.a;
            long j4 = ((C0096w) rVar.l(x3)).f1278b;
            long jD3 = e1.d();
            long jD4 = e1.d();
            long jF2 = e1.f();
            C0135n0 c0135n1 = e1.f3599g;
            long j5 = ((C0316s) c0135n1.getValue()).a;
            long jB8 = C0316s.b(0.6f, e1.f());
            long jB9 = C0316s.b(0.65f, ((C0096w) rVar.l(x3)).f1278b);
            long jB10 = C0316s.b(0.42f, e1.d());
            long jB11 = C0316s.b(0.42f, e1.d());
            long jB12 = C0316s.b(0.6f, e1.f());
            long jB13 = C0316s.b(0.7f, ((C0316s) c0135n1.getValue()).a);
            long jB14 = C0316s.b(0.36f, e1.f());
            float f3 = I.l.a;
            androidx.compose.material3.a.a(z2, cVar, lVar2, null, z7, new G.z0(j4, jD3, jD4, AbstractC0098y.c(11, rVar), jF2, j5, jB8, AbstractC0098y.c(39, rVar), jB9, jB10, jB11, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(18, rVar)), ((C0096w) rVar.l(x3)).p), jB12, jB13, jB14, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(39, rVar)), ((C0096w) rVar.l(x3)).p)), null, rVar, (i5 & 1022) | ((i5 << 3) & 57344));
            oVar2 = lVar2;
            z5 = z7;
        } else {
            V.l lVar3 = V.l.f3043b;
            if (i6 != 0) {
                z4 = true;
            }
            boolean z8 = z4;
            J.X0 x4 = AbstractC0098y.a;
            long j6 = ((C0096w) rVar.l(x4)).f1278b;
            long jD5 = e1.d();
            long jD6 = e1.d();
            long jF3 = e1.f();
            C0135n0 c0135n2 = e1.f3599g;
            long j7 = ((C0316s) c0135n2.getValue()).a;
            long jB15 = C0316s.b(0.6f, e1.f());
            long jB16 = C0316s.b(0.65f, ((C0096w) rVar.l(x4)).f1278b);
            long jB17 = C0316s.b(0.42f, e1.d());
            long jB18 = C0316s.b(0.42f, e1.d());
            long jB19 = C0316s.b(0.6f, e1.f());
            long jB110 = C0316s.b(0.7f, ((C0316s) c0135n2.getValue()).a);
            long jB111 = C0316s.b(0.36f, e1.f());
            float f4 = I.l.a;
            androidx.compose.material3.a.a(z2, cVar, lVar3, null, z8, new G.z0(j6, jD5, jD6, AbstractC0098y.c(11, rVar), jF3, j7, jB15, AbstractC0098y.c(39, rVar), jB16, jB17, jB18, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(18, rVar)), ((C0096w) rVar.l(x4)).p), jB19, jB110, jB111, p006c0.I.l(C0316s.b(0.38f, AbstractC0098y.c(39, rVar)), ((C0096w) rVar.l(x4)).p)), null, rVar, (i5 & 1022) | ((i5 << 3) & 57344));
            oVar2 = lVar3;
            z5 = z8;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.C
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    F.c(z2, cVar, oVar2, z5, (J.r) obj, C0114d.W(i2 | 1), i3);
                    return p050s1.m.a;
                }
            };
        }
    }

    public static final void d(final long j2, final long j3, final V.o oVar, J.r rVar, final int i2) {
        int i3;
        rVar.W(-1153964392);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(j3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            rVar.U(-1955628649);
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new E1.c() { // from class: Y1.z
                    @Override // E1.c
                    public final Object k(Object obj) {
                        p010e0.d dVar = (p010e0.d) obj;
                        F1.j.e(dVar, "$this$Canvas");
                        float fD = p003b0.f.d(dVar.c());
                        float fB = p003b0.f.b(dVar.c());
                        C0307i c0307iH = p006c0.I.h();
                        float f2 = fD * 0.5f;
                        Path path = c0307iH.a;
                        path.moveTo(f2, fB * 0.12f);
                        float f3 = 0.85f * fB;
                        path.lineTo(0.9f * fD, f3);
                        path.lineTo(0.1f * fD, f3);
                        path.close();
                        p010e0.g gVar = p010e0.g.a;
                        long j4 = j2;
                        dVar.p(c0307iH, j4, 1.0f, gVar, null, 3);
                        dVar.p(c0307iH, j4, 1.0f, new p010e0.h(fD * 0.12f, 0.0f, 1, 1, 18), null, 3);
                        long j5 = j3;
                        dVar.K(j5, S1.b.v(f2, 0.36f * fB), S1.b.v(f2, 0.61f * fB), fD * 0.105f, (480 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                        dVar.S(j5, fD * 0.058f, (120 & 4) != 0 ? dVar.P() : S1.b.v(f2, fB * 0.74f), 1.0f, p010e0.g.a, null, 3);
                        return p050s1.m.a;
                    }
                };
                rVar.e0(objK);
            }
            rVar.r(false);
            S1.b.k(oVar, (E1.c) objK, rVar, (i3 >> 6) & 14);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.A
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iW = C0114d.W(i2 | 1);
                    long j4 = j3;
                    V.o oVar2 = oVar;
                    F.d(j2, j4, oVar2, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }
}
