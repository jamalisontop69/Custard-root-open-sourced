package Y1;

import G.AbstractC0088n0;
import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import V1.C0216h;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class M0 {
    public static final float a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f3426b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f3427c = 18;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f3428d = p053t1.m.a0(new p050s1.k(EnumC0268w0.f3839h, "After root", "Manager and screen preferences"), new p050s1.k(EnumC0268w0.f3840i, "Appearance", "App color theme"), new p050s1.k(EnumC0268w0.f3841j, "Updates", "Check for new releases"), new p050s1.k(EnumC0268w0.f3842k, "Meta settings", "Headset preferences"), new p050s1.k(EnumC0268w0.f3843l, "About", "Version and credits"), new p050s1.k(EnumC0268w0.f3844m, "SystemUX", "Library, home and quick controls"));

    public static final void a(final boolean z2, final E1.c cVar, J.r rVar, final int i2) {
        int i3;
        rVar.W(-785826287);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            F.c(z2, cVar, null, false, rVar, i3 & 126, 12);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.A0
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iW = C0114d.W(i2 | 1);
                    M0.a(z2, cVar, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }

    public static final void b(C0272y0 c0272y0, V1.H h2, E1.c cVar, V.o oVar, J.r rVar, int i2) {
        int i3;
        V.o oVarD;
        rVar.W(922468170);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(c0272y0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(h2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(oVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            rVar.U(-1457451572);
            if (c0272y0.f3876c == EnumC0270x0.f3860r) {
                rVar.U(-1457448942);
                boolean zI = ((i3 & 14) == 4) | rVar.i(context);
                Object objK = rVar.K();
                if (zI || objK == C0132m.a) {
                    objK = new W1.m(context, 6, c0272y0);
                    rVar.e0(objK);
                }
                rVar.r(false);
                oVarD = androidx.compose.foundation.a.d(oVar, false, null, (E1.a) objK, 7);
            } else {
                oVarD = oVar;
            }
            rVar.r(false);
            p063x.d dVar = ((G.t0) rVar.l(G.u0.a)).f1246c;
            J.X0 x2 = AbstractC0098y.a;
            G.y0.a(oVarD, dVar, ((C0096w) rVar.l(x2)).f1271I, 0.0f, S1.a.b(1, ((C0096w) rVar.l(x2)).f1266B), R.f.b(-1449466075, new E(c0272y0, h2, cVar, 2), rVar), rVar, 12582912, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new V1.t(c0272y0, h2, cVar, oVar, i2);
        }
    }

    public static final void c(V1.H h2, E1.c cVar, EnumC0268w0 enumC0268w0, E1.c cVar2, C0266v0 c0266v0, E1.c cVar3, J.r rVar, int i2) {
        int i3;
        F1.j.e(h2, "settings");
        F1.j.e(cVar, "onChange");
        F1.j.e(cVar2, "onPageChange");
        F1.j.e(cVar3, "onGroupChange");
        rVar.W(-682702545);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(h2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(enumC0268w0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(cVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.i(c0266v0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.i(cVar3) ? 131072 : 65536;
        }
        if ((i3 & 74899) == 74898 && rVar.A()) {
            rVar.P();
        } else {
            AbstractC0480c.a(androidx.compose.foundation.layout.d.f4069c, null, false, R.f.b(-837028327, new K0(enumC0268w0, c0266v0, cVar2, cVar3, h2, cVar), rVar), rVar, 3078);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0274z0(h2, cVar, enumC0268w0, cVar2, c0266v0, cVar3, i2);
        }
    }

    public static final void d(V1.H h2, E1.c cVar, J.r rVar, int i2) {
        int i3;
        F1.j.e(h2, "settings");
        F1.j.e(cVar, "onChange");
        rVar.W(-816530667);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(h2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            AbstractC0480c.a(androidx.compose.foundation.layout.d.a, null, false, R.f.b(222582399, new L0(h2, cVar), rVar), rVar, 3078);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new W(h2, cVar, i2, 1);
        }
    }

    public static final void e(int i2, J.r rVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4 = 1;
        rVar.W(795736255);
        if (i2 == 0 && rVar.A()) {
            rVar.P();
            i3 = 1;
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            C0135n0 c0135n0 = Z1.d.a;
            Z1.c cVar = (Z1.c) Z1.d.a.getValue();
            String str = (String) Z1.d.f3932c.getValue();
            C0484g c0484gG = AbstractC0488k.g(8);
            V.l lVar = V.l.f3043b;
            C0499w c0499wA = AbstractC0497u.a(c0484gG, V.b.f3031s, rVar, 6);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, lVar);
            InterfaceC0538j.f6850e.getClass();
            E1.a aVar = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(aVar);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, c0499wA);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.U(-1989039232);
            boolean zG = rVar.g(cVar) | rVar.i(context);
            Object objK = rVar.K();
            Object obj = C0132m.a;
            if (zG || objK == obj) {
                objK = new C0233e0(cVar, context, i4);
                rVar.e0(objK);
            }
            E1.a aVar2 = (E1.a) objK;
            rVar.r(false);
            Z1.c cVar2 = Z1.c.f3927l;
            G.p0.b(aVar2, null, (cVar == cVar2 || cVar == Z1.c.f3928m || cVar == Z1.c.f3924i) ? false : true, null, null, null, null, null, null, R.f.b(190186149, new C0235f0(cVar, i4), rVar), rVar, 805306368, 506);
            rVar.U(-1988993614);
            if (cVar == cVar2) {
                rVar.U(-1988989041);
                Object objK2 = rVar.K();
                if (objK2 == obj) {
                    objK2 = new C0216h(12);
                    rVar.e0(objK2);
                }
                z2 = false;
                rVar.r(false);
                AbstractC0088n0.b((E1.a) objK2, androidx.compose.foundation.layout.d.a, 0L, 0L, 0, 0.0f, null, rVar, 54);
            } else {
                z2 = false;
            }
            rVar.r(z2);
            rVar.U(-1988984828);
            if (!L1.i.g0(str)) {
                G.G0.b(str, null, ((C0096w) rVar.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f940l, rVar, 0, 0, 65530);
                z3 = false;
            } else {
                z3 = z2;
            }
            rVar.r(z3);
            rVar.U(-1988977376);
            if (cVar == Z1.c.f3929n) {
                G.G0.b("if nothing happens, grab the apk from the github releases page.", null, ((C0096w) rVar.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f943o, rVar, 6, 0, 65530);
                z4 = false;
            } else {
                z4 = z3;
            }
            rVar.r(z4);
            i3 = 1;
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0254p(i2, i3);
        }
    }
}
