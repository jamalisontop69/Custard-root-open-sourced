package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import V1.C0214f;
import android.content.Context;
import java.util.List;
import java.util.Locale;
import p006c0.C0316s;
import p019h0.C0340e;
import p019h0.C0341f;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p045r.C0500x;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p066y.AbstractC0636g;

/* JADX INFO: renamed from: Y1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0246l implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3703j;

    public C0246l(p000a0.p pVar, InterfaceC0119f0 interfaceC0119f0) {
        this.f3701h = 4;
        this.f3703j = pVar;
        this.f3702i = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        String str;
        String string;
        int i2 = 8;
        V.l lVar = V.l.f3043b;
        J.Z z2 = C0132m.a;
        int i3 = 4;
        p050s1.m mVar = p050s1.m.a;
        Object obj3 = this.f3703j;
        Object obj4 = this.f3702i;
        switch (this.f3701h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.d.a, 20);
                    p045r.O oA = p045r.N.a(AbstractC0488k.g(16), V.b.f3030r, rVar, 54);
                    int i4 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarG);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    boolean z3 = rVar.a instanceof InterfaceC0116e;
                    if (!z3) {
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar, i4, c0536h3);
                    }
                    C0536h c0536h4 = C0537i.f6846c;
                    C0114d.T(c0536h4, rVar, oVarD);
                    C0341f c0341fB = H1.a.f1451d;
                    if (c0341fB == null) {
                        C0340e c0340e = new C0340e("Rounded.Headset", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i5 = p019h0.G.a;
                        p006c0.P p = new p006c0.P(C0316s.f4444b);
                        J.V0 v2 = new J.V0(1);
                        v2.h(11.4f, 1.02f);
                        v2.b(6.62f, 1.33f, 3.0f, 5.52f, 3.0f, 10.31f);
                        v2.k(17.0f);
                        v2.c(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                        v2.e(1.0f);
                        v2.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        v2.l(-4.0f);
                        v2.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        v2.d(5.0f);
                        v2.l(-1.71f);
                        v2.b(5.0f, 6.45f, 7.96f, 3.11f, 11.79f, 3.0f);
                        v2.b(15.76f, 2.89f, 19.0f, 6.06f, 19.0f, 10.0f);
                        v2.l(2.0f);
                        v2.e(-2.0f);
                        v2.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        v2.l(4.0f);
                        v2.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        v2.e(1.0f);
                        v2.c(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
                        v2.l(-7.0f);
                        v2.c(0.0f, -5.17f, -4.36f, -9.32f, -9.6f, -8.98f);
                        v2.a();
                        C0340e.a(c0340e, v2.f1883h, p);
                        c0341fB = c0340e.b();
                        H1.a.f1451d = c0341fB;
                    }
                    G.L.a(c0341fB, null, null, e1.d(), rVar, 48, 4);
                    V.o oVarA = p045r.P.a(1.0f);
                    C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.g(4), V.b.f3031s, rVar, 6);
                    int i6 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                    V.o oVarD2 = V.a.d(rVar, oVarA);
                    if (!z3) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h, rVar, c0499wA);
                    C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i6))) {
                        B.j.m(i6, rVar, i6, c0536h3);
                    }
                    C0114d.T(c0536h4, rVar, oVarD2);
                    J.X0 x2 = G.N0.a;
                    G.G0.b("Headset connection", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(x2)).f935g, rVar, 6, 0, 65534);
                    InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) obj4;
                    if (((String) interfaceC0119f0.getValue()) != null) {
                        str = "Headset connected";
                    } else {
                        str = ((Boolean) ((InterfaceC0119f0) obj3).getValue()).booleanValue() ? "Paired · Waiting for the headset" : "Not paired";
                    }
                    G.G0.b(str, null, ((String) interfaceC0119f0.getValue()) != null ? F.a : e1.f(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(x2)).f939k, rVar, 0, 0, 65530);
                    rVar.r(true);
                    rVar.r(true);
                }
                return mVar;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    C0484g c0484gG = AbstractC0488k.g(8);
                    V.o oVarG2 = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.d.f4069c, 16);
                    C0499w c0499wA2 = AbstractC0497u.a(c0484gG, V.b.f3031s, rVar2, 6);
                    int i7 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N3 = rVar2.n();
                    V.o oVarD3 = V.a.d(rVar2, oVarG2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    if (!(rVar2.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n2);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar2, c0499wA2);
                    C0114d.T(C0537i.f6847d, rVar2, interfaceC0142r0N3);
                    C0536h c0536h5 = C0537i.f6849f;
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i7))) {
                        B.j.m(i7, rVar2, i7, c0536h5);
                    }
                    C0114d.T(C0537i.f6846c, rVar2, oVarD3);
                    W1.r rVar3 = (W1.r) obj4;
                    int size = rVar3.f3248g.size();
                    rVar2.U(2029901754);
                    boolean zE = rVar2.e(size);
                    Object objK = rVar2.K();
                    if (zE || objK == z2) {
                        objK = rVar3.f3248g.c().f2900c;
                        rVar2.e0(objK);
                    }
                    rVar2.r(false);
                    F.a((List) objK, C0500x.a(androidx.compose.foundation.layout.d.a), (E1.a) obj3, rVar2, 0);
                    rVar2.r(true);
                }
                return mVar;
            case 2:
                J.r rVar4 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.A()) {
                    rVar4.P();
                } else {
                    rVar4.U(1847833484);
                    W1.r rVar5 = (W1.r) obj4;
                    Context context = (Context) obj3;
                    boolean zI = rVar4.i(rVar5) | rVar4.i(context);
                    Object objK2 = rVar4.K();
                    if (zI || objK2 == z2) {
                        objK2 = new C0257q0(rVar5, context, i3);
                        rVar4.e0(objK2);
                    }
                    rVar4.r(false);
                    G.p0.f((E1.a) objK2, null, false, null, null, null, null, null, null, M.a, rVar4, 805306368, 510);
                }
                return mVar;
            case 3:
                J.r rVar6 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar6.A()) {
                    rVar6.P();
                } else {
                    V.o oVarH = androidx.compose.foundation.layout.c.h(lVar, 10, 7);
                    C0499w c0499wA3 = AbstractC0497u.a(AbstractC0488k.g(1), V.b.f3031s, rVar6, 6);
                    int i8 = rVar6.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N4 = rVar6.n();
                    V.o oVarD4 = V.a.d(rVar6, oVarH);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n3 = C0537i.f6845b;
                    if (!(rVar6.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar6.Y();
                    if (rVar6.f1963O) {
                        rVar6.m(c0542n3);
                    } else {
                        rVar6.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar6, c0499wA3);
                    C0114d.T(C0537i.f6847d, rVar6, interfaceC0142r0N4);
                    C0536h c0536h6 = C0537i.f6849f;
                    if (rVar6.f1963O || !F1.j.a(rVar6.K(), Integer.valueOf(i8))) {
                        B.j.m(i8, rVar6, i8, c0536h6);
                    }
                    C0114d.T(C0537i.f6846c, rVar6, oVarD4);
                    String str2 = (String) obj4;
                    if (str2.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(str2.charAt(0));
                        F1.j.c(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        F1.j.d(upperCase, "toUpperCase(...)");
                        sb.append((Object) upperCase);
                        String strSubstring = str2.substring(1);
                        F1.j.d(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        string = sb.toString();
                    } else {
                        string = str2;
                    }
                    J.X0 x3 = G.N0.a;
                    G.G0.b(string, null, ((C0096w) rVar6.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar6.l(x3)).f943o, rVar6, 0, 0, 65530);
                    G.G0.b((String) obj3, null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((G.M0) rVar6.l(x3)).f937i, rVar6, 196608, 3120, 55262);
                    rVar6.r(true);
                }
                return mVar;
            case 4:
                J.r rVar7 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar7.A()) {
                    rVar7.P();
                } else {
                    V.f fVar = V.b.f3030r;
                    float f2 = 14;
                    V.o oVarH2 = androidx.compose.foundation.layout.c.h(androidx.compose.foundation.layout.d.a, f2, f2);
                    p045r.O oA2 = p045r.N.a(AbstractC0488k.a, fVar, rVar7, 48);
                    int i9 = rVar7.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N5 = rVar7.n();
                    V.o oVarD5 = V.a.d(rVar7, oVarH2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n4 = C0537i.f6845b;
                    if (!(rVar7.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar7.Y();
                    if (rVar7.f1963O) {
                        rVar7.m(c0542n4);
                    } else {
                        rVar7.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar7, oA2);
                    C0114d.T(C0537i.f6847d, rVar7, interfaceC0142r0N5);
                    C0536h c0536h7 = C0537i.f6849f;
                    if (rVar7.f1963O || !F1.j.a(rVar7.K(), Integer.valueOf(i9))) {
                        B.j.m(i9, rVar7, i9, c0536h7);
                    }
                    C0114d.T(C0537i.f6846c, rVar7, oVarD5);
                    H0.n nVar = H0.r.f1442c;
                    G.G0.b("❯", null, e1.d(), p031l0.c.D(13), null, H0.l.f1436l, nVar, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar7, 199686, 0, 130962);
                    AbstractC0480c.b(rVar7, androidx.compose.foundation.layout.c.i(lVar, 6, 0.0f, 2));
                    InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) obj4;
                    String str3 = (String) interfaceC0119f1.getValue();
                    C0.K kA = C0.K.a(((G.M0) rVar7.l(G.N0.a)).f939k, e1.e(), p031l0.c.D(15), null, nVar, 0L, 0L, null, null, 16777180);
                    p006c0.P p2 = new p006c0.P(e1.d());
                    p066y.S s2 = new p066y.S(4, 119);
                    rVar7.U(-1911230222);
                    Object objK3 = rVar7.K();
                    if (objK3 == z2) {
                        objK3 = new C0214f(interfaceC0119f1, i2);
                        rVar7.e0(objK3);
                    }
                    rVar7.r(false);
                    p066y.Q q2 = new p066y.Q(31, (E1.c) objK3);
                    V.o oVarA2 = androidx.compose.ui.focus.a.a(p045r.P.a(1.0f), (p000a0.p) obj3);
                    rVar7.U(-1911249444);
                    Object objK4 = rVar7.K();
                    if (objK4 == z2) {
                        objK4 = new C0214f(interfaceC0119f1, 9);
                        rVar7.e0(objK4);
                    }
                    rVar7.r(false);
                    AbstractC0636g.a(str3, (E1.c) objK4, oVarA2, false, false, kA, s2, q2, true, 0, 0, null, null, null, p2, null, rVar7, 102236208, 0, 48664);
                    rVar7.r(true);
                }
                return mVar;
            default:
                J.r rVar8 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar8.A()) {
                    rVar8.P();
                } else {
                    G.M0 m2 = e1.p;
                    G.t0 t0Var = new G.t0(p063x.e.a(10), p063x.e.a(12), p063x.e.a(16), p063x.e.a(20), p063x.e.a(26));
                    f1 f1Var = (f1) obj4;
                    long j2 = f1Var.f3626h;
                    long jD = p006c0.I.d(4294571775L);
                    long jE = e1.e();
                    long jE2 = e1.e();
                    long jE3 = e1.e();
                    long j3 = f1Var.f3625g;
                    long jB = C0316s.b(0.72f, j3);
                    long jD2 = p006c0.I.d(4280945416L);
                    J.X0 x4 = AbstractC0098y.a;
                    long j4 = I.a.f1457c;
                    long j5 = I.a.f1460f;
                    long j6 = I.a.f1465k;
                    long j7 = I.a.f1461g;
                    long j8 = I.a.f1458d;
                    long j9 = I.a.f1456b;
                    long j10 = I.a.a;
                    long j11 = I.a.f1459e;
                    long j12 = I.a.f1462h;
                    long j13 = I.a.f1463i;
                    long j14 = I.a.f1464j;
                    long j15 = f1Var.f3632n;
                    long j16 = f1Var.f3621c;
                    long j17 = f1Var.f3629k;
                    long j18 = f1Var.f3628j;
                    long j19 = f1Var.f3633o;
                    long j20 = f1Var.f3622d;
                    long j21 = f1Var.f3624f;
                    long j22 = f1Var.f3630l;
                    long j23 = f1Var.f3623e;
                    G.N.a(new C0096w(j2, j17, j18, jD, j4, j19, j20, j21, jE, j22, j5, j6, j7, j20, jE2, j23, jE3, j21, j19, j2, j8, j9, j15, jD2, j10, j11, j3, jB, j12, j13, j14, j21, j21, j3, j23, j16), t0Var, m2, (R.a) ((E1.e) obj3), rVar8, 384);
                }
                return mVar;
        }
    }

    public /* synthetic */ C0246l(Object obj, int i2, Object obj2) {
        this.f3701h = i2;
        this.f3702i = obj;
        this.f3703j = obj2;
    }
}
