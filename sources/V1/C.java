package V1;

import J.C0135n0;
import Y1.A1;
import Y1.C0266v0;
import Y1.C0272y0;
import Y1.EnumC0268w0;
import Y1.M0;
import Y1.V;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import p027k.C0370p;
import p030l.AbstractC0377e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3068h;

    public /* synthetic */ C(int i2) {
        this.f3068h = i2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean z2;
        p050s1.m mVar = p050s1.m.a;
        switch (this.f3068h) {
            case 0:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 1:
                String str = (String) obj;
                F1.j.e(str, "it");
                return Boolean.valueOf(L1.i.a0(str, "_adb-tls-connect", false));
            case 2:
                W1.p pVar = (W1.p) obj;
                F1.j.e(pVar, "it");
                return "/data/local/tmp/.tiramisu/" + pVar.f3240b;
            case 3:
                W1.p pVar2 = (W1.p) obj;
                F1.j.e(pVar2, "it");
                return "/data/local/tmp/.tiramisu/" + pVar2.f3240b;
            case 4:
                return "pkill -f \"[.]tiramisu/inject -p " + ((Integer) obj).intValue() + " \" 2>/dev/null || true";
            case 5:
                A0.i iVar = (A0.i) obj;
                F1.j.e(iVar, "$this$semantics");
                J1.d[] dVarArr = A0.s.a;
                iVar.c(A0.p.f161h, mVar);
                return mVar;
            case 6:
                V v2 = (V) obj;
                F1.j.e(v2, "it");
                return v2.a + " [" + v2.f3502b + "] " + v2.f3503c;
            case 7:
                C0370p c0370p = (C0370p) obj;
                F1.j.e(c0370p, "$this$AnimatedContent");
                p050s1.f fVar = (p050s1.f) c0370p.c();
                float f2 = M0.a;
                int i2 = (fVar.f6499h != null ? 1 : 0) + (fVar.f6500i != null ? 1 : 0);
                p050s1.f fVar2 = (p050s1.f) c0370p.a();
                z2 = i2 > (fVar2.f6499h != null ? 1 : 0) + (fVar2.f6500i != null ? 1 : 0);
                return new p027k.w((z2 ? p027k.C.c(new C(8), AbstractC0377e.m(260, 0, null, 6)) : p027k.C.c(new C(9), AbstractC0377e.m(260, 0, null, 6))).a(p027k.C.a(AbstractC0377e.m(240, 0, null, 6))), (z2 ? p027k.C.d(new C(10), AbstractC0377e.m(200, 0, null, 6)) : p027k.C.d(new C(11), AbstractC0377e.m(200, 0, null, 6))).a(p027k.C.b(AbstractC0377e.m(150, 0, null, 6))));
            case 8:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 9:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case 10:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case 11:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 12:
                p050s1.k kVar = (p050s1.k) obj;
                F1.j.e(kVar, "it");
                return ((EnumC0268w0) kVar.f6506h).name();
            case 13:
                C0266v0 c0266v0 = (C0266v0) obj;
                F1.j.e(c0266v0, "it");
                return c0266v0.a;
            case 14:
                C0272y0 c0272y0 = (C0272y0) obj;
                F1.j.e(c0272y0, "it");
                String str2 = c0272y0.a;
                return L1.i.g0(str2) ? "about-text" : str2;
            case 15:
                Context context = (Context) obj;
                F1.j.e(context, "app");
                SimpleDateFormat simpleDateFormat = D.a;
                return D.g(context, true) ? new p050s1.f(Boolean.TRUE, "SystemUX reload requested") : new p050s1.f(Boolean.FALSE, "could not restart SystemUX");
            case 16:
                Context context2 = (Context) obj;
                F1.j.e(context2, "app");
                SimpleDateFormat simpleDateFormat2 = D.a;
                return D.i(context2, true, true, true, true);
            case 17:
                Context context3 = (Context) obj;
                F1.j.e(context3, "app");
                return D.i(context3, false, true, true, false);
            case 18:
                Context context4 = (Context) obj;
                F1.j.e(context4, "app");
                return D.i(context4, true, true, true, false);
            case 19:
                C0370p c0370p2 = (C0370p) obj;
                F1.j.e(c0370p2, "$this$AnimatedContent");
                p050s1.f fVar3 = (p050s1.f) c0370p2.c();
                float f3 = A1.a;
                int i3 = (fVar3.f6499h != null ? 1 : 0) + (fVar3.f6500i != null ? 1 : 0);
                p050s1.f fVar4 = (p050s1.f) c0370p2.a();
                z2 = i3 > (fVar4.f6499h != null ? 1 : 0) + (fVar4.f6500i != null ? 1 : 0);
                return new p027k.w((z2 ? p027k.C.c(new C(20), AbstractC0377e.m(260, 0, null, 6)) : p027k.C.c(new C(21), AbstractC0377e.m(260, 0, null, 6))).a(p027k.C.a(AbstractC0377e.m(240, 0, null, 6))), (z2 ? p027k.C.d(new C(22), AbstractC0377e.m(200, 0, null, 6)) : p027k.C.d(new C(23), AbstractC0377e.m(200, 0, null, 6))).a(p027k.C.b(AbstractC0377e.m(150, 0, null, 6))));
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 21:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case 22:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case 23:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 24:
                F1.j.e((p051t.s) obj, "$this$item");
                return new p051t.b(S1.a.f(p051t.s.f6598b));
            case 25:
                J j2 = (J) obj;
                F1.j.e(j2, "it");
                return "c-" + j2.a;
            case 26:
                L l2 = (L) obj;
                F1.j.e(l2, "it");
                return "s-" + l2.a;
            case 27:
                I i4 = (I) obj;
                F1.j.e(i4, "it");
                return "t-" + i4.a;
            default:
                C0135n0 c0135n0 = Z1.d.a;
                return mVar;
        }
    }
}
