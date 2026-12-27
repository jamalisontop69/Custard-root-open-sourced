package Y1;

import G.AbstractC0090p;
import G.C0089o;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import M1.C0183q;
import M1.InterfaceC0190y;
import android.content.Context;
import p006c0.C0316s;
import p033m.C0416t;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f3725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3731n;

    public m1(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, R1.d dVar, Context context) {
        this.f3725h = dVar;
        this.f3726i = context;
        this.f3727j = interfaceC0119f0;
        this.f3728k = interfaceC0119f1;
        this.f3729l = interfaceC0119f2;
        this.f3730m = interfaceC0119f3;
        this.f3731n = interfaceC0119f4;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        long j2;
        String str;
        InterfaceC0119f0 interfaceC0119f0;
        final Context context;
        InterfaceC0190y interfaceC0190y;
        J.Z z2;
        J.r rVar;
        long j3;
        long j4;
        boolean z3;
        final InterfaceC0119f0 interfaceC0119f1;
        J.r rVar2 = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
            rVar2.P();
        } else {
            V.l lVar = V.l.f3043b;
            float f2 = 18;
            float f3 = 14;
            V.o oVarH = androidx.compose.foundation.layout.c.h(androidx.compose.foundation.layout.d.a, f2, f3);
            V.f fVar = V.b.f3030r;
            p045r.O oA = p045r.N.a(AbstractC0488k.g(f3), fVar, rVar2, 54);
            int i2 = rVar2.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar2.n();
            V.o oVarD = V.a.d(rVar2, oVarH);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            boolean z4 = rVar2.a instanceof InterfaceC0116e;
            if (!z4) {
                C0114d.H();
                throw null;
            }
            rVar2.Y();
            if (rVar2.f1963O) {
                rVar2.m(c0542n);
            } else {
                rVar2.h0();
            }
            C0536h c0536h = C0537i.f6848e;
            C0114d.T(c0536h, rVar2, oA);
            C0536h c0536h2 = C0537i.f6847d;
            C0114d.T(c0536h2, rVar2, interfaceC0142r0N);
            C0536h c0536h3 = C0537i.f6849f;
            if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar2, i2, c0536h3);
            }
            C0536h c0536h4 = C0537i.f6846c;
            C0114d.T(c0536h4, rVar2, oVarD);
            V.o oVarA = p045r.P.a(1.0f);
            C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.g(3), V.b.f3031s, rVar2, 6);
            int i3 = rVar2.f1964P;
            InterfaceC0142r0 interfaceC0142r0N2 = rVar2.n();
            V.o oVarD2 = V.a.d(rVar2, oVarA);
            if (!z4) {
                C0114d.H();
                throw null;
            }
            rVar2.Y();
            if (rVar2.f1963O) {
                rVar2.m(c0542n);
            } else {
                rVar2.h0();
            }
            C0114d.T(c0536h, rVar2, c0499wA);
            C0114d.T(c0536h2, rVar2, interfaceC0142r0N2);
            if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                B.j.m(i3, rVar2, i3, c0536h3);
            }
            C0114d.T(c0536h4, rVar2, oVarD2);
            float f4 = 8;
            p045r.O oA2 = p045r.N.a(AbstractC0488k.g(f4), fVar, rVar2, 54);
            int i4 = rVar2.f1964P;
            InterfaceC0142r0 interfaceC0142r0N3 = rVar2.n();
            V.o oVarD3 = V.a.d(rVar2, lVar);
            if (!z4) {
                C0114d.H();
                throw null;
            }
            rVar2.Y();
            if (rVar2.f1963O) {
                rVar2.m(c0542n);
            } else {
                rVar2.h0();
            }
            C0114d.T(c0536h, rVar2, oA2);
            C0114d.T(c0536h2, rVar2, interfaceC0142r0N3);
            if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar2, i4, c0536h3);
            }
            C0114d.T(c0536h4, rVar2, oVarD3);
            G.G0.b("SystemUX", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar2).f937i, rVar2, 196614, 0, 65502);
            InterfaceC0119f0 interfaceC0119f2 = this.f3727j;
            Boolean bool = (Boolean) interfaceC0119f2.getValue();
            rVar2.U(-1027161337);
            Boolean bool2 = Boolean.TRUE;
            if (F1.j.a(bool, bool2)) {
                j2 = F.a;
            } else if (F1.j.a(bool, Boolean.FALSE)) {
                j2 = G.p0.g(rVar2).f1294s;
            } else {
                if (bool != null) {
                    throw new C0183q();
                }
                j2 = F.f3359c;
            }
            rVar2.r(false);
            p063x.d dVar = p063x.e.a;
            long jB = C0316s.b(0.14f, j2);
            C0416t c0416tB = S1.a.b(1, C0316s.b(0.45f, j2));
            InterfaceC0119f0 interfaceC0119f3 = this.f3728k;
            InterfaceC0119f0 interfaceC0119f4 = this.f3729l;
            G.y0.a(null, dVar, jB, 0.0f, c0416tB, R.f.b(1875778091, new k1(j2, interfaceC0119f3, interfaceC0119f4, interfaceC0119f2), rVar2), rVar2, 12582912, 57);
            rVar2.r(true);
            if (A1.c(interfaceC0119f3)) {
                str = ((Boolean) interfaceC0119f4.getValue()).booleanValue() ? "Mounting the custom shell and reloading SystemUX…" : "Restoring the stock SystemUX shell and reloading…";
            } else if (F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2)) {
                str = "Tiramisu shell is active over stock SystemUX";
            } else {
                str = F1.j.a((Boolean) interfaceC0119f2.getValue(), Boolean.FALSE) ? "Custom shell is off - turn on to replace the stock Meta shell" : "Checking SystemUX status…";
            }
            G.G0.b(str, null, G.p0.g(rVar2).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar2).f940l, rVar2, 0, 0, 65530);
            InterfaceC0119f0 interfaceC0119f5 = this.f3730m;
            G.G0.b("auto shell on root: " + (((Boolean) interfaceC0119f5.getValue()).booleanValue() ? "on" : "off") + " (persisted)", null, G.p0.g(rVar2).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G.p0.h(rVar2).f943o, rVar2, 0, 0, 65530);
            rVar2.U(44949591);
            boolean zA = F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2);
            J.Z z5 = C0132m.a;
            InterfaceC0190y interfaceC0190y2 = this.f3725h;
            final Context context2 = this.f3726i;
            final InterfaceC0119f0 interfaceC0119f6 = this.f3731n;
            if (!zA || ((Boolean) interfaceC0119f3.getValue()).booleanValue()) {
                interfaceC0119f0 = interfaceC0119f6;
                context = context2;
                interfaceC0190y = interfaceC0190y2;
                z2 = z5;
                rVar = rVar2;
            } else {
                float f5 = 2;
                p045r.O oA3 = p045r.N.a(AbstractC0488k.g(f5), fVar, rVar2, 54);
                int i5 = rVar2.f1964P;
                InterfaceC0142r0 interfaceC0142r0N4 = rVar2.n();
                V.o oVarD4 = V.a.d(rVar2, lVar);
                if (!z4) {
                    C0114d.H();
                    throw null;
                }
                rVar2.Y();
                if (rVar2.f1963O) {
                    rVar2.m(c0542n);
                } else {
                    rVar2.h0();
                }
                C0114d.T(c0536h, rVar2, oA3);
                C0114d.T(c0536h2, rVar2, interfaceC0142r0N4);
                if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i5))) {
                    B.j.m(i5, rVar2, i5, c0536h3);
                }
                C0114d.T(c0536h4, rVar2, oVarD4);
                p045r.J j5 = new p045r.J(f4, f5, f4, f5);
                float f6 = 30;
                V.o oVarB = androidx.compose.foundation.layout.d.b(lVar, f6);
                rVar2.U(-1027084788);
                boolean zI = rVar2.i(interfaceC0190y2) | rVar2.i(context2);
                Object objK = rVar2.K();
                if (zI || objK == z5) {
                    final R1.d dVar2 = (R1.d) interfaceC0190y2;
                    z3 = false;
                    final byte b2 = 0 == true ? 1 : 0;
                    objK = new E1.a() { // from class: Y1.j1
                        @Override // E1.a
                        public final Object b() {
                            p050s1.m mVar = p050s1.m.a;
                            Context context3 = context2;
                            InterfaceC0119f0 interfaceC0119f7 = interfaceC0119f6;
                            InterfaceC0190y interfaceC0190y3 = dVar2;
                            switch (b2) {
                                case 0:
                                    V1.z zVar = V1.z.QUICK_CONTROLS;
                                    float f7 = A1.a;
                                    interfaceC0119f7.setValue(null);
                                    M1.A.p((R1.d) interfaceC0190y3, null, null, new o1(context3, zVar, interfaceC0119f7, null), 3);
                                    break;
                                default:
                                    V1.z zVar2 = V1.z.LIBRARY;
                                    float f8 = A1.a;
                                    interfaceC0119f7.setValue(null);
                                    M1.A.p((R1.d) interfaceC0190y3, null, null, new o1(context3, zVar2, interfaceC0119f7, null), 3);
                                    break;
                            }
                            return mVar;
                        }
                    };
                    rVar2.e0(objK);
                } else {
                    z3 = false;
                }
                rVar2.r(z3);
                context = context2;
                rVar = rVar2;
                G.p0.f((E1.a) objK, oVarB, false, null, null, null, null, j5, null, O.f3434b, rVar2, 817889328, 380);
                p045r.J j6 = new p045r.J(f4, f5, f4, f5);
                V.o oVarB2 = androidx.compose.foundation.layout.d.b(lVar, f6);
                rVar.U(-1027071163);
                interfaceC0190y = interfaceC0190y2;
                boolean zI2 = rVar.i(interfaceC0190y) | rVar.i(context);
                Object objK2 = rVar.K();
                if (zI2 || objK2 == z5) {
                    final R1.d dVar3 = (R1.d) interfaceC0190y;
                    interfaceC0119f1 = interfaceC0119f6;
                    final int i6 = 1;
                    objK2 = new E1.a() { // from class: Y1.j1
                        @Override // E1.a
                        public final Object b() {
                            p050s1.m mVar = p050s1.m.a;
                            Context context3 = context;
                            InterfaceC0119f0 interfaceC0119f7 = interfaceC0119f1;
                            InterfaceC0190y interfaceC0190y3 = dVar3;
                            switch (i6) {
                                case 0:
                                    V1.z zVar = V1.z.QUICK_CONTROLS;
                                    float f7 = A1.a;
                                    interfaceC0119f7.setValue(null);
                                    M1.A.p((R1.d) interfaceC0190y3, null, null, new o1(context3, zVar, interfaceC0119f7, null), 3);
                                    break;
                                default:
                                    V1.z zVar2 = V1.z.LIBRARY;
                                    float f8 = A1.a;
                                    interfaceC0119f7.setValue(null);
                                    M1.A.p((R1.d) interfaceC0190y3, null, null, new o1(context3, zVar2, interfaceC0119f7, null), 3);
                                    break;
                            }
                            return mVar;
                        }
                    };
                    rVar.e0(objK2);
                } else {
                    interfaceC0119f1 = interfaceC0119f6;
                }
                rVar.r(false);
                interfaceC0119f0 = interfaceC0119f1;
                z2 = z5;
                G.p0.f((E1.a) objK2, oVarB2, false, null, null, null, null, j6, null, O.f3435c, rVar, 817889328, 380);
                rVar.r(true);
            }
            rVar.r(false);
            String str2 = (String) interfaceC0119f0.getValue();
            rVar.U(44984987);
            if (str2 != null) {
                G.G0.b(str2, null, F.f3358b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, G.p0.h(rVar).f943o, rVar, 384, 3120, 55290);
            }
            rVar.r(false);
            rVar.r(true);
            boolean z6 = (((Boolean) interfaceC0119f2.getValue()) == null || ((Boolean) interfaceC0119f3.getValue()).booleanValue()) ? false : true;
            float f7 = 10;
            p045r.J j7 = new p045r.J(f2, f7, f2, f7);
            p045r.J j8 = AbstractC0090p.a;
            rVar.U(1914308976);
            long j9 = F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2) ? G.p0.g(rVar).f1269G : ((C0316s) e1.f3595c.getValue()).a;
            rVar.r(false);
            if (F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2)) {
                rVar.U(1914314990);
                j3 = G.p0.g(rVar).f1292q;
                rVar.r(false);
            } else {
                rVar.U(1914316942);
                j3 = G.p0.g(rVar).f1278b;
                rVar.r(false);
            }
            rVar.U(1914318892);
            long jB2 = F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2) ? C0316s.b(0.6f, G.p0.g(rVar).f1269G) : C0316s.b(0.18f, e1.d());
            rVar.r(false);
            if (F1.j.a((Boolean) interfaceC0119f2.getValue(), bool2)) {
                rVar.U(1914327797);
                j4 = G.p0.g(rVar).f1294s;
                rVar.r(false);
            } else {
                rVar.U(1914329973);
                j4 = G.p0.g(rVar).f1294s;
                rVar.r(false);
            }
            C0089o c0089oA = AbstractC0090p.a(j9, j3, jB2, j4, rVar, 0);
            rVar.U(1914299766);
            boolean zI3 = rVar.i(interfaceC0190y) | rVar.i(context);
            Object objK3 = rVar.K();
            if (zI3 || objK3 == z2) {
                objK3 = new C0236g(interfaceC0119f3, interfaceC0119f2, interfaceC0119f4, interfaceC0119f0, interfaceC0119f5, (R1.d) interfaceC0190y, context);
                rVar.e0(objK3);
            }
            rVar.r(false);
            G.p0.b((E1.a) objK3, null, z6, dVar, c0089oA, null, null, j7, null, R.f.b(-1909787696, new l1(interfaceC0119f3, interfaceC0119f4, interfaceC0119f2), rVar), rVar, 817889280, 354);
            rVar.r(true);
        }
        return p050s1.m.a;
    }
}
