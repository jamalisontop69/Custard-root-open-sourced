package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import M1.InterfaceC0190y;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p006c0.C0316s;
import p019h0.C0341f;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class A1 {
    public static final float a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f3321b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f3322c = 18;

    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void a(final String str, final String str2, final V.o oVar, C0341f c0341f, final E1.a aVar, J.r rVar, final int i2, final int i3) {
        int i4;
        C0341f c0341f2;
        C0341f c0341f3;
        final C0341f c0341f4;
        C0152w0 c0152w0T;
        int i5;
        rVar.W(-1681331943);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.g(oVar) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                c0341f2 = c0341f;
                i4 |= rVar.g(c0341f2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (rVar.i(aVar)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i4 & 9363) == 9362 || !rVar.A()) {
                if (i6 != 0) {
                    c0341f3 = null;
                } else {
                    c0341f3 = c0341f2;
                }
                G.y0.b(aVar, oVar, false, ((G.t0) rVar.l(G.u0.a)).f1246c, ((C0316s) e1.f3598f.getValue()).a, 0L, 0.0f, S1.a.b(1, ((C0096w) rVar.l(AbstractC0098y.a)).f1266B), null, R.f.b(2023810542, new E(c0341f3, str, str2, 3), rVar), rVar, ((i4 >> 12) & 14) | ((i4 >> 3) & 112), 740);
                c0341f4 = c0341f3;
            } else {
                rVar.P();
                c0341f4 = c0341f2;
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new E1.e() { // from class: Y1.h1
                    @Override // E1.e
                    public final Object i(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        A1.a(str, str2, oVar, c0341f4, aVar, (J.r) obj, C0114d.W(i2 | 1), i3);
                        return p050s1.m.a;
                    }
                };
            }
        }
        i4 |= 3072;
        c0341f2 = c0341f;
        if ((i2 & 24576) == 0) {
            if (rVar.i(aVar)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        }
        if ((i4 & 9363) == 9362) {
            if (i6 != 0) {
                c0341f3 = null;
            } else {
                c0341f3 = c0341f2;
            }
            G.y0.b(aVar, oVar, false, ((G.t0) rVar.l(G.u0.a)).f1246c, ((C0316s) e1.f3598f.getValue()).a, 0L, 0.0f, S1.a.b(1, ((C0096w) rVar.l(AbstractC0098y.a)).f1266B), null, R.f.b(2023810542, new E(c0341f3, str, str2, 3), rVar), rVar, ((i4 >> 12) & 14) | ((i4 >> 3) & 112), 740);
            c0341f4 = c0341f3;
        } else {
            if (i6 != 0) {
                c0341f3 = null;
            } else {
                c0341f3 = c0341f2;
            }
            G.y0.b(aVar, oVar, false, ((G.t0) rVar.l(G.u0.a)).f1246c, ((C0316s) e1.f3598f.getValue()).a, 0L, 0.0f, S1.a.b(1, ((C0096w) rVar.l(AbstractC0098y.a)).f1266B), null, R.f.b(2023810542, new E(c0341f3, str, str2, 3), rVar), rVar, ((i4 >> 12) & 14) | ((i4 >> 3) & 112), 740);
            c0341f4 = c0341f3;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.h1
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    A1.a(str, str2, oVar, c0341f4, aVar, (J.r) obj, C0114d.W(i2 | 1), i3);
                    return p050s1.m.a;
                }
            };
        }
    }

    public static final void b(int i2, J.r rVar) {
        rVar.W(139198684);
        if (i2 == 0 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            Object objK = rVar.K();
            Object obj = C0132m.a;
            if (objK == obj) {
                Object a2 = new J.A(C0114d.z(rVar));
                rVar.e0(a2);
                objK = a2;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK).f1728h;
            rVar.U(948299442);
            Object objK2 = rVar.K();
            J.Z z2 = J.Z.f1892m;
            if (objK2 == obj) {
                objK2 = C0114d.M(null, z2);
                rVar.e0(objK2);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK2;
            Object objE = B.j.e(rVar, false, 948301598);
            if (objE == obj) {
                Context applicationContext = context.getApplicationContext();
                F1.j.d(applicationContext, "getApplicationContext(...)");
                objE = C0114d.M(Boolean.valueOf(S1.b.M(applicationContext).f3078d), z2);
                rVar.e0(objE);
            }
            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) objE;
            Object objE2 = B.j.e(rVar, false, 948305865);
            if (objE2 == obj) {
                objE2 = C0114d.M(Boolean.FALSE, z2);
                rVar.e0(objE2);
            }
            InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) objE2;
            Object objE3 = B.j.e(rVar, false, 948307656);
            if (objE3 == obj) {
                objE3 = C0114d.M(Boolean.TRUE, z2);
                rVar.e0(objE3);
            }
            InterfaceC0119f0 interfaceC0119f3 = (InterfaceC0119f0) objE3;
            Object objE4 = B.j.e(rVar, false, 948309297);
            if (objE4 == obj) {
                objE4 = C0114d.M(null, z2);
                rVar.e0(objE4);
            }
            InterfaceC0119f0 interfaceC0119f4 = (InterfaceC0119f0) objE4;
            rVar.r(false);
            p050s1.m mVar = p050s1.m.a;
            rVar.U(948326132);
            boolean zI = rVar.i(context);
            Object objK3 = rVar.K();
            if (zI || objK3 == obj) {
                objK3 = new i1(context, interfaceC0119f0, interfaceC0119f1, null);
                rVar.e0(objK3);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK3, rVar, mVar);
            S1.b.i(androidx.compose.foundation.layout.d.a, R.f.b(1884178596, new m1(interfaceC0119f0, interfaceC0119f2, interfaceC0119f3, interfaceC0119f1, interfaceC0119f4, (R1.d) interfaceC0190y, context), rVar), rVar, 54);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0254p(i2, 2);
        }
    }

    public static final boolean c(InterfaceC0119f0 interfaceC0119f0) {
        return ((Boolean) interfaceC0119f0.getValue()).booleanValue();
    }

    public static final void d(V1.I i2, SharedPreferences sharedPreferences, Context context, V.o oVar, E1.e eVar, J.r rVar, int i3) {
        int i4;
        rVar.W(-1385439753);
        if ((i3 & 6) == 0) {
            i4 = (rVar.g(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.i(sharedPreferences) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.i(context) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.g(oVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= rVar.i(eVar) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && rVar.A()) {
            rVar.P();
        } else {
            Object objK = rVar.K();
            J.Z z2 = C0132m.a;
            if (objK == z2) {
                J.A a2 = new J.A(C0114d.z(rVar));
                rVar.e0(a2);
                objK = a2;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK).f1728h;
            rVar.U(-324936301);
            Object objK2 = rVar.K();
            if (objK2 == z2) {
                objK2 = C0114d.M(Boolean.FALSE, J.Z.f1892m);
                rVar.e0(objK2);
            }
            rVar.r(false);
            p063x.d dVar = ((G.t0) rVar.l(G.u0.a)).f1246c;
            J.X0 x2 = AbstractC0098y.a;
            G.y0.a(oVar, dVar, ((C0096w) rVar.l(x2)).f1271I, 0.0f, S1.a.b(1, ((C0096w) rVar.l(x2)).f1266B), R.f.b(-967416900, new V1.w(i2, (R1.d) interfaceC0190y, context, eVar, sharedPreferences, (InterfaceC0119f0) objK2), rVar), rVar, ((i4 >> 9) & 14) | 12582912, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new Z(i2, sharedPreferences, context, oVar, eVar, i3, 1);
        }
    }

    public static final void e(V1.J j2, E1.c cVar, V1.L l2, E1.c cVar2, V1.H h2, E1.c cVar3, J.r rVar, int i2) {
        int i3;
        boolean z2;
        F1.j.e(cVar, "onCategoryChange");
        F1.j.e(cVar2, "onSubChange");
        F1.j.e(h2, "settings");
        F1.j.e(cVar3, "onSettingsChange");
        rVar.W(-832646655);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(l2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(cVar2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            rVar.U(2007653982);
            Object objK = rVar.K();
            J.Z z3 = C0132m.a;
            if (objK == z3) {
                F1.j.e(context, "context");
                objK = context.getSharedPreferences("tiramisu_tweaks", 0);
                F1.j.d(objK, "getSharedPreferences(...)");
                rVar.e0(objK);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objK;
            Object objE = B.j.e(rVar, false, 2007655686);
            if (objE == z3) {
                objE = C0114d.M(null, J.Z.f1892m);
                rVar.e0(objE);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objE;
            rVar.r(false);
            V.l lVar = V.l.f3043b;
            FillElement fillElement = androidx.compose.foundation.layout.d.f4069c;
            C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, V.b.f3031s, rVar, 0);
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, fillElement);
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
            C0114d.T(C0537i.f6848e, rVar, c0499wA);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            String str = (String) interfaceC0119f0.getValue();
            rVar.U(-473195678);
            if (str == null) {
                z2 = false;
            } else {
                z2 = false;
                G.G0.b(str, androidx.compose.foundation.layout.c.i(lVar, 16, 0.0f, 2), F.f3358b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f940l, rVar, 432, 0, 65528);
            }
            rVar.r(z2);
            AbstractC0480c.a(fillElement, null, false, R.f.b(1650143413, new z1(j2, l2, cVar, cVar2, sharedPreferences, context, interfaceC0119f0), rVar), rVar, 3078);
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0274z0(j2, cVar, l2, cVar2, h2, cVar3, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, p062w1.d dVar) throws Throwable {
        p1 p1Var;
        if (dVar instanceof p1) {
            p1Var = (p1) dVar;
            int i2 = p1Var.f3761n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p1Var.f3761n = i2 - Integer.MIN_VALUE;
            } else {
                p1Var = new p1(dVar);
            }
        } else {
            p1Var = new p1(dVar);
        }
        Object objW = p1Var.f3760m;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = p1Var.f3761n;
        if (i3 == 0) {
            S0.h.R(objW);
            Context applicationContext = context.getApplicationContext();
            T1.d dVar2 = M1.G.f2211b;
            q1 q1Var = new q1(applicationContext, null);
            p1Var.f3758k = interfaceC0119f0;
            p1Var.f3759l = interfaceC0119f1;
            p1Var.f3761n = 1;
            objW = M1.A.w(dVar2, q1Var, p1Var);
            if (objW == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0119f1 = p1Var.f3759l;
            interfaceC0119f0 = p1Var.f3758k;
            S0.h.R(objW);
        }
        p050s1.f fVar = (p050s1.f) objW;
        Boolean bool = (Boolean) fVar.f6499h;
        bool.getClass();
        Boolean bool2 = (Boolean) fVar.f6500i;
        bool2.booleanValue();
        interfaceC0119f0.setValue(bool);
        interfaceC0119f1.setValue(bool2);
        return p050s1.m.a;
    }
}
