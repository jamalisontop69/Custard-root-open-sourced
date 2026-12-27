package G;

import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: G.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0085m {
    public static final float a = 280;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f1177b = 560;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1178c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f1179d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p045r.J f1180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p045r.J f1181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p045r.J f1182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p045r.J f1183h;

    static {
        float f2 = 24;
        f1180e = new p045r.J(f2, f2, f2, f2);
        float f3 = 16;
        f1181f = androidx.compose.foundation.layout.c.c(f3);
        f1182g = androidx.compose.foundation.layout.c.c(f3);
        f1183h = androidx.compose.foundation.layout.c.c(f2);
    }

    public static final void a(R.a aVar, V.o oVar, E1.e eVar, E1.e eVar2, E1.e eVar3, p006c0.N n2, long j2, float f2, long j3, long j4, long j5, long j6, J.r rVar, int i2, int i3) {
        int i4;
        int i5;
        V.o oVar2;
        rVar.W(1522575799);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i4 | 48;
        if ((i2 & 384) == 0) {
            i6 |= rVar.i(eVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= rVar.i(eVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= rVar.i(eVar3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= rVar.g(n2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i6 |= rVar.f(j2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i6 |= rVar.d(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i6 |= rVar.f(j3) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i6 |= rVar.f(j4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (rVar.f(j5) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar.f(j6) ? 32 : 16;
        }
        if ((306783379 & i6) == 306783378 && (i5 & 19) == 18 && rVar.A()) {
            rVar.P();
            oVar2 = oVar;
        } else {
            V.l lVar = V.l.f3043b;
            int i7 = i6 >> 12;
            y0.a(lVar, n2, j2, f2, null, R.f.b(-2126308228, new C0067d(eVar, eVar2, eVar3, j4, j5, j6, j3, aVar), rVar), rVar, ((i6 >> 3) & 14) | 12582912 | (i7 & 112) | (i7 & 896) | ((i6 >> 9) & 57344), 104);
            oVar2 = lVar;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0069e(aVar, oVar2, eVar, eVar2, eVar3, n2, j2, f2, j3, j4, j5, j6, i2, i3);
        }
    }

    public static final void b(R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(586821353);
        if ((i2 & 6) == 0) {
            i3 = (rVar.d(f1178c) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.d(f1179d) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new C0073g();
                rVar.e0(objK);
            }
            p046r0.H h2 = (p046r0.H) objK;
            V.l lVar = V.l.f3043b;
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, lVar);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            int i5 = ((((i3 >> 6) & 14) << 6) & 896) | 6;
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
            C0114d.T(C0537i.f6848e, rVar, h2);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar.i(rVar, Integer.valueOf((i5 >> 6) & 14));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(aVar, i2);
        }
    }

    public static final void c(E1.a aVar, R.a aVar2, V.o oVar, E1.e eVar, E1.e eVar2, E1.e eVar3, E1.e eVar4, p006c0.N n2, long j2, long j3, long j4, long j5, float f2, S0.v vVar, J.r rVar, int i2, int i3) {
        int i4;
        int i5;
        rVar.W(-919826268);
        if ((i2 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.i(aVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.i(eVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.i(eVar2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= rVar.i(eVar3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= rVar.i(eVar4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= rVar.g(n2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= rVar.f(j2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= rVar.f(j3) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (rVar.f(j4) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar.f(j5) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= rVar.d(f2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= rVar.g(vVar) ? 2048 : 1024;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            d(aVar, oVar, vVar, R.f.b(-1852840226, new C0077i(eVar2, eVar3, eVar4, n2, j2, f2, j3, j4, j5, eVar, aVar2), rVar), rVar, ((i4 >> 3) & 112) | (i4 & 14) | 3072 | ((i5 >> 3) & 896));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0079j(aVar, aVar2, oVar, eVar, eVar2, eVar3, eVar4, n2, j2, j3, j4, j5, f2, vVar, i2, i3);
        }
    }

    public static final void d(E1.a aVar, V.o oVar, S0.v vVar, R.a aVar2, J.r rVar, int i2) {
        int i3;
        rVar.W(-1922902937);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(aVar2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            S0.h.c(aVar, vVar, R.f.b(905289008, new C0081k(oVar, 0, aVar2), rVar), rVar, ((i3 >> 3) & 112) | (i3 & 14) | 384);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0083l(aVar, oVar, vVar, aVar2, i2, 0);
        }
    }
}
