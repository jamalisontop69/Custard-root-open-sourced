package p046r0;

import A.y;
import C.C0012a;
import C.S;
import E1.e;
import F1.j;
import J.C0114d;
import J.C0132m;
import J.C0136o;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.r;
import S1.b;
import V.a;
import V.o;
import p003b0.c;
import p003b0.d;
import p003b0.f;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.D;
import p052t0.InterfaceC0538j;
import p052t0.N;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {
    public static final K a = new K(3);

    public static final long a(float f2, float f3) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        int i2 = U.f6284b;
        return jFloatToRawIntBits;
    }

    public static final void b(o oVar, e eVar, r rVar, int i2) {
        int i3;
        rVar.W(-1298353104);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(eVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = new Y(K.f6269i);
                rVar.e0(objK);
            }
            c((Y) objK, oVar, eVar, rVar, (i3 << 3) & 1008);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new S(oVar, eVar, i2, 2);
        }
    }

    public static final void c(Y y2, o oVar, e eVar, r rVar, int i2) {
        int i3;
        rVar.W(-511989831);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(y2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(eVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            int i4 = rVar.f1964P;
            C0136o c0136oO = C0114d.O(rVar);
            o oVarD = a.d(rVar, oVar);
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            C0542n c0542n = C0542n.f6856k;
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
            C0114d.T(y2.f6288c, rVar, y2);
            C0114d.T(y2.f6289d, rVar, c0136oO);
            C0114d.T(y2.f6290e, rVar, eVar);
            InterfaceC0538j.f6850e.getClass();
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            rVar.r(true);
            if (rVar.A()) {
                rVar.U(-26502501);
                rVar.r(false);
            } else {
                rVar.U(-26580342);
                boolean zI = rVar.i(y2);
                Object objK = rVar.K();
                if (zI || objK == C0132m.a) {
                    objK = new y(y2, 24);
                    rVar.e0(objK);
                }
                C0114d.g((E1.a) objK, rVar);
                rVar.r(false);
            }
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(y2, oVar, eVar, i2, 6);
        }
    }

    public static final d d(r rVar) {
        r rVarT = rVar.T();
        return rVarT != null ? rVarT.d(rVar, true) : new d(0.0f, 0.0f, (int) (rVar.i() >> 32), (int) (rVar.i() & 4294967295L));
    }

    public static final d e(r rVar) {
        r rVarG = g(rVar);
        float fI = (int) (rVarG.i() >> 32);
        float fI2 = (int) (rVarG.i() & 4294967295L);
        d dVarD = g(rVar).d(rVar, true);
        float f2 = dVarD.a;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > fI) {
            f2 = fI;
        }
        float f3 = dVarD.f4366b;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > fI2) {
            f3 = fI2;
        }
        float f4 = dVarD.f4367c;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 <= fI) {
            fI = f4;
        }
        float f5 = dVarD.f4368d;
        float f6 = f5 >= 0.0f ? f5 : 0.0f;
        if (f6 <= fI2) {
            fI2 = f6;
        }
        if (f2 == fI || f3 == fI2) {
            return d.f4365e;
        }
        long jA = rVarG.A(b.v(f2, f3));
        long jA2 = rVarG.A(b.v(fI, f3));
        long jA3 = rVarG.A(b.v(fI, fI2));
        long jA4 = rVarG.A(b.v(f2, fI2));
        float fD = c.d(jA);
        float fD2 = c.d(jA2);
        float fD3 = c.d(jA4);
        float fD4 = c.d(jA3);
        float fMin = Math.min(fD, Math.min(fD2, Math.min(fD3, fD4)));
        float fMax = Math.max(fD, Math.max(fD2, Math.max(fD3, fD4)));
        float fE = c.e(jA);
        float fE2 = c.e(jA2);
        float fE3 = c.e(jA4);
        float fE4 = c.e(jA3);
        return new d(fMin, Math.min(fE, Math.min(fE2, Math.min(fE3, fE4))), fMax, Math.max(fE, Math.max(fE2, Math.max(fE3, fE4))));
    }

    public static final boolean f(int i2, int i3) {
        return i2 == i3;
    }

    public static final r g(r rVar) {
        r rVar2;
        r rVarT = rVar.T();
        while (true) {
            r rVar3 = rVarT;
            rVar2 = rVar;
            rVar = rVar3;
            if (rVar == null) {
                break;
            }
            rVarT = rVar.T();
        }
        Z z2 = rVar2 instanceof Z ? (Z) rVar2 : null;
        if (z2 == null) {
            return rVar2;
        }
        Z z3 = z2.f6806v;
        while (true) {
            Z z4 = z3;
            Z z5 = z2;
            z2 = z4;
            if (z2 == null) {
                return z5;
            }
            z3 = z2.f6806v;
        }
    }

    public static final N h(N n2) {
        D d2 = n2.f6749s.f6803s;
        while (true) {
            D dT = d2.t();
            D d3 = null;
            if ((dT != null ? dT.f6653j : null) == null) {
                N nO0 = ((Z) d2.D.f1998d).O0();
                j.b(nO0);
                return nO0;
            }
            D dT2 = d2.t();
            if (dT2 != null) {
                d3 = dT2.f6653j;
            }
            j.b(d3);
            D dT3 = d2.t();
            j.b(dT3);
            d2 = dT3.f6653j;
            j.b(d2);
        }
    }

    public static final long i(long j2, long j3) {
        float fD = f.d(j2);
        long j4 = U.a;
        if (j3 == j4) {
            b.Y("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) * fD;
        float fB = f.b(j2);
        if (j3 != j4) {
            return b.y(fIntBitsToFloat, Float.intBitsToFloat((int) (j3 & 4294967295L)) * fB);
        }
        b.Y("ScaleFactor is unspecified");
        throw null;
    }
}
