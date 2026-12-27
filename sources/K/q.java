package K;

import C.C0026o;
import J.C0112c;
import J.C0149v;
import J.C0152w0;
import J.F0;
import J.InterfaceC0116e;
import J.L0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends G {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f2091e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f2093g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f2090d = new q(1, 2, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f2092f = new q(1, 2, 2);

    static {
        int i2 = 1;
        f2091e = new q(i2, i2, 1);
        int i3 = 1;
        f2093g = new q(i3, i3, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i2, int i3, int i4) {
        super(i2, i3);
        this.f2094c = i4;
    }

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        int iC;
        int iO;
        switch (this.f2094c) {
            case 0:
                Object objB = ((E1.a) c0026o.d(0)).b();
                C0112c c0112c = (C0112c) c0026o.d(1);
                int iC2 = c0026o.c(0);
                F1.j.c(interfaceC0116e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                c0112c.getClass();
                l2.Q(l2.c(c0112c), objB);
                interfaceC0116e.c(iC2, objB);
                interfaceC0116e.h(objB);
                break;
            case 1:
                C0112c c0112c2 = (C0112c) c0026o.d(0);
                int iC3 = c0026o.c(0);
                interfaceC0116e.b();
                c0112c2.getClass();
                interfaceC0116e.a(iC3, l2.y(l2.c(c0112c2)));
                break;
            case 2:
                Object objD = c0026o.d(0);
                C0112c c0112c3 = (C0112c) c0026o.d(1);
                int iC4 = c0026o.c(0);
                if (objD instanceof F0) {
                    ((ArrayList) c0149v.f1997c).add(((F0) objD).a);
                }
                int iC5 = l2.c(c0112c3);
                int iG = l2.g(l2.I(iC5, iC4));
                Object[] objArr = l2.f1826c;
                Object obj = objArr[iG];
                objArr[iG] = objD;
                if (obj instanceof F0) {
                    int iO2 = l2.o() - l2.I(iC5, iC4);
                    F0 f2 = (F0) obj;
                    C0112c c0112c4 = f2.f1780b;
                    if (c0112c4 == null || !c0112c4.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = l2.c(c0112c4);
                        iO = l2.o() - l2.f(l2.f1825b, l2.p(l2.q(iC) + iC));
                    }
                    c0149v.h(f2.a, iO2, iC, iO);
                } else if (obj instanceof C0152w0) {
                    ((C0152w0) obj).d();
                }
                break;
            default:
                Object objD2 = c0026o.d(0);
                int iC6 = c0026o.c(0);
                if (objD2 instanceof F0) {
                    ((ArrayList) c0149v.f1997c).add(((F0) objD2).a);
                }
                int iG2 = l2.g(l2.I(l2.f1842t, iC6));
                Object[] objArr2 = l2.f1826c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objD2;
                if (obj2 instanceof F0) {
                    c0149v.h(((F0) obj2).a, l2.o() - l2.I(l2.f1842t, iC6), -1, -1);
                } else if (obj2 instanceof C0152w0) {
                    ((C0152w0) obj2).d();
                }
                break;
        }
    }

    @Override // K.G
    public final String b(int i2) {
        switch (this.f2094c) {
            case 0:
                return p031l0.c.r(i2, 0) ? "insertIndex" : super.b(i2);
            case 1:
                return p031l0.c.r(i2, 0) ? "insertIndex" : super.b(i2);
            case 2:
                return p031l0.c.r(i2, 0) ? "groupSlotIndex" : super.b(i2);
            default:
                return p031l0.c.r(i2, 0) ? "groupSlotIndex" : super.b(i2);
        }
    }

    @Override // K.G
    public final String c(int i2) {
        switch (this.f2094c) {
            case 0:
                if (H1.a.q(i2, 0)) {
                    return "factory";
                }
                return H1.a.q(i2, 1) ? "groupAnchor" : super.c(i2);
            case 1:
                return H1.a.q(i2, 0) ? "groupAnchor" : super.c(i2);
            case 2:
                if (H1.a.q(i2, 0)) {
                    return "value";
                }
                return H1.a.q(i2, 1) ? "anchor" : super.c(i2);
            default:
                return H1.a.q(i2, 0) ? "value" : super.c(i2);
        }
    }
}
