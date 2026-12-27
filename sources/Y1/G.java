package Y1;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import p006c0.C0316s;
import p019h0.C0340e;
import p019h0.C0341f;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class G implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G f3365i = new G(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G f3366j = new G(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G f3367k = new G(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G f3368l = new G(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G f3369m = new G(4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final G f3370n = new G(5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final G f3371o = new G(6);
    public static final G p = new G(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3372h;

    public /* synthetic */ G(int i2) {
        this.f3372h = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0341f c0341f;
        V.l lVar = V.l.f3043b;
        p050s1.m mVar = p050s1.m.a;
        switch (this.f3372h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    G.G0.b("code", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 6, 0, 131070);
                }
                return mVar;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    C0341f c0341f2 = H1.a.a;
                    if (c0341f2 != null) {
                        c0341f = c0341f2;
                    } else {
                        C0340e c0340e = new C0340e("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i2 = p019h0.G.a;
                        p006c0.P p2 = new p006c0.P(C0316s.f4444b);
                        J.V0 v2 = new J.V0(1);
                        v2.h(19.0f, 11.0f);
                        v2.d(7.83f);
                        v2.g(4.88f, -4.88f);
                        v2.c(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
                        v2.c(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        v2.g(-6.59f, 6.59f);
                        v2.c(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                        v2.g(6.59f, 6.59f);
                        v2.c(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                        v2.c(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        v2.f(7.83f, 13.0f);
                        v2.d(19.0f);
                        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        v2.j(-0.45f, -1.0f, -1.0f, -1.0f);
                        v2.a();
                        C0340e.a(c0340e, v2.f1883h, p2);
                        C0341f c0341fB = c0340e.b();
                        H1.a.a = c0341fB;
                        c0341f = c0341fB;
                    }
                    G.L.a(c0341f, "Back", null, 0L, rVar2, 48, 12);
                }
                return mVar;
            case 2:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    G.L.a(p031l0.c.A(), "Appearance and updates", null, e1.f(), rVar3, 48, 4);
                }
                return mVar;
            case 3:
                J.r rVar4 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.A()) {
                    rVar4.P();
                } else {
                    C0341f c0341f3 = H1.a.f1450c;
                    if (c0341f3 == null) {
                        C0340e c0340e2 = new C0340e("Rounded.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = p019h0.G.a;
                        p006c0.P p3 = new p006c0.P(C0316s.f4444b);
                        J.V0 v3 = new J.V0(1);
                        v3.h(15.0f, 20.0f);
                        v3.d(5.0f);
                        v3.k(7.0f);
                        v3.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        v3.e(0.0f);
                        v3.b(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
                        v3.l(13.0f);
                        v3.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        v3.e(10.0f);
                        v3.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        v3.l(0.0f);
                        v3.b(16.0f, 20.45f, 15.55f, 20.0f, 15.0f, 20.0f);
                        v3.a();
                        v3.h(20.0f, 16.0f);
                        v3.k(4.0f);
                        v3.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        v3.d(9.0f);
                        v3.b(7.9f, 2.0f, 7.0f, 2.9f, 7.0f, 4.0f);
                        v3.l(12.0f);
                        v3.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        v3.e(9.0f);
                        v3.b(19.1f, 18.0f, 20.0f, 17.1f, 20.0f, 16.0f);
                        v3.a();
                        v3.h(18.0f, 16.0f);
                        v3.d(9.0f);
                        v3.k(4.0f);
                        v3.e(9.0f);
                        v3.k(16.0f);
                        v3.a();
                        C0340e.a(c0340e2, v3.f1883h, p3);
                        C0341f c0341fB2 = c0340e2.b();
                        H1.a.f1450c = c0341fB2;
                        c0341f3 = c0341fB2;
                    }
                    G.L.a(c0341f3, "Copy logs", androidx.compose.foundation.layout.d.g(lVar, 15), e1.f(), rVar4, 432, 0);
                }
                return mVar;
            case 4:
                J.r rVar5 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar5.A()) {
                    rVar5.P();
                } else {
                    G.G0.b("reboot recommended", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar5, 6, 0, 131070);
                }
                return mVar;
            case 5:
                J.r rVar6 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar6.A()) {
                    rVar6.P();
                } else {
                    G.G0.b("Appearance & updates", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar6, 6, 0, 131070);
                }
                return mVar;
            case 6:
                J.r rVar7 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar7.A()) {
                    rVar7.P();
                } else {
                    p046r0.H hE = AbstractC0492o.e(V.b.f3025l, false);
                    int i4 = rVar7.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar7.n();
                    V.o oVarD = V.a.d(rVar7, lVar);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    if (!(rVar7.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar7.Y();
                    if (rVar7.f1963O) {
                        rVar7.m(c0542n);
                    } else {
                        rVar7.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar7, hE);
                    C0114d.T(C0537i.f6847d, rVar7, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar7.f1963O || !F1.j.a(rVar7.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar7, i4, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar7, oVarD);
                    G.L.a(H1.a.w(), null, androidx.compose.foundation.layout.d.g(lVar, 22), e1.d(), rVar7, 432, 0);
                    rVar7.r(true);
                }
                return mVar;
            default:
                J.r rVar8 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar8.A()) {
                    rVar8.P();
                } else {
                    G.G0.b("Root is not active. Tap root on the Root tab first, then come back to enable the custom shell.", androidx.compose.foundation.layout.c.h(lVar, 12, 10), F.f3359c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar8.l(G.N0.a)).f940l, rVar8, 438, 0, 65528);
                }
                return mVar;
        }
    }
}
