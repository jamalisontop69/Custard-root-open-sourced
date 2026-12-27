package p066y;

import C.InterfaceC0025n;
import E1.c;
import H.d;
import H.i;
import J.C0132m;
import J.C0152w0;
import J.r;
import K1.j;
import R.f;
import V.a;
import V.b;
import V.l;
import V.o;
import p045r.AbstractC0480c;
import p053t1.C0554a;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0633d {
    public static final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f7631b;

    static {
        float f2 = 25;
        a = f2;
        f7631b = (f2 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC0025n interfaceC0025n, o oVar, long j2, r rVar, int i2) {
        int i3;
        int i4;
        rVar.W(1776202187);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(interfaceC0025n) : rVar.i(interfaceC0025n) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            rVar.R();
            if ((i2 & 1) == 0 || rVar.z()) {
                i4 = i3 & (-897);
                j2 = 9205357640488583168L;
            } else {
                rVar.P();
                i4 = i3 & (-897);
            }
            rVar.s();
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || ((i4 & 8) != 0 && rVar.i(interfaceC0025n));
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new C0554a(interfaceC0025n, 9);
                rVar.e0(objK);
            }
            j.c(interfaceC0025n, b.f3022i, f.b(-1653527038, new i(2, j2, A0.j.a(oVar, false, (c) objK)), rVar), rVar, i5 | 432);
        }
        long j3 = j2;
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new d(interfaceC0025n, oVar, j3, i2);
        }
    }

    public static final void b(o oVar, r rVar, int i2, int i3) {
        int i4;
        rVar.W(694251107);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i4 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            if (i5 != 0) {
                oVar = l.f3043b;
            }
            AbstractC0480c.b(rVar, a.b(androidx.compose.foundation.layout.d.h(oVar, f7631b, a), C0632c.f7626j));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0630a(oVar, i2, i3);
        }
    }
}
