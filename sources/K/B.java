package K;

import C.C0026o;
import J.C0114d;
import J.C0149v;
import J.C0152w0;
import J.F0;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class B extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f2050c = new B(1, 0, 2);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        int iC = c0026o.c(0);
        int iO = l2.o();
        int i2 = l2.f1844v;
        int iH = l2.H(l2.f1825b, l2.p(i2));
        int iF = l2.f(l2.f1825b, l2.p(i2 + 1));
        for (int iMax = Math.max(iH, iF - iC); iMax < iF; iMax++) {
            Object obj = l2.f1826c[l2.g(iMax)];
            if (obj instanceof F0) {
                c0149v.h(((F0) obj).a, iO - iMax, -1, -1);
            } else if (obj instanceof C0152w0) {
                ((C0152w0) obj).d();
            }
        }
        C0114d.R(iC > 0);
        int i3 = l2.f1844v;
        int iH2 = l2.H(l2.f1825b, l2.p(i3));
        int iF2 = l2.f(l2.f1825b, l2.p(i3 + 1)) - iC;
        C0114d.R(iF2 >= iH2);
        l2.E(iF2, iC, i3);
        int i4 = l2.f1832i;
        if (i4 >= iH2) {
            l2.f1832i = i4 - iC;
        }
    }

    @Override // K.G
    public final String b(int i2) {
        return p031l0.c.r(i2, 0) ? "count" : super.b(i2);
    }
}
