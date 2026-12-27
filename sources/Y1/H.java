package Y1;

import p006c0.C0316s;
import p019h0.C0340e;
import p019h0.C0341f;
import p045r.AbstractC0480c;
import p045r.InterfaceC0495s;

/* JADX INFO: loaded from: classes.dex */
public final class H implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final H f3376i = new H(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final H f3377j = new H(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final H f3378k = new H(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final H f3379l = new H(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final H f3380m = new H(4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final H f3381n = new H(5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final H f3382o = new H(6);
    public static final H p = new H(7);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final H f3383q = new H(8);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final H f3384r = new H(9);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final H f3385s = new H(10);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final H f3386t = new H(11);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final H f3387u = new H(12);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final H f3388v = new H(13);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final H f3389w = new H(14);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final H f3390x = new H(15);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3391h;

    public /* synthetic */ H(int i2) {
        this.f3391h = i2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        V.l lVar = V.l.f3043b;
        p050s1.m mVar = p050s1.m.a;
        switch (this.f3391h) {
            case 0:
                J.r rVar = (J.r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue & 17) == 16 && rVar.A()) {
                    rVar.P();
                } else {
                    G.G0.b("connect without pairing", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 6, 0, 131070);
                }
                break;
            case 1:
                J.r rVar2 = (J.r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue2 & 17) == 16 && rVar2.A()) {
                    rVar2.P();
                } else {
                    G.G0.b("reset pairing", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 6, 0, 131070);
                }
                break;
            case 2:
                J.r rVar3 = (J.r) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue3 & 17) == 16 && rVar3.A()) {
                    rVar3.P();
                } else {
                    G.G0.b("open dev settings", null, e1.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar3, 6, 0, 131066);
                }
                break;
            case 3:
                InterfaceC0495s interfaceC0495s = (InterfaceC0495s) obj;
                J.r rVar4 = (J.r) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                F1.j.e(interfaceC0495s, "$this$TiraBackdrop");
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= rVar4.g(interfaceC0495s) ? 4 : 2;
                }
                if ((iIntValue4 & 19) == 18 && rVar4.A()) {
                    rVar4.P();
                } else {
                    S1.a.e(androidx.compose.foundation.layout.d.g(interfaceC0495s.a(V.b.f3025l), 180), rVar4, 6);
                }
                break;
            case 4:
                J.r rVar5 = (J.r) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$TextButton");
                if ((iIntValue5 & 17) == 16 && rVar5.A()) {
                    rVar5.P();
                } else {
                    G.G0.b("RUN ANYWAY", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar5, 6, 0, 131070);
                }
                break;
            case 5:
                J.r rVar6 = (J.r) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$TextButton");
                if ((iIntValue6 & 17) == 16 && rVar6.A()) {
                    rVar6.P();
                } else {
                    G.G0.b("CANCEL", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar6, 6, 0, 131070);
                }
                break;
            case 6:
                J.r rVar7 = (J.r) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue7 & 17) == 16 && rVar7.A()) {
                    rVar7.P();
                } else {
                    C0341f c0341fB = K1.j.a;
                    if (c0341fB == null) {
                        C0340e c0340e = new C0340e("AutoMirrored.Rounded.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i2 = p019h0.G.a;
                        p006c0.P p2 = new p006c0.P(C0316s.f4444b);
                        J.V0 v2 = new J.V0(1);
                        v2.h(18.0f, 19.0f);
                        v2.d(6.0f);
                        v2.c(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        v2.k(6.0f);
                        v2.c(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        v2.e(5.0f);
                        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        v2.j(-0.45f, -1.0f, -1.0f, -1.0f);
                        v2.d(5.0f);
                        v2.c(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        v2.l(14.0f);
                        v2.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        v2.e(14.0f);
                        v2.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        v2.l(-6.0f);
                        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        v2.j(-1.0f, 0.45f, -1.0f, 1.0f);
                        v2.l(5.0f);
                        v2.c(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        v2.a();
                        v2.h(14.0f, 4.0f);
                        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        v2.e(2.59f);
                        v2.g(-9.13f, 9.13f);
                        v2.c(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                        v2.c(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                        v2.f(19.0f, 6.41f);
                        v2.k(9.0f);
                        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        v2.j(1.0f, -0.45f, 1.0f, -1.0f);
                        v2.k(4.0f);
                        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        v2.e(-5.0f);
                        v2.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        v2.a();
                        C0340e.a(c0340e, v2.f1883h, p2);
                        c0341fB = c0340e.b();
                        K1.j.a = c0341fB;
                    }
                    G.L.a(c0341fB, null, androidx.compose.foundation.layout.d.g(lVar, 16), 0L, rVar7, 432, 8);
                    AbstractC0480c.b(rVar7, androidx.compose.foundation.layout.d.j(6));
                    G.G0.b("sukisu", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar7.l(G.N0.a)).f941m, rVar7, 6, 0, 65534);
                }
                break;
            case 7:
                J.r rVar8 = (J.r) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue8 & 17) == 16 && rVar8.A()) {
                    rVar8.P();
                } else {
                    G.L.a(K1.j.F(), "run again", androidx.compose.foundation.layout.d.g(lVar, 15), 0L, rVar8, 432, 8);
                    AbstractC0480c.b(rVar8, androidx.compose.foundation.layout.d.j(6));
                    G.G0.b("run again", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar8.l(G.N0.a)).f942n, rVar8, 6, 0, 65534);
                }
                break;
            case 8:
                J.r rVar9 = (J.r) obj2;
                int iIntValue9 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue9 & 17) == 16 && rVar9.A()) {
                    rVar9.P();
                } else {
                    G.G0.b("retry", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar9.l(G.N0.a)).f941m, rVar9, 6, 0, 65534);
                }
                break;
            case 9:
                J.r rVar10 = (J.r) obj2;
                int iIntValue10 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue10 & 17) == 16 && rVar10.A()) {
                    rVar10.P();
                } else {
                    G.G0.b("cancel", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar10.l(G.N0.a)).f942n, rVar10, 6, 0, 65534);
                }
                break;
            case 10:
                J.r rVar11 = (J.r) obj2;
                int iIntValue11 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$TextButton");
                if ((iIntValue11 & 17) == 16 && rVar11.A()) {
                    rVar11.P();
                } else {
                    G.G0.b("Done", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar11, 6, 0, 131070);
                }
                break;
            case 11:
                J.r rVar12 = (J.r) obj2;
                int iIntValue12 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$OutlinedButton");
                if ((iIntValue12 & 17) == 16 && rVar12.A()) {
                    rVar12.P();
                } else {
                    G.L.a(K1.j.F(), null, androidx.compose.foundation.layout.d.g(lVar, 15), 0L, rVar12, 432, 8);
                    AbstractC0480c.b(rVar12, androidx.compose.foundation.layout.d.g(lVar, 6));
                    G.G0.b("reload shell", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar12.l(G.N0.a)).f942n, rVar12, 6, 0, 65534);
                }
                break;
            case 12:
                J.r rVar13 = (J.r) obj2;
                int iIntValue13 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue13 & 17) == 16 && rVar13.A()) {
                    rVar13.P();
                } else {
                    G.G0.b("remount", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar13.l(G.N0.a)).f942n, rVar13, 6, 0, 65534);
                }
                break;
            case 13:
                J.r rVar14 = (J.r) obj2;
                int iIntValue14 = ((Number) obj3).intValue();
                F1.j.e((p051t.h) obj, "$this$item");
                if ((iIntValue14 & 17) == 16 && rVar14.A()) {
                    rVar14.P();
                } else {
                    A1.b(0, rVar14);
                }
                break;
            case 14:
                J.r rVar15 = (J.r) obj2;
                int iIntValue15 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$TextButton");
                if ((iIntValue15 & 17) == 16 && rVar15.A()) {
                    rVar15.P();
                } else {
                    G.G0.b("open controls", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar15.l(G.N0.a)).f942n, rVar15, 6, 0, 65534);
                }
                break;
            default:
                J.r rVar16 = (J.r) obj2;
                int iIntValue16 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$TextButton");
                if ((iIntValue16 & 17) == 16 && rVar16.A()) {
                    rVar16.P();
                } else {
                    G.G0.b("library", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar16.l(G.N0.a)).f942n, rVar16, 6, 0, 65534);
                }
                break;
        }
        return mVar;
    }
}
