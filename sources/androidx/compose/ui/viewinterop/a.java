package androidx.compose.ui.viewinterop;

import C.C0012a;
import E1.c;
import F1.j;
import J.C0114d;
import J.C0132m;
import J.C0136o;
import J.C0152w0;
import J.InterfaceC0142r0;
import J.r;
import O0.b;
import O0.k;
import R0.s;
import S.m;
import V.n;
import V.o;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0293t;
import p000a0.t;
import p041o1.f;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.D;
import p052t0.InterfaceC0538j;
import p052t0.Q;
import p052t0.r0;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(c cVar, o oVar, c cVar2, c cVar3, c cVar4, r rVar, int i2) {
        int i3;
        c cVar5;
        rVar.W(-180024211);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= rVar.i(cVar3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.i(cVar4) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && rVar.A()) {
            rVar.P();
            cVar5 = cVar2;
        } else {
            int i5 = rVar.f1964P;
            o oVarG = oVar.g(FocusGroupPropertiesElement.f4217b);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new Q() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return 1739042953;
                }

                @Override // p052t0.Q
                public final n j() {
                    return new t();
                }

                @Override // p052t0.Q
                public final /* bridge */ /* synthetic */ void k(n nVar) {
                }
            };
            o oVarD = V.a.d(rVar, oVarG.g(focusTargetNode$FocusTargetElement).g(FocusTargetPropertiesElement.f4218b).g(focusTargetNode$FocusTargetElement));
            b bVar = (b) rVar.l(AbstractC0596i0.f7264f);
            k kVar = (k) rVar.l(AbstractC0596i0.f7270l);
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            InterfaceC0293t interfaceC0293t = (InterfaceC0293t) rVar.l(p029k1.b.a);
            f fVar = (f) rVar.l(AndroidCompositionLocals_androidKt.f4211e);
            rVar.U(608726777);
            int i6 = i4 & 14;
            int i7 = rVar.f1964P;
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            C0136o c0136oO = C0114d.O(rVar);
            S.k kVar2 = (S.k) rVar.l(m.a);
            View view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
            boolean zI = rVar.i(context) | ((((i6 & 14) ^ 6) > 4 && rVar.g(cVar)) || (i6 & 6) == 4) | rVar.i(c0136oO) | rVar.i(kVar2) | rVar.e(i7) | rVar.i(view);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                Object oVar2 = new R0.o(context, cVar, c0136oO, kVar2, i7, view);
                rVar.e0(oVar2);
                objK = oVar2;
            }
            E1.a aVar = (E1.a) objK;
            if (!(rVar.a instanceof r0)) {
                C0114d.H();
                throw null;
            }
            rVar.Q(125, 1, null, null);
            rVar.f1979q = true;
            if (rVar.f1963O) {
                rVar.m(aVar);
            } else {
                rVar.h0();
            }
            InterfaceC0538j.f6850e.getClass();
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0114d.T(R0.m.f2659l, rVar, oVarD);
            C0114d.T(R0.m.f2660m, rVar, bVar);
            C0114d.T(R0.m.f2661n, rVar, interfaceC0293t);
            C0114d.T(R0.m.f2662o, rVar, fVar);
            C0114d.T(R0.m.p, rVar, kVar);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(R0.m.f2657j, rVar, cVar4);
            C0114d.T(R0.m.f2658k, rVar, cVar3);
            rVar.r(true);
            rVar.r(false);
            cVar5 = null;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new R0.n(cVar, oVar, cVar5, cVar3, cVar4, i2);
        }
    }

    public static final void b(c cVar, o oVar, c cVar2, r rVar, int i2) {
        int i3;
        c cVar3;
        rVar.W(-1783766393);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i4 & 147) == 146 && rVar.A()) {
            rVar.P();
            cVar3 = cVar2;
        } else {
            R0.b bVar = R0.b.f2611m;
            a(cVar, oVar, null, bVar, bVar, rVar, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344));
            cVar3 = bVar;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(cVar, oVar, cVar3, i2, 2);
        }
    }

    public static final s c(D d2) {
        R0.k kVar = d2.f6659q;
        if (kVar != null) {
            return (s) kVar;
        }
        S1.b.Z("Required value was null.");
        throw null;
    }
}
