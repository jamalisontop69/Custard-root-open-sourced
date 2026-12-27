package Y1;

import G.AbstractC0090p;
import G.AbstractC0098y;
import G.C0089o;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import M1.InterfaceC0190y;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import java.util.List;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class S0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f3471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f3472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3476o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3478r;

    public /* synthetic */ S0(boolean z2, InterfaceC0190y interfaceC0190y, Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6, int i2) {
        this.f3469h = i2;
        this.f3470i = z2;
        this.f3471j = interfaceC0190y;
        this.f3472k = context;
        this.f3473l = interfaceC0119f0;
        this.f3474m = interfaceC0119f1;
        this.f3475n = interfaceC0119f2;
        this.f3476o = interfaceC0119f3;
        this.p = interfaceC0119f4;
        this.f3477q = interfaceC0119f5;
        this.f3478r = interfaceC0119f6;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        p050s1.m mVar = p050s1.m.a;
        J.Z z2 = C0132m.a;
        boolean z3 = this.f3470i;
        V.l lVar = V.l.f3043b;
        switch (this.f3469h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    float f2 = 10;
                    V.o oVarH = androidx.compose.foundation.layout.c.h(lVar, 12, f2);
                    p045r.O oA = p045r.N.a(AbstractC0488k.g(f2), V.b.f3030r, rVar, 54);
                    int i2 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarH);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    boolean z4 = rVar.a instanceof InterfaceC0116e;
                    if (!z4) {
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar, i2, c0536h3);
                    }
                    C0536h c0536h4 = C0537i.f6846c;
                    C0114d.T(c0536h4, rVar, oVarD);
                    G.L.a(H1.a.w(), null, androidx.compose.foundation.layout.d.g(lVar, 18), e1.d(), rVar, 432, 0);
                    V.o oVarA = p045r.P.a(1.0f);
                    C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.g(1), V.b.f3031s, rVar, 6);
                    int i3 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                    V.o oVarD2 = V.a.d(rVar, oVarA);
                    if (!z4) {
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar, i3, c0536h3);
                    }
                    C0114d.T(c0536h4, rVar, oVarD2);
                    J.X0 x2 = G.N0.a;
                    G.G0.b("auto shell on root", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(x2)).f937i, rVar, 196614, 0, 65502);
                    G.G0.b("Mount and relaunch SystemUX when root comes up", null, ((C0096w) rVar.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(x2)).f940l, rVar, 6, 0, 65530);
                    rVar.r(true);
                    final InterfaceC0119f0 interfaceC0119f0 = this.f3473l;
                    boolean zBooleanValue = ((Boolean) interfaceC0119f0.getValue()).booleanValue();
                    final InterfaceC0119f0 interfaceC0119f1 = this.f3474m;
                    boolean z5 = ((String) interfaceC0119f1.getValue()) == null && !z3;
                    rVar.U(-391354479);
                    final InterfaceC0190y interfaceC0190y = this.f3471j;
                    boolean zI = rVar.i(interfaceC0190y);
                    final Context context = this.f3472k;
                    boolean zI2 = zI | rVar.i(context);
                    Object objK = rVar.K();
                    if (zI2 || objK == z2) {
                        final InterfaceC0119f0 interfaceC0119f2 = this.f3476o;
                        final InterfaceC0119f0 interfaceC0119f3 = this.p;
                        final InterfaceC0119f0 interfaceC0119f4 = this.f3475n;
                        final InterfaceC0119f0 interfaceC0119f5 = this.f3477q;
                        final InterfaceC0119f0 interfaceC0119f6 = this.f3478r;
                        objK = new E1.c() { // from class: Y1.Q0
                            @Override // E1.c
                            public final Object k(Object obj3) {
                                Boolean bool = (Boolean) obj3;
                                boolean zBooleanValue2 = bool.booleanValue();
                                List list = AbstractC0225a1.a;
                                InterfaceC0119f0 interfaceC0119f7 = interfaceC0119f1;
                                if (((String) interfaceC0119f7.getValue()) == null) {
                                    InterfaceC0119f0 interfaceC0119f8 = interfaceC0119f0;
                                    interfaceC0119f8.setValue(bool);
                                    String str = zBooleanValue2 ? "Enabling SystemUX on root…" : "Restoring stock SystemUX…";
                                    AbstractC0225a1.e(interfaceC0190y, interfaceC0119f7, interfaceC0119f4, interfaceC0119f2, context, interfaceC0119f3, interfaceC0119f8, interfaceC0119f5, interfaceC0119f6, str, new R0(0, zBooleanValue2));
                                }
                                return p050s1.m.a;
                            }
                        };
                        rVar.e0(objK);
                    }
                    rVar.r(false);
                    F.c(zBooleanValue, (E1.c) objK, null, z5, rVar, 0, 4);
                    rVar.r(true);
                }
                return mVar;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.g(lVar, 14);
                    float f3 = 10;
                    C0499w c0499wA2 = AbstractC0497u.a(AbstractC0488k.g(f3), V.b.f3031s, rVar2, 6);
                    int i4 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N3 = rVar2.n();
                    V.o oVarD3 = V.a.d(rVar2, oVarG);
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
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar2, i4, c0536h5);
                    }
                    C0114d.T(C0537i.f6846c, rVar2, oVarD3);
                    J.X0 x3 = G.N0.a;
                    G.G0.b("Custom shell is off", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x3)).f937i, rVar2, 196614, 0, 65502);
                    C0.K k2 = ((G.M0) rVar2.l(x3)).f940l;
                    J.X0 x4 = AbstractC0098y.a;
                    G.G0.b("Turn it on to mount the bundled Tiramisu SystemUX APK over the stock shell. The swap takes effect immediately - no reboot.", null, ((C0096w) rVar2.l(x4)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar2, 6, 0, 65530);
                    InterfaceC0119f0 interfaceC0119f7 = this.f3473l;
                    boolean z6 = z3 && ((String) interfaceC0119f7.getValue()) == null;
                    p063x.d dVar = p063x.e.a;
                    float f4 = 20;
                    p045r.J j2 = new p045r.J(f4, f3, f4, f3);
                    p045r.J j3 = AbstractC0090p.a;
                    C0089o c0089oA = AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar2.l(x4)).f1278b, 0L, 0L, rVar2, 12);
                    FillElement fillElement = androidx.compose.foundation.layout.d.a;
                    rVar2.U(-391067121);
                    InterfaceC0190y interfaceC0190y2 = this.f3471j;
                    boolean zI3 = rVar2.i(interfaceC0190y2);
                    Context context2 = this.f3472k;
                    boolean zI4 = zI3 | rVar2.i(context2);
                    Object objK2 = rVar2.K();
                    if (zI4 || objK2 == z2) {
                        objK2 = new U0(3, interfaceC0119f7, this.f3474m, this.f3475n, this.f3476o, this.p, this.f3477q, this.f3478r, interfaceC0190y2, context2);
                        rVar2.e0(objK2);
                    }
                    rVar2.r(false);
                    G.p0.b((E1.a) objK2, fillElement, z6, dVar, c0089oA, null, null, j2, null, R.f.b(-258828252, new C0248m(interfaceC0119f7, 3), rVar2), rVar2, 817889328, 352);
                    rVar2.r(true);
                }
                return mVar;
        }
    }
}
