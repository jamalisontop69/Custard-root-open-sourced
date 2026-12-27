package Y1;

import G.AbstractC0088n0;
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
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import p006c0.C0316s;
import p019h0.C0340e;
import p019h0.C0341f;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0225a1 {
    public static final List a;

    static {
        V1.z zVar = V1.z.LIBRARY;
        C0341f c0341fB = p031l0.c.f5367e;
        if (c0341fB == null) {
            C0340e c0340e = new C0340e("Rounded.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i2 = p019h0.G.a;
            long j2 = C0316s.f4444b;
            p006c0.P p = new p006c0.P(j2);
            J.V0 v2 = new J.V0(1);
            v2.h(5.0f, 11.0f);
            v2.e(4.0f);
            v2.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            v2.k(5.0f);
            v2.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            v2.d(5.0f);
            v2.b(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
            v2.l(4.0f);
            v2.b(3.0f, 10.1f, 3.9f, 11.0f, 5.0f, 11.0f);
            v2.a();
            C0340e.a(c0340e, v2.f1883h, p);
            p006c0.P p2 = new p006c0.P(j2);
            J.V0 v3 = new J.V0(1);
            v3.h(5.0f, 21.0f);
            v3.e(4.0f);
            v3.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            v3.l(-4.0f);
            v3.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            v3.d(5.0f);
            v3.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            v3.l(4.0f);
            v3.b(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
            v3.a();
            C0340e.a(c0340e, v3.f1883h, p2);
            p006c0.P p3 = new p006c0.P(j2);
            J.V0 v4 = new J.V0(1);
            v4.h(13.0f, 5.0f);
            v4.l(4.0f);
            v4.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            v4.e(4.0f);
            v4.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            v4.k(5.0f);
            v4.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            v4.e(-4.0f);
            v4.b(13.9f, 3.0f, 13.0f, 3.9f, 13.0f, 5.0f);
            v4.a();
            C0340e.a(c0340e, v4.f1883h, p3);
            p006c0.P p4 = new p006c0.P(j2);
            J.V0 v5 = new J.V0(1);
            v5.h(15.0f, 21.0f);
            v5.e(4.0f);
            v5.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            v5.l(-4.0f);
            v5.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            v5.e(-4.0f);
            v5.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            v5.l(4.0f);
            v5.b(13.0f, 20.1f, 13.9f, 21.0f, 15.0f, 21.0f);
            v5.a();
            C0340e.a(c0340e, v5.f1883h, p4);
            c0341fB = c0340e.b();
            p031l0.c.f5367e = c0341fB;
        }
        N0 n2 = new N0(zVar, "library", c0341fB);
        N0 n3 = new N0(V1.z.QUICK_CONTROLS, "controls", H1.a.F());
        V1.z zVar2 = V1.z.APP_MENU;
        C0341f c0341fB2 = H1.a.f1449b;
        if (c0341fB2 == null) {
            C0340e c0340e2 = new C0340e("Rounded.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i3 = p019h0.G.a;
            p006c0.P p5 = new p006c0.P(C0316s.f4444b);
            J.V0 v6 = new J.V0(1);
            v6.h(4.0f, 8.0f);
            v6.e(4.0f);
            v6.f(8.0f, 4.0f);
            v6.f(4.0f, 4.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(10.0f, 20.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.e(-4.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(4.0f, 20.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.f(4.0f, 16.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(4.0f, 14.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.f(4.0f, 10.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(10.0f, 14.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.e(-4.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(16.0f, 4.0f);
            v6.l(4.0f);
            v6.e(4.0f);
            v6.f(20.0f, 4.0f);
            v6.e(-4.0f);
            v6.a();
            v6.h(10.0f, 8.0f);
            v6.e(4.0f);
            v6.f(14.0f, 4.0f);
            v6.e(-4.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(16.0f, 14.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.e(-4.0f);
            v6.l(4.0f);
            v6.a();
            v6.h(16.0f, 20.0f);
            v6.e(4.0f);
            v6.l(-4.0f);
            v6.e(-4.0f);
            v6.l(4.0f);
            v6.a();
            C0340e.a(c0340e2, v6.f1883h, p5);
            c0341fB2 = c0340e2.b();
            H1.a.f1449b = c0341fB2;
        }
        N0 n4 = new N0(zVar2, "apps", c0341fB2);
        V1.z zVar3 = V1.z.HOME_MENU;
        C0341f c0341fB3 = K1.j.f2146d;
        if (c0341fB3 == null) {
            C0340e c0340e3 = new C0340e("Rounded.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i4 = p019h0.G.a;
            p006c0.P p6 = new p006c0.P(C0316s.f4444b);
            J.V0 v7 = new J.V0(1);
            v7.h(10.0f, 19.0f);
            v7.l(-5.0f);
            v7.e(4.0f);
            v7.l(5.0f);
            v7.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
            v7.e(3.0f);
            v7.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
            v7.l(-7.0f);
            v7.e(1.7f);
            v7.c(0.46f, 0.0f, 0.68f, -0.57f, 0.33f, -0.87f);
            v7.f(12.67f, 3.6f);
            v7.c(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0.0f);
            v7.g(-8.36f, 7.53f);
            v7.c(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f);
            v7.d(5.0f);
            v7.l(7.0f);
            v7.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
            v7.e(3.0f);
            v7.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
            v7.a();
            C0340e.a(c0340e3, v7.f1883h, p6);
            c0341fB3 = c0340e3.b();
            K1.j.f2146d = c0341fB3;
        }
        N0 n5 = new N0(zVar3, "home", c0341fB3);
        V1.z zVar4 = V1.z.ASSISTANT;
        C0341f c0341fB4 = K1.j.f2147e;
        if (c0341fB4 == null) {
            C0340e c0340e4 = new C0340e("Rounded.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i5 = p019h0.G.a;
            p006c0.P p7 = new p006c0.P(C0316s.f4444b);
            J.V0 v8 = new J.V0(1);
            v8.h(12.0f, 14.0f);
            v8.c(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
            v8.f(15.0f, 5.0f);
            v8.c(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
            v8.i(9.0f, 3.34f, 9.0f, 5.0f);
            v8.l(6.0f);
            v8.c(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
            v8.a();
            v8.h(17.91f, 11.0f);
            v8.c(-0.49f, 0.0f, -0.9f, 0.36f, -0.98f, 0.85f);
            v8.b(16.52f, 14.2f, 14.47f, 16.0f, 12.0f, 16.0f);
            v8.j(-4.52f, -1.8f, -4.93f, -4.15f);
            v8.c(-0.08f, -0.49f, -0.49f, -0.85f, -0.98f, -0.85f);
            v8.c(-0.61f, 0.0f, -1.09f, 0.54f, -1.0f, 1.14f);
            v8.c(0.49f, 3.0f, 2.89f, 5.35f, 5.91f, 5.78f);
            v8.f(11.0f, 20.0f);
            v8.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
            v8.j(1.0f, -0.45f, 1.0f, -1.0f);
            v8.l(-2.08f);
            v8.c(3.02f, -0.43f, 5.42f, -2.78f, 5.91f, -5.78f);
            v8.c(0.1f, -0.6f, -0.39f, -1.14f, -1.0f, -1.14f);
            v8.a();
            C0340e.a(c0340e4, v8.f1883h, p7);
            c0341fB4 = c0340e4.b();
            K1.j.f2147e = c0341fB4;
        }
        a = p053t1.m.a0(n2, n3, n4, n5, new N0(zVar4, "assistant", c0341fB4));
    }

    public static final void a(String str, String str2, V.o oVar, J.r rVar, int i2) {
        int i3;
        rVar.W(-41000865);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            G.y0.a(oVar, p063x.e.a(12), ((C0096w) rVar.l(AbstractC0098y.a)).f1269G, 0.0f, null, R.f.b(-103176924, new C0246l(str, 3, str2), rVar), rVar, ((i3 >> 6) & 14) | 12582912, 120);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new B(str, str2, oVar, i2, 3);
        }
    }

    public static final void b(final N0 n2, final boolean z2, final V.o oVar, final E1.a aVar, J.r rVar, final int i2) {
        int i3;
        rVar.W(374660351);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(n2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(aVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            rVar.U(-1349694909);
            long jD = z2 ? e1.d() : ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
            rVar.r(false);
            float f2 = 16;
            p063x.d dVarA = p063x.e.a(f2);
            J.X0 x2 = AbstractC0098y.a;
            G.y0.a(androidx.compose.foundation.a.d(S1.a.r(oVar, p063x.e.a(f2)), z2, null, aVar, 6), dVarA, ((C0096w) rVar.l(x2)).f1269G, 0.0f, S1.a.b(1, C0316s.b(0.45f, ((C0096w) rVar.l(x2)).f1266B)), R.f.b(-1632303740, new C0265v(2, jD, n2), rVar), rVar, 12582912, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.O0
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iW = C0114d.W(i2 | 1);
                    V.o oVar2 = oVar;
                    E1.a aVar2 = aVar;
                    AbstractC0225a1.b(n2, z2, oVar2, aVar2, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0320  */
    /* JADX WARN: Code duplicated, block: B:103:0x0327  */
    /* JADX WARN: Code duplicated, block: B:104:0x032b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0338  */
    /* JADX WARN: Code duplicated, block: B:111:0x034a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0478  */
    /* JADX WARN: Code duplicated, block: B:116:0x047f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0487  */
    /* JADX WARN: Code duplicated, block: B:121:0x0499  */
    /* JADX WARN: Code duplicated, block: B:123:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:128:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x04c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:135:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x04db  */
    /* JADX WARN: Code duplicated, block: B:140:0x0569 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x059a  */
    /* JADX WARN: Code duplicated, block: B:145:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:148:0x070f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0722  */
    /* JADX WARN: Code duplicated, block: B:153:0x0746  */
    /* JADX WARN: Code duplicated, block: B:155:0x074d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0755  */
    /* JADX WARN: Code duplicated, block: B:160:0x0765  */
    /* JADX WARN: Code duplicated, block: B:162:0x0773  */
    /* JADX WARN: Code duplicated, block: B:165:0x079b  */
    /* JADX WARN: Code duplicated, block: B:167:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:169:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:171:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x0809  */
    /* JADX WARN: Code duplicated, block: B:174:0x080c  */
    /* JADX WARN: Code duplicated, block: B:176:0x084a  */
    /* JADX WARN: Code duplicated, block: B:182:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:184:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:188:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x020d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0214  */
    /* JADX WARN: Code duplicated, block: B:80:0x0218  */
    /* JADX WARN: Code duplicated, block: B:83:0x022d  */
    /* JADX WARN: Code duplicated, block: B:86:0x023e  */
    /* JADX WARN: Code duplicated, block: B:90:0x026e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0275  */
    /* JADX WARN: Code duplicated, block: B:93:0x0279  */
    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Code duplicated, block: B:98:0x0294  */
    public static final void c(V.o oVar, J.r rVar, int i2) {
        int i3;
        String str;
        String str2;
        long j2;
        long j3;
        float f2;
        V.e eVar;
        C0499w c0499wA;
        int i4;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        C0542n c0542n;
        InterfaceC0116e interfaceC0116e;
        C0536h c0536h;
        C0536h c0536h2;
        C0536h c0536h3;
        V.e eVar2;
        C0536h c0536h4;
        V.l lVar;
        FillElement fillElement;
        V.f fVar;
        p045r.O oA;
        int i5;
        InterfaceC0142r0 interfaceC0142r0N2;
        V.o oVarD2;
        float f3;
        String str3;
        float f4;
        C0499w c0499wA2;
        int i6;
        InterfaceC0142r0 interfaceC0142r0N3;
        V.o oVarD3;
        H0.l lVar2;
        float f5;
        p045r.O oA2;
        int i7;
        InterfaceC0142r0 interfaceC0142r0N4;
        V.o oVarD4;
        C0542n c0542n2;
        C0536h c0536h5;
        String str4;
        String str5;
        C0536h c0536h6;
        C0542n c0542n3;
        FillElement fillElement2;
        C0536h c0536h7;
        float f6;
        V.l lVar3;
        J.r rVar2;
        boolean z2;
        float f7;
        J.r rVar3;
        FillElement fillElement3;
        V.l lVar4;
        long j4;
        p045r.O oA3;
        int i8;
        InterfaceC0142r0 interfaceC0142r0N5;
        V.o oVarD5;
        String str6;
        rVar.W(490630718);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            Object objK = rVar.K();
            J.Z z3 = C0132m.a;
            if (objK == z3) {
                J.A a2 = new J.A(C0114d.z(rVar));
                rVar.e0(a2);
                objK = a2;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK).f1728h;
            rVar.U(2099963703);
            Object objK2 = rVar.K();
            J.Z z4 = J.Z.f1892m;
            if (objK2 == z3) {
                objK2 = C0114d.M(null, z4);
                rVar.e0(objK2);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK2;
            Object objE = B.j.e(rVar, false, 2099965719);
            if (objE == z3) {
                objE = C0114d.M(null, z4);
                rVar.e0(objE);
            }
            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) objE;
            Object objE2 = B.j.e(rVar, false, 2099967638);
            if (objE2 == z3) {
                objE2 = C0114d.M(null, z4);
                rVar.e0(objE2);
            }
            InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) objE2;
            Object objE3 = B.j.e(rVar, false, 2099969590);
            if (objE3 == z3) {
                objE3 = C0114d.M(null, z4);
                rVar.e0(objE3);
            }
            InterfaceC0119f0 interfaceC0119f3 = (InterfaceC0119f0) objE3;
            Object objE4 = B.j.e(rVar, false, 2099971630);
            if (objE4 == z3) {
                objE4 = C0114d.M(Boolean.FALSE, z4);
                rVar.e0(objE4);
            }
            InterfaceC0119f0 interfaceC0119f4 = (InterfaceC0119f0) objE4;
            Object objE5 = B.j.e(rVar, false, 2099973518);
            if (objE5 == z3) {
                objE5 = C0114d.M(Boolean.FALSE, z4);
                rVar.e0(objE5);
            }
            InterfaceC0119f0 interfaceC0119f5 = (InterfaceC0119f0) objE5;
            Object objE6 = B.j.e(rVar, false, 2099975382);
            if (objE6 == z3) {
                Context applicationContext = context.getApplicationContext();
                F1.j.d(applicationContext, "getApplicationContext(...)");
                objE6 = C0114d.M(Boolean.valueOf(S1.b.M(applicationContext).f3078d), z4);
                rVar.e0(objE6);
            }
            InterfaceC0119f0 interfaceC0119f6 = (InterfaceC0119f0) objE6;
            rVar.r(false);
            p050s1.m mVar = p050s1.m.a;
            rVar.U(2100018201);
            boolean zI = rVar.i(context);
            Object objK3 = rVar.K();
            if (zI || objK3 == z3) {
                P0 p2 = new P0(context, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, null);
                rVar.e0(p2);
                objK3 = p2;
            }
            rVar.r(false);
            C0114d.e((E1.e) objK3, rVar, mVar);
            boolean z5 = ((Boolean) interfaceC0119f0.getValue()) == null || ((Boolean) interfaceC0119f1.getValue()) == null;
            Boolean bool = (Boolean) interfaceC0119f0.getValue();
            Boolean bool2 = Boolean.TRUE;
            boolean zA = F1.j.a(bool, bool2);
            boolean zA2 = F1.j.a((Boolean) interfaceC0119f1.getValue(), bool2);
            if (((String) interfaceC0119f2.getValue()) != null) {
                str2 = "working";
            } else if (z5) {
                str2 = "checking";
            } else if (zA2) {
                str2 = "active";
            } else {
                if (zA) {
                    str = "stock";
                } else {
                    str2 = "root needed";
                }
                if (((String) interfaceC0119f2.getValue()) != null) {
                    rVar.U(2100029941);
                    rVar.r(false);
                    j2 = F.f3359c;
                } else if (z5) {
                    rVar.U(2100031740);
                    j2 = ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
                    rVar.r(false);
                } else if (zA2) {
                    rVar.U(2100032883);
                    rVar.r(false);
                    j2 = F.a;
                } else if (zA) {
                    rVar.U(2100035420);
                    j2 = ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
                    rVar.r(false);
                } else {
                    rVar.U(2100033749);
                    rVar.r(false);
                    j2 = F.f3359c;
                }
                j3 = j2;
                V.o oVarA0 = S1.b.a0(oVar.g(androidx.compose.foundation.layout.d.f4069c), S1.b.S(rVar));
                f2 = 12;
                C0484g c0484gG = AbstractC0488k.g(f2);
                eVar = V.b.f3031s;
                c0499wA = AbstractC0497u.a(c0484gG, eVar, rVar, 6);
                i4 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarA0);
                InterfaceC0538j.f6850e.getClass();
                c0542n = C0537i.f6845b;
                interfaceC0116e = rVar.a;
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                c0536h = C0537i.f6848e;
                C0114d.T(c0536h, rVar, c0499wA);
                c0536h2 = C0537i.f6847d;
                C0114d.T(c0536h2, rVar, interfaceC0142r0N);
                c0536h3 = C0537i.f6849f;
                if (rVar.f1963O) {
                    eVar2 = eVar;
                } else {
                    eVar2 = eVar;
                    if (!F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                    }
                    c0536h4 = C0537i.f6846c;
                    C0114d.T(c0536h4, rVar, oVarD);
                    lVar = V.l.f3043b;
                    fillElement = androidx.compose.foundation.layout.d.a;
                    fVar = V.b.f3030r;
                    oA = p045r.N.a(AbstractC0488k.g(f2), fVar, rVar, 54);
                    i5 = rVar.f1964P;
                    interfaceC0142r0N2 = rVar.n();
                    oVarD2 = V.a.d(rVar, fillElement);
                    if (interfaceC0116e instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h, rVar, oA);
                    C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                        B.j.m(i5, rVar, i5, c0536h3);
                    }
                    C0114d.T(c0536h4, rVar, oVarD2);
                    f3 = 14;
                    str3 = str;
                    f4 = 1;
                    G.y0.a(androidx.compose.foundation.layout.d.g(lVar, 42), p063x.e.a(f3), C0316s.b(0.14f, e1.d()), 0.0f, S1.a.b(f4, C0316s.b(0.35f, e1.d())), N.a, rVar, 12582918, 56);
                    V.o oVarA = p045r.P.a(1.0f);
                    c0499wA2 = AbstractC0497u.a(AbstractC0488k.f6210c, eVar2, rVar, 0);
                    i6 = rVar.f1964P;
                    interfaceC0142r0N3 = rVar.n();
                    oVarD3 = V.a.d(rVar, oVarA);
                    if (interfaceC0116e instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h, rVar, c0499wA2);
                    C0114d.T(c0536h2, rVar, interfaceC0142r0N3);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i6))) {
                        B.j.m(i6, rVar, i6, c0536h3);
                    }
                    C0114d.T(c0536h4, rVar, oVarD3);
                    C0.K k2 = G.p0.h(rVar).f937i;
                    lVar2 = H0.l.f1436l;
                    G.G0.b("SystemUX", null, 0L, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar, 196614, 0, 65502);
                    G.G0.b("Headset interface", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, G.p0.h(rVar).f940l, rVar, 6, 3120, 55290);
                    rVar.r(true);
                    G.y0.a(null, p063x.e.a, C0316s.b(0.14f, j3), 0.0f, S1.a.b(f4, C0316s.b(0.45f, j3)), R.f.b(713152426, new C0265v(str3, j3), rVar), rVar, 12582912, 57);
                    rVar.r(true);
                    G.G0.b("Tiramisu replaces the Meta library, quick controls, app menu, home and assistant panels.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 6, 0, 65530);
                    f5 = 8;
                    oA2 = p045r.N.a(AbstractC0488k.g(f5), V.b.f3029q, rVar, 6);
                    i7 = rVar.f1964P;
                    interfaceC0142r0N4 = rVar.n();
                    oVarD4 = V.a.d(rVar, fillElement);
                    if (interfaceC0116e instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        c0542n2 = c0542n;
                        rVar.m(c0542n2);
                    } else {
                        c0542n2 = c0542n;
                        rVar.h0();
                    }
                    C0114d.T(c0536h, rVar, oA2);
                    C0114d.T(c0536h2, rVar, interfaceC0142r0N4);
                    if (rVar.f1963O && F1.j.a(rVar.K(), Integer.valueOf(i7))) {
                        c0536h5 = c0536h3;
                    } else {
                        c0536h5 = c0536h3;
                        B.j.m(i7, rVar, i7, c0536h5);
                    }
                    C0114d.T(c0536h4, rVar, oVarD4);
                    a("version", "1.0.0-tiramisu", p045r.P.a(1.0f), rVar, 54);
                    str4 = "…";
                    if (z5) {
                        str5 = "…";
                    } else if (zA) {
                        str5 = "on";
                    } else {
                        str5 = "off";
                    }
                    a("root", str5, p045r.P.a(1.0f), rVar, 6);
                    if (!z5) {
                        str4 = zA2 ? "mounted" : "stock";
                    }
                    a("shell", str4, p045r.P.a(1.0f), rVar, 6);
                    rVar.r(true);
                    c0536h6 = c0536h5;
                    c0542n3 = c0542n2;
                    G.y0.a(fillElement, p063x.e.a(f3), C0316s.b(0.9f, ((C0316s) e1.f3598f.getValue()).a), 0.0f, S1.a.b(f4, C0316s.b(0.85f, ((C0316s) e1.f3600h.getValue()).a)), R.f.b(-1656722801, new S0(z5, interfaceC0190y, context, interfaceC0119f6, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f0, interfaceC0119f1, 0), rVar), rVar, 12582918, 56);
                    rVar.U(-1677785267);
                    if (!z5 && !zA) {
                        p063x.d dVarA = p063x.e.a(f3);
                        long j5 = F.f3359c;
                        G.y0.a(fillElement, dVarA, C0316s.b(0.1f, j5), 0.0f, S1.a.b(f4, C0316s.b(0.35f, j5)), N.f3429b, rVar, 14156166, 56);
                    }
                    rVar.r(false);
                    if (zA2) {
                        rVar.U(-470833933);
                        float f8 = 2;
                        fillElement2 = fillElement;
                        f6 = f5;
                        c0536h7 = c0536h;
                        G.G0.b("Open a panel", androidx.compose.foundation.layout.c.i(lVar, f8, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                        AbstractC0480c.a(fillElement2, null, false, R.f.b(-1094701988, new T0(0, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar), rVar, 3078);
                        lVar3 = lVar;
                        G.G0.b("Manage SystemUX", androidx.compose.foundation.layout.c.i(lVar, f8, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                        rVar2 = rVar;
                        AbstractC0480c.a(fillElement2, null, false, R.f.b(274747475, new T0(4, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar2), rVar, 3078);
                        z2 = false;
                        rVar2.r(false);
                        f7 = f4;
                    } else {
                        fillElement2 = fillElement;
                        c0536h7 = c0536h;
                        f6 = f5;
                        lVar3 = lVar;
                        rVar2 = rVar;
                        z2 = false;
                        if (z5) {
                            f7 = f4;
                            rVar2.U(-462352457);
                            rVar2.r(false);
                        } else {
                            rVar2.U(-464527200);
                            f7 = f4;
                            G.y0.a(fillElement2, p063x.e.a(18), G.p0.g(rVar).f1269G, 0.0f, S1.a.b(f7, C0316s.b(0.45f, G.p0.g(rVar).f1266B)), R.f.b(608836810, new S0(zA, interfaceC0190y, context, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, 1), rVar2), rVar, 12582918, 56);
                            rVar2.r(false);
                        }
                    }
                    if (((String) interfaceC0119f2.getValue()) != null) {
                        rVar2.U(-462288349);
                        oA3 = p045r.N.a(AbstractC0488k.g(f6), fVar, rVar2, 54);
                        i8 = rVar2.f1964P;
                        interfaceC0142r0N5 = rVar.n();
                        oVarD5 = V.a.d(rVar2, fillElement2);
                        if (interfaceC0116e instanceof InterfaceC0116e) {
                            C0114d.H();
                            throw null;
                        }
                        rVar.Y();
                        if (rVar2.f1963O) {
                            rVar2.m(c0542n3);
                        } else {
                            rVar.h0();
                        }
                        C0114d.T(c0536h7, rVar2, oA3);
                        C0114d.T(c0536h2, rVar2, interfaceC0142r0N5);
                        if (rVar2.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                            B.j.m(i8, rVar2, i8, c0536h6);
                        }
                        C0114d.T(c0536h4, rVar2, oVarD5);
                        lVar4 = lVar3;
                        AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar4, f3), e1.d(), 2, 0L, 0, rVar, 390);
                        str6 = (String) interfaceC0119f2.getValue();
                        if (str6 == null) {
                            str6 = "";
                        }
                        G.G0.b(str6, null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 0, 0, 65530);
                        rVar3 = rVar;
                        rVar3.r(true);
                        rVar3.r(false);
                    } else {
                        rVar3 = rVar2;
                        fillElement3 = fillElement2;
                        lVar4 = lVar3;
                        if (((String) interfaceC0119f3.getValue()) != null) {
                            rVar3.U(-461614874);
                            if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                                j4 = F.f3358b;
                            } else {
                                j4 = F.a;
                            }
                            G.y0.a(fillElement3, p063x.e.a(f2), C0316s.b(0.1f, j4), 0.0f, S1.a.b(f7, C0316s.b(0.35f, j4)), R.f.b(571122672, new V0(j4, interfaceC0119f4, interfaceC0119f3), rVar3), rVar, 12582918, 56);
                            rVar3.r(z2);
                        } else {
                            rVar3.U(-460389289);
                            rVar3.r(z2);
                        }
                    }
                    G.G0.b("The shell binds to Tiramisu's bridge service, so live status, tweaks, scripts and quick controls all stay in sync.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 6, 0, 65530);
                    AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.b(lVar4, 2));
                    rVar.r(true);
                }
                B.j.m(i4, rVar, i4, c0536h3);
                c0536h4 = C0537i.f6846c;
                C0114d.T(c0536h4, rVar, oVarD);
                lVar = V.l.f3043b;
                fillElement = androidx.compose.foundation.layout.d.a;
                fVar = V.b.f3030r;
                oA = p045r.N.a(AbstractC0488k.g(f2), fVar, rVar, 54);
                i5 = rVar.f1964P;
                interfaceC0142r0N2 = rVar.n();
                oVarD2 = V.a.d(rVar, fillElement);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, oA);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
                if (rVar.f1963O) {
                    B.j.m(i5, rVar, i5, c0536h3);
                } else {
                    B.j.m(i5, rVar, i5, c0536h3);
                }
                C0114d.T(c0536h4, rVar, oVarD2);
                f3 = 14;
                str3 = str;
                f4 = 1;
                G.y0.a(androidx.compose.foundation.layout.d.g(lVar, 42), p063x.e.a(f3), C0316s.b(0.14f, e1.d()), 0.0f, S1.a.b(f4, C0316s.b(0.35f, e1.d())), N.a, rVar, 12582918, 56);
                V.o oVarA2 = p045r.P.a(1.0f);
                c0499wA2 = AbstractC0497u.a(AbstractC0488k.f6210c, eVar2, rVar, 0);
                i6 = rVar.f1964P;
                interfaceC0142r0N3 = rVar.n();
                oVarD3 = V.a.d(rVar, oVarA2);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, c0499wA2);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N3);
                if (rVar.f1963O) {
                    B.j.m(i6, rVar, i6, c0536h3);
                } else {
                    B.j.m(i6, rVar, i6, c0536h3);
                }
                C0114d.T(c0536h4, rVar, oVarD3);
                C0.K k3 = G.p0.h(rVar).f937i;
                lVar2 = H0.l.f1436l;
                G.G0.b("SystemUX", null, 0L, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, k3, rVar, 196614, 0, 65502);
                G.G0.b("Headset interface", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, G.p0.h(rVar).f940l, rVar, 6, 3120, 55290);
                rVar.r(true);
                G.y0.a(null, p063x.e.a, C0316s.b(0.14f, j3), 0.0f, S1.a.b(f4, C0316s.b(0.45f, j3)), R.f.b(713152426, new C0265v(str3, j3), rVar), rVar, 12582912, 57);
                rVar.r(true);
                G.G0.b("Tiramisu replaces the Meta library, quick controls, app menu, home and assistant panels.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 6, 0, 65530);
                f5 = 8;
                oA2 = p045r.N.a(AbstractC0488k.g(f5), V.b.f3029q, rVar, 6);
                i7 = rVar.f1964P;
                interfaceC0142r0N4 = rVar.n();
                oVarD4 = V.a.d(rVar, fillElement);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    c0542n2 = c0542n;
                    rVar.m(c0542n2);
                } else {
                    c0542n2 = c0542n;
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, oA2);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N4);
                if (rVar.f1963O) {
                    c0536h5 = c0536h3;
                    B.j.m(i7, rVar, i7, c0536h5);
                } else {
                    c0536h5 = c0536h3;
                    B.j.m(i7, rVar, i7, c0536h5);
                }
                C0114d.T(c0536h4, rVar, oVarD4);
                a("version", "1.0.0-tiramisu", p045r.P.a(1.0f), rVar, 54);
                str4 = "…";
                if (z5) {
                    str5 = "…";
                } else if (zA) {
                    str5 = "on";
                } else {
                    str5 = "off";
                }
                a("root", str5, p045r.P.a(1.0f), rVar, 6);
                if (!z5) {
                    str4 = zA2 ? "mounted" : "stock";
                }
                a("shell", str4, p045r.P.a(1.0f), rVar, 6);
                rVar.r(true);
                c0536h6 = c0536h5;
                c0542n3 = c0542n2;
                G.y0.a(fillElement, p063x.e.a(f3), C0316s.b(0.9f, ((C0316s) e1.f3598f.getValue()).a), 0.0f, S1.a.b(f4, C0316s.b(0.85f, ((C0316s) e1.f3600h.getValue()).a)), R.f.b(-1656722801, new S0(z5, interfaceC0190y, context, interfaceC0119f6, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f0, interfaceC0119f1, 0), rVar), rVar, 12582918, 56);
                rVar.U(-1677785267);
                if (!z5) {
                    p063x.d dVarA2 = p063x.e.a(f3);
                    long j6 = F.f3359c;
                    G.y0.a(fillElement, dVarA2, C0316s.b(0.1f, j6), 0.0f, S1.a.b(f4, C0316s.b(0.35f, j6)), N.f3429b, rVar, 14156166, 56);
                }
                rVar.r(false);
                if (zA2) {
                    rVar.U(-470833933);
                    float f9 = 2;
                    fillElement2 = fillElement;
                    f6 = f5;
                    c0536h7 = c0536h;
                    G.G0.b("Open a panel", androidx.compose.foundation.layout.c.i(lVar, f9, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                    AbstractC0480c.a(fillElement2, null, false, R.f.b(-1094701988, new T0(0, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar), rVar, 3078);
                    lVar3 = lVar;
                    G.G0.b("Manage SystemUX", androidx.compose.foundation.layout.c.i(lVar, f9, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                    rVar2 = rVar;
                    AbstractC0480c.a(fillElement2, null, false, R.f.b(274747475, new T0(4, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar2), rVar, 3078);
                    z2 = false;
                    rVar2.r(false);
                    f7 = f4;
                } else {
                    fillElement2 = fillElement;
                    c0536h7 = c0536h;
                    f6 = f5;
                    lVar3 = lVar;
                    rVar2 = rVar;
                    z2 = false;
                    if (z5) {
                        rVar2.U(-464527200);
                        f7 = f4;
                        G.y0.a(fillElement2, p063x.e.a(18), G.p0.g(rVar).f1269G, 0.0f, S1.a.b(f7, C0316s.b(0.45f, G.p0.g(rVar).f1266B)), R.f.b(608836810, new S0(zA, interfaceC0190y, context, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, 1), rVar2), rVar, 12582918, 56);
                        rVar2.r(false);
                    } else {
                        f7 = f4;
                        rVar2.U(-462352457);
                        rVar2.r(false);
                    }
                }
                if (((String) interfaceC0119f2.getValue()) != null) {
                    rVar2.U(-462288349);
                    oA3 = p045r.N.a(AbstractC0488k.g(f6), fVar, rVar2, 54);
                    i8 = rVar2.f1964P;
                    interfaceC0142r0N5 = rVar.n();
                    oVarD5 = V.a.d(rVar2, fillElement2);
                    if (interfaceC0116e instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n3);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h7, rVar2, oA3);
                    C0114d.T(c0536h2, rVar2, interfaceC0142r0N5);
                    if (rVar2.f1963O) {
                        B.j.m(i8, rVar2, i8, c0536h6);
                    } else {
                        B.j.m(i8, rVar2, i8, c0536h6);
                    }
                    C0114d.T(c0536h4, rVar2, oVarD5);
                    lVar4 = lVar3;
                    AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar4, f3), e1.d(), 2, 0L, 0, rVar, 390);
                    str6 = (String) interfaceC0119f2.getValue();
                    if (str6 == null) {
                        str6 = "";
                    }
                    G.G0.b(str6, null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 0, 0, 65530);
                    rVar3 = rVar;
                    rVar3.r(true);
                    rVar3.r(false);
                } else {
                    rVar3 = rVar2;
                    fillElement3 = fillElement2;
                    lVar4 = lVar3;
                    if (((String) interfaceC0119f3.getValue()) != null) {
                        rVar3.U(-461614874);
                        if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                            j4 = F.f3358b;
                        } else {
                            j4 = F.a;
                        }
                        G.y0.a(fillElement3, p063x.e.a(f2), C0316s.b(0.1f, j4), 0.0f, S1.a.b(f7, C0316s.b(0.35f, j4)), R.f.b(571122672, new V0(j4, interfaceC0119f4, interfaceC0119f3), rVar3), rVar, 12582918, 56);
                        rVar3.r(z2);
                    } else {
                        rVar3.U(-460389289);
                        rVar3.r(z2);
                    }
                }
                G.G0.b("The shell binds to Tiramisu's bridge service, so live status, tweaks, scripts and quick controls all stay in sync.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 6, 0, 65530);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.b(lVar4, 2));
                rVar.r(true);
            }
            str = str2;
            if (((String) interfaceC0119f2.getValue()) != null) {
                rVar.U(2100029941);
                rVar.r(false);
                j2 = F.f3359c;
            } else if (z5) {
                rVar.U(2100031740);
                j2 = ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
                rVar.r(false);
            } else if (zA2) {
                rVar.U(2100032883);
                rVar.r(false);
                j2 = F.a;
            } else if (zA) {
                rVar.U(2100033749);
                rVar.r(false);
                j2 = F.f3359c;
            } else {
                rVar.U(2100035420);
                j2 = ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
                rVar.r(false);
            }
            j3 = j2;
            V.o oVarA1 = S1.b.a0(oVar.g(androidx.compose.foundation.layout.d.f4069c), S1.b.S(rVar));
            f2 = 12;
            C0484g c0484gG2 = AbstractC0488k.g(f2);
            eVar = V.b.f3031s;
            c0499wA = AbstractC0497u.a(c0484gG2, eVar, rVar, 6);
            i4 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarA1);
            InterfaceC0538j.f6850e.getClass();
            c0542n = C0537i.f6845b;
            interfaceC0116e = rVar.a;
            if (interfaceC0116e instanceof InterfaceC0116e) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            c0536h = C0537i.f6848e;
            C0114d.T(c0536h, rVar, c0499wA);
            c0536h2 = C0537i.f6847d;
            C0114d.T(c0536h2, rVar, interfaceC0142r0N);
            c0536h3 = C0537i.f6849f;
            if (rVar.f1963O) {
                eVar2 = eVar;
                if (!F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                }
                c0536h4 = C0537i.f6846c;
                C0114d.T(c0536h4, rVar, oVarD);
                lVar = V.l.f3043b;
                fillElement = androidx.compose.foundation.layout.d.a;
                fVar = V.b.f3030r;
                oA = p045r.N.a(AbstractC0488k.g(f2), fVar, rVar, 54);
                i5 = rVar.f1964P;
                interfaceC0142r0N2 = rVar.n();
                oVarD2 = V.a.d(rVar, fillElement);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, oA);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
                if (rVar.f1963O) {
                    B.j.m(i5, rVar, i5, c0536h3);
                } else {
                    B.j.m(i5, rVar, i5, c0536h3);
                }
                C0114d.T(c0536h4, rVar, oVarD2);
                f3 = 14;
                str3 = str;
                f4 = 1;
                G.y0.a(androidx.compose.foundation.layout.d.g(lVar, 42), p063x.e.a(f3), C0316s.b(0.14f, e1.d()), 0.0f, S1.a.b(f4, C0316s.b(0.35f, e1.d())), N.a, rVar, 12582918, 56);
                V.o oVarA3 = p045r.P.a(1.0f);
                c0499wA2 = AbstractC0497u.a(AbstractC0488k.f6210c, eVar2, rVar, 0);
                i6 = rVar.f1964P;
                interfaceC0142r0N3 = rVar.n();
                oVarD3 = V.a.d(rVar, oVarA3);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, c0499wA2);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N3);
                if (rVar.f1963O) {
                    B.j.m(i6, rVar, i6, c0536h3);
                } else {
                    B.j.m(i6, rVar, i6, c0536h3);
                }
                C0114d.T(c0536h4, rVar, oVarD3);
                C0.K k4 = G.p0.h(rVar).f937i;
                lVar2 = H0.l.f1436l;
                G.G0.b("SystemUX", null, 0L, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, k4, rVar, 196614, 0, 65502);
                G.G0.b("Headset interface", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, G.p0.h(rVar).f940l, rVar, 6, 3120, 55290);
                rVar.r(true);
                G.y0.a(null, p063x.e.a, C0316s.b(0.14f, j3), 0.0f, S1.a.b(f4, C0316s.b(0.45f, j3)), R.f.b(713152426, new C0265v(str3, j3), rVar), rVar, 12582912, 57);
                rVar.r(true);
                G.G0.b("Tiramisu replaces the Meta library, quick controls, app menu, home and assistant panels.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 6, 0, 65530);
                f5 = 8;
                oA2 = p045r.N.a(AbstractC0488k.g(f5), V.b.f3029q, rVar, 6);
                i7 = rVar.f1964P;
                interfaceC0142r0N4 = rVar.n();
                oVarD4 = V.a.d(rVar, fillElement);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    c0542n2 = c0542n;
                    rVar.m(c0542n2);
                } else {
                    c0542n2 = c0542n;
                    rVar.h0();
                }
                C0114d.T(c0536h, rVar, oA2);
                C0114d.T(c0536h2, rVar, interfaceC0142r0N4);
                if (rVar.f1963O) {
                    c0536h5 = c0536h3;
                    B.j.m(i7, rVar, i7, c0536h5);
                } else {
                    c0536h5 = c0536h3;
                    B.j.m(i7, rVar, i7, c0536h5);
                }
                C0114d.T(c0536h4, rVar, oVarD4);
                a("version", "1.0.0-tiramisu", p045r.P.a(1.0f), rVar, 54);
                str4 = "…";
                if (z5) {
                    str5 = "…";
                } else if (zA) {
                    str5 = "on";
                } else {
                    str5 = "off";
                }
                a("root", str5, p045r.P.a(1.0f), rVar, 6);
                if (!z5) {
                    str4 = zA2 ? "mounted" : "stock";
                }
                a("shell", str4, p045r.P.a(1.0f), rVar, 6);
                rVar.r(true);
                c0536h6 = c0536h5;
                c0542n3 = c0542n2;
                G.y0.a(fillElement, p063x.e.a(f3), C0316s.b(0.9f, ((C0316s) e1.f3598f.getValue()).a), 0.0f, S1.a.b(f4, C0316s.b(0.85f, ((C0316s) e1.f3600h.getValue()).a)), R.f.b(-1656722801, new S0(z5, interfaceC0190y, context, interfaceC0119f6, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f0, interfaceC0119f1, 0), rVar), rVar, 12582918, 56);
                rVar.U(-1677785267);
                if (!z5) {
                    p063x.d dVarA3 = p063x.e.a(f3);
                    long j7 = F.f3359c;
                    G.y0.a(fillElement, dVarA3, C0316s.b(0.1f, j7), 0.0f, S1.a.b(f4, C0316s.b(0.35f, j7)), N.f3429b, rVar, 14156166, 56);
                }
                rVar.r(false);
                if (zA2) {
                    rVar.U(-470833933);
                    float f10 = 2;
                    fillElement2 = fillElement;
                    f6 = f5;
                    c0536h7 = c0536h;
                    G.G0.b("Open a panel", androidx.compose.foundation.layout.c.i(lVar, f10, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                    AbstractC0480c.a(fillElement2, null, false, R.f.b(-1094701988, new T0(0, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar), rVar, 3078);
                    lVar3 = lVar;
                    G.G0.b("Manage SystemUX", androidx.compose.foundation.layout.c.i(lVar, f10, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                    rVar2 = rVar;
                    AbstractC0480c.a(fillElement2, null, false, R.f.b(274747475, new T0(4, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar2), rVar, 3078);
                    z2 = false;
                    rVar2.r(false);
                    f7 = f4;
                } else {
                    fillElement2 = fillElement;
                    c0536h7 = c0536h;
                    f6 = f5;
                    lVar3 = lVar;
                    rVar2 = rVar;
                    z2 = false;
                    if (z5) {
                        rVar2.U(-464527200);
                        f7 = f4;
                        G.y0.a(fillElement2, p063x.e.a(18), G.p0.g(rVar).f1269G, 0.0f, S1.a.b(f7, C0316s.b(0.45f, G.p0.g(rVar).f1266B)), R.f.b(608836810, new S0(zA, interfaceC0190y, context, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, 1), rVar2), rVar, 12582918, 56);
                        rVar2.r(false);
                    } else {
                        f7 = f4;
                        rVar2.U(-462352457);
                        rVar2.r(false);
                    }
                }
                if (((String) interfaceC0119f2.getValue()) != null) {
                    rVar2.U(-462288349);
                    oA3 = p045r.N.a(AbstractC0488k.g(f6), fVar, rVar2, 54);
                    i8 = rVar2.f1964P;
                    interfaceC0142r0N5 = rVar.n();
                    oVarD5 = V.a.d(rVar2, fillElement2);
                    if (interfaceC0116e instanceof InterfaceC0116e) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n3);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h7, rVar2, oA3);
                    C0114d.T(c0536h2, rVar2, interfaceC0142r0N5);
                    if (rVar2.f1963O) {
                        B.j.m(i8, rVar2, i8, c0536h6);
                    } else {
                        B.j.m(i8, rVar2, i8, c0536h6);
                    }
                    C0114d.T(c0536h4, rVar2, oVarD5);
                    lVar4 = lVar3;
                    AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar4, f3), e1.d(), 2, 0L, 0, rVar, 390);
                    str6 = (String) interfaceC0119f2.getValue();
                    if (str6 == null) {
                        str6 = "";
                    }
                    G.G0.b(str6, null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 0, 0, 65530);
                    rVar3 = rVar;
                    rVar3.r(true);
                    rVar3.r(false);
                } else {
                    rVar3 = rVar2;
                    fillElement3 = fillElement2;
                    lVar4 = lVar3;
                    if (((String) interfaceC0119f3.getValue()) != null) {
                        rVar3.U(-461614874);
                        if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                            j4 = F.f3358b;
                        } else {
                            j4 = F.a;
                        }
                        G.y0.a(fillElement3, p063x.e.a(f2), C0316s.b(0.1f, j4), 0.0f, S1.a.b(f7, C0316s.b(0.35f, j4)), R.f.b(571122672, new V0(j4, interfaceC0119f4, interfaceC0119f3), rVar3), rVar, 12582918, 56);
                        rVar3.r(z2);
                    } else {
                        rVar3.U(-460389289);
                        rVar3.r(z2);
                    }
                }
                G.G0.b("The shell binds to Tiramisu's bridge service, so live status, tweaks, scripts and quick controls all stay in sync.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 6, 0, 65530);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.b(lVar4, 2));
                rVar.r(true);
            } else {
                eVar2 = eVar;
            }
            B.j.m(i4, rVar, i4, c0536h3);
            c0536h4 = C0537i.f6846c;
            C0114d.T(c0536h4, rVar, oVarD);
            lVar = V.l.f3043b;
            fillElement = androidx.compose.foundation.layout.d.a;
            fVar = V.b.f3030r;
            oA = p045r.N.a(AbstractC0488k.g(f2), fVar, rVar, 54);
            i5 = rVar.f1964P;
            interfaceC0142r0N2 = rVar.n();
            oVarD2 = V.a.d(rVar, fillElement);
            if (interfaceC0116e instanceof InterfaceC0116e) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(c0536h, rVar, oA);
            C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
            if (rVar.f1963O) {
                B.j.m(i5, rVar, i5, c0536h3);
            } else {
                B.j.m(i5, rVar, i5, c0536h3);
            }
            C0114d.T(c0536h4, rVar, oVarD2);
            f3 = 14;
            str3 = str;
            f4 = 1;
            G.y0.a(androidx.compose.foundation.layout.d.g(lVar, 42), p063x.e.a(f3), C0316s.b(0.14f, e1.d()), 0.0f, S1.a.b(f4, C0316s.b(0.35f, e1.d())), N.a, rVar, 12582918, 56);
            V.o oVarA4 = p045r.P.a(1.0f);
            c0499wA2 = AbstractC0497u.a(AbstractC0488k.f6210c, eVar2, rVar, 0);
            i6 = rVar.f1964P;
            interfaceC0142r0N3 = rVar.n();
            oVarD3 = V.a.d(rVar, oVarA4);
            if (interfaceC0116e instanceof InterfaceC0116e) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(c0536h, rVar, c0499wA2);
            C0114d.T(c0536h2, rVar, interfaceC0142r0N3);
            if (rVar.f1963O) {
                B.j.m(i6, rVar, i6, c0536h3);
            } else {
                B.j.m(i6, rVar, i6, c0536h3);
            }
            C0114d.T(c0536h4, rVar, oVarD3);
            C0.K k5 = G.p0.h(rVar).f937i;
            lVar2 = H0.l.f1436l;
            G.G0.b("SystemUX", null, 0L, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, k5, rVar, 196614, 0, 65502);
            G.G0.b("Headset interface", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, G.p0.h(rVar).f940l, rVar, 6, 3120, 55290);
            rVar.r(true);
            G.y0.a(null, p063x.e.a, C0316s.b(0.14f, j3), 0.0f, S1.a.b(f4, C0316s.b(0.45f, j3)), R.f.b(713152426, new C0265v(str3, j3), rVar), rVar, 12582912, 57);
            rVar.r(true);
            G.G0.b("Tiramisu replaces the Meta library, quick controls, app menu, home and assistant panels.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 6, 0, 65530);
            f5 = 8;
            oA2 = p045r.N.a(AbstractC0488k.g(f5), V.b.f3029q, rVar, 6);
            i7 = rVar.f1964P;
            interfaceC0142r0N4 = rVar.n();
            oVarD4 = V.a.d(rVar, fillElement);
            if (interfaceC0116e instanceof InterfaceC0116e) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                c0542n2 = c0542n;
                rVar.m(c0542n2);
            } else {
                c0542n2 = c0542n;
                rVar.h0();
            }
            C0114d.T(c0536h, rVar, oA2);
            C0114d.T(c0536h2, rVar, interfaceC0142r0N4);
            if (rVar.f1963O) {
                c0536h5 = c0536h3;
                B.j.m(i7, rVar, i7, c0536h5);
            } else {
                c0536h5 = c0536h3;
                B.j.m(i7, rVar, i7, c0536h5);
            }
            C0114d.T(c0536h4, rVar, oVarD4);
            a("version", "1.0.0-tiramisu", p045r.P.a(1.0f), rVar, 54);
            str4 = "…";
            if (z5) {
                str5 = "…";
            } else if (zA) {
                str5 = "on";
            } else {
                str5 = "off";
            }
            a("root", str5, p045r.P.a(1.0f), rVar, 6);
            if (!z5) {
                str4 = zA2 ? "mounted" : "stock";
            }
            a("shell", str4, p045r.P.a(1.0f), rVar, 6);
            rVar.r(true);
            c0536h6 = c0536h5;
            c0542n3 = c0542n2;
            G.y0.a(fillElement, p063x.e.a(f3), C0316s.b(0.9f, ((C0316s) e1.f3598f.getValue()).a), 0.0f, S1.a.b(f4, C0316s.b(0.85f, ((C0316s) e1.f3600h.getValue()).a)), R.f.b(-1656722801, new S0(z5, interfaceC0190y, context, interfaceC0119f6, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f0, interfaceC0119f1, 0), rVar), rVar, 12582918, 56);
            rVar.U(-1677785267);
            if (!z5) {
                p063x.d dVarA4 = p063x.e.a(f3);
                long j8 = F.f3359c;
                G.y0.a(fillElement, dVarA4, C0316s.b(0.1f, j8), 0.0f, S1.a.b(f4, C0316s.b(0.35f, j8)), N.f3429b, rVar, 14156166, 56);
            }
            rVar.r(false);
            if (zA2) {
                rVar.U(-470833933);
                float f11 = 2;
                fillElement2 = fillElement;
                f6 = f5;
                c0536h7 = c0536h;
                G.G0.b("Open a panel", androidx.compose.foundation.layout.c.i(lVar, f11, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                AbstractC0480c.a(fillElement2, null, false, R.f.b(-1094701988, new T0(0, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar), rVar, 3078);
                lVar3 = lVar;
                G.G0.b("Manage SystemUX", androidx.compose.foundation.layout.c.i(lVar, f11, 0.0f, 2), G.p0.g(rVar).f1294s, 0L, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 196662, 0, 65496);
                rVar2 = rVar;
                AbstractC0480c.a(fillElement2, null, false, R.f.b(274747475, new T0(4, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, interfaceC0190y, context), rVar2), rVar, 3078);
                z2 = false;
                rVar2.r(false);
                f7 = f4;
            } else {
                fillElement2 = fillElement;
                c0536h7 = c0536h;
                f6 = f5;
                lVar3 = lVar;
                rVar2 = rVar;
                z2 = false;
                if (z5) {
                    rVar2.U(-464527200);
                    f7 = f4;
                    G.y0.a(fillElement2, p063x.e.a(18), G.p0.g(rVar).f1269G, 0.0f, S1.a.b(f7, C0316s.b(0.45f, G.p0.g(rVar).f1266B)), R.f.b(608836810, new S0(zA, interfaceC0190y, context, interfaceC0119f2, interfaceC0119f3, interfaceC0119f5, interfaceC0119f4, interfaceC0119f6, interfaceC0119f0, interfaceC0119f1, 1), rVar2), rVar, 12582918, 56);
                    rVar2.r(false);
                } else {
                    f7 = f4;
                    rVar2.U(-462352457);
                    rVar2.r(false);
                }
            }
            if (((String) interfaceC0119f2.getValue()) != null) {
                rVar2.U(-462288349);
                oA3 = p045r.N.a(AbstractC0488k.g(f6), fVar, rVar2, 54);
                i8 = rVar2.f1964P;
                interfaceC0142r0N5 = rVar.n();
                oVarD5 = V.a.d(rVar2, fillElement2);
                if (interfaceC0116e instanceof InterfaceC0116e) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar2.f1963O) {
                    rVar2.m(c0542n3);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h7, rVar2, oA3);
                C0114d.T(c0536h2, rVar2, interfaceC0142r0N5);
                if (rVar2.f1963O) {
                    B.j.m(i8, rVar2, i8, c0536h6);
                } else {
                    B.j.m(i8, rVar2, i8, c0536h6);
                }
                C0114d.T(c0536h4, rVar2, oVarD5);
                lVar4 = lVar3;
                AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar4, f3), e1.d(), 2, 0L, 0, rVar, 390);
                str6 = (String) interfaceC0119f2.getValue();
                if (str6 == null) {
                    str6 = "";
                }
                G.G0.b(str6, null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f940l, rVar, 0, 0, 65530);
                rVar3 = rVar;
                rVar3.r(true);
                rVar3.r(false);
            } else {
                rVar3 = rVar2;
                fillElement3 = fillElement2;
                lVar4 = lVar3;
                if (((String) interfaceC0119f3.getValue()) != null) {
                    rVar3.U(-461614874);
                    if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                        j4 = F.f3358b;
                    } else {
                        j4 = F.a;
                    }
                    G.y0.a(fillElement3, p063x.e.a(f2), C0316s.b(0.1f, j4), 0.0f, S1.a.b(f7, C0316s.b(0.35f, j4)), R.f.b(571122672, new V0(j4, interfaceC0119f4, interfaceC0119f3), rVar3), rVar, 12582918, 56);
                    rVar3.r(z2);
                } else {
                    rVar3.U(-460389289);
                    rVar3.r(z2);
                }
            }
            G.G0.b("The shell binds to Tiramisu's bridge service, so live status, tweaks, scripts and quick controls all stay in sync.", null, G.p0.g(rVar).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar).f943o, rVar, 6, 0, 65530);
            AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.b(lVar4, 2));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new T(oVar, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, p062w1.d dVar) throws Throwable {
        W0 w2;
        if (dVar instanceof W0) {
            w2 = (W0) dVar;
            int i2 = w2.f3515o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w2.f3515o = i2 - Integer.MIN_VALUE;
            } else {
                w2 = new W0(dVar);
            }
        } else {
            w2 = new W0(dVar);
        }
        Object objW = w2.f3514n;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = w2.f3515o;
        if (i3 == 0) {
            S0.h.R(objW);
            Context applicationContext = context.getApplicationContext();
            T1.d dVar2 = M1.G.f2211b;
            X0 x2 = new X0(applicationContext, interfaceC0119f0, null);
            w2.f3511k = interfaceC0119f0;
            w2.f3512l = interfaceC0119f1;
            w2.f3513m = interfaceC0119f2;
            w2.f3515o = 1;
            objW = M1.A.w(dVar2, x2, w2);
            if (objW == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0119f2 = w2.f3513m;
            interfaceC0119f1 = w2.f3512l;
            interfaceC0119f0 = w2.f3511k;
            S0.h.R(objW);
        }
        p050s1.k kVar = (p050s1.k) objW;
        interfaceC0119f1.setValue((Boolean) kVar.f6506h);
        interfaceC0119f2.setValue((Boolean) kVar.f6507i);
        Boolean bool = (Boolean) kVar.f6508j;
        bool.getClass();
        interfaceC0119f0.setValue(bool);
        return p050s1.m.a;
    }

    public static final void e(InterfaceC0190y interfaceC0190y, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, Context context, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6, String str, E1.c cVar) {
        if (((String) interfaceC0119f0.getValue()) != null) {
            return;
        }
        interfaceC0119f0.setValue(str);
        interfaceC0119f1.setValue(null);
        interfaceC0119f2.setValue(Boolean.FALSE);
        M1.A.p(interfaceC0190y, null, null, new Z0(context, cVar, interfaceC0119f1, interfaceC0119f3, interfaceC0119f0, interfaceC0119f4, interfaceC0119f5, interfaceC0119f6, null), 3);
    }
}
