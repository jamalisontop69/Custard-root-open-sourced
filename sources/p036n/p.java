package p036n;

import C.C0012a;
import C.C0034x;
import C0.K;
import E1.f;
import F1.j;
import G.C0083l;
import H.g;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.r;
import R.a;
import R0.n;
import S0.C;
import S1.b;
import V.l;
import V.o;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p006c0.C0316s;
import p006c0.I;
import p006c0.z;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0479b;
import p045r.C0484g;
import p045r.C0499w;
import p045r.C0500x;
import p045r.N;
import p045r.O;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p063x.d;
import p063x.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final C a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f5658b;

    static {
        a = new C((14 & 1) == 0, true, true, 1, true, true);
        long j2 = C0316s.f4445c;
        long j3 = C0316s.f4444b;
        f5658b = new c(j2, j3, j3, C0316s.b(0.38f, j3), C0316s.b(0.38f, j3));
    }

    public static final void a(c cVar, o oVar, a aVar, r rVar, int i2) {
        int i3;
        rVar.W(-921259293);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(cVar) ? 4 : 2) | i2;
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
            float f2 = k.f5647d;
            d dVarA = e.a(k.f5648e);
            float f3 = 0;
            boolean z2 = Float.compare(f2, f3) > 0;
            long j2 = z.a;
            o oVarA0 = b.a0(c.i(c.l(androidx.compose.foundation.a.a((Float.compare(f2, f3) > 0 || z2) ? oVar.g(new ShadowGraphicsLayerElement(dVarA, z2, j2, j2)) : oVar, cVar.a, I.a)), 0.0f, k.f5652i, 1), b.S(rVar));
            int i4 = (i3 << 3) & 7168;
            C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, V.b.f3031s, rVar, 0);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            o oVarD = V.a.d(rVar, oVarA0);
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
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar.g(C0500x.a, rVar, Integer.valueOf(((i4 >> 6) & 112) | 6));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(cVar, oVar, aVar, i2, 5);
        }
    }

    public static final void b(String str, boolean z2, c cVar, o oVar, f fVar, E1.a aVar, r rVar, int i2) throws Throwable {
        int i3;
        boolean z3;
        rVar.W(791018367);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(oVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.i(fVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && rVar.A()) {
            rVar.P();
        } else {
            V.f fVar2 = k.f5649f;
            C0479b c0479b = AbstractC0488k.a;
            float f2 = k.f5651h;
            C0484g c0484gG = AbstractC0488k.g(f2);
            boolean z4 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objK = rVar.K();
            if (z4 || objK == C0132m.a) {
                objK = new p005c.a(aVar, z2);
                rVar.e0(objK);
            }
            o oVarG = androidx.compose.foundation.a.d(oVar, z2, str, (E1.a) objK, 4).g(androidx.compose.foundation.layout.d.a);
            float f3 = k.a;
            float f4 = k.f5645b;
            float f5 = k.f5646c;
            o oVarI = c.i(androidx.compose.foundation.layout.d.i(oVarG, f3, f5, f4, f5), f2, 0.0f, 2);
            O oA = N.a(c0484gG, fVar2, rVar, 54);
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            o oVarD = V.a.d(rVar, oVarI);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            boolean z5 = rVar.a instanceof InterfaceC0116e;
            if (!z5) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0536h c0536h = C0537i.f6848e;
            C0114d.T(c0536h, rVar, oA);
            C0536h c0536h2 = C0537i.f6847d;
            C0114d.T(c0536h2, rVar, interfaceC0142r0N);
            C0536h c0536h3 = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h3);
            }
            C0536h c0536h4 = C0537i.f6846c;
            C0114d.T(c0536h4, rVar, oVarD);
            if (fVar == null) {
                rVar.U(554568909);
                z3 = false;
            } else {
                rVar.U(554568910);
                l lVar = l.f3043b;
                float f6 = k.f5653j;
                o oVarF = androidx.compose.foundation.layout.d.f(lVar, f6, 0.0f, f6, f6, 2);
                H hE = AbstractC0492o.e(V.b.f3021h, false);
                int i5 = rVar.f1964P;
                InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                o oVarD2 = V.a.d(rVar, oVarF);
                if (!z5) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, hE);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
                if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i5))) {
                    B.j.m(i5, rVar, i5, c0536h3);
                }
                C0114d.T(c0536h4, rVar, oVarD2);
                z3 = false;
                fVar.g(new C0316s(z2 ? cVar.f5627c : cVar.f5629e), rVar, 0);
                rVar.r(true);
            }
            rVar.r(z3);
            K k2 = new K(z2 ? cVar.f5626b : cVar.f5628d, k.f5654k, k.f5655l, k.f5657n, k.f5650g, k.f5656m, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            p066y.O.a(str, new LayoutWeightElement(K1.j.q(1.0f, Float.MAX_VALUE), true), k2, null, 0, false, 1, 0, null, rVar, (i3 & 14) | 1572864, 440);
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new b(str, z2, cVar, oVar, fVar, aVar, i2);
        }
    }

    public static final void c(h hVar, E1.a aVar, o oVar, C0034x c0034x, r rVar, int i2) {
        int i3;
        rVar.W(712057293);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(c0034x) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            boolean zG = rVar.g((Configuration) rVar.l(AndroidCompositionLocals_androidKt.a)) | rVar.g(context);
            Object objK = rVar.K();
            if (zG || objK == C0132m.a) {
                c cVar = f5658b;
                long jC = cVar.a;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int iB = I.B(jC);
                int color = typedArrayObtainStyledAttributes.getColor(0, iB);
                typedArrayObtainStyledAttributes.recycle();
                if (color != iB) {
                    jC = I.c(color);
                }
                long j2 = jC;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                long jC2 = cVar.f5626b;
                int iB2 = I.B(jC2);
                Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iB2)) : null;
                if (numValueOf != null && numValueOf.intValue() != iB2) {
                    jC2 = I.c(numValueOf.intValue());
                }
                long j3 = jC2;
                long jC3 = cVar.f5628d;
                int iB3 = I.B(jC3);
                Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iB3)) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != iB3) {
                    jC3 = I.c(numValueOf2.intValue());
                }
                long j4 = jC3;
                objK = new c(j2, j3, j3, j4, j4);
                rVar.e0(objK);
            }
            d(hVar, aVar, oVar, (c) objK, c0034x, rVar, (i3 & 1022) | ((i3 << 3) & 57344));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0083l(hVar, aVar, oVar, c0034x, i2);
        }
    }

    public static final void d(h hVar, E1.a aVar, o oVar, c cVar, C0034x c0034x, r rVar, int i2) {
        int i3;
        rVar.W(1447189339);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(cVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.i(c0034x) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && rVar.A()) {
            rVar.P();
        } else {
            S0.o.a(hVar, aVar, a, R.f.b(795909757, new g(cVar, oVar, c0034x, 1), rVar), rVar, (i3 & 14) | 3456 | (i3 & 112), 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new n(hVar, aVar, oVar, cVar, c0034x, i2);
        }
    }
}
