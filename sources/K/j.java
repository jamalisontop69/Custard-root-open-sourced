package K;

import C.C0026o;
import J.C0112c;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f2083c = new j(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        int i2;
        R.b bVar = (R.b) c0026o.d(0);
        C0112c c0112c = (C0112c) c0026o.d(1);
        F1.j.c(interfaceC0116e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        int iC = l2.c(c0112c);
        C0114d.R(l2.f1842t < iC);
        K1.j.N(l2, interfaceC0116e, iC);
        int i3 = l2.f1842t;
        int iZ = l2.f1844v;
        while (iZ >= 0 && !C0114d.m(l2.f1825b, l2.p(iZ))) {
            iZ = l2.z(l2.f1825b, iZ);
        }
        int iQ = iZ + 1;
        int iF = 0;
        while (iQ < i3) {
            if (l2.r(i3, iQ)) {
                if (C0114d.m(l2.f1825b, l2.p(iQ))) {
                    iF = 0;
                }
                iQ++;
            } else {
                iF += C0114d.m(l2.f1825b, l2.p(iQ)) ? 1 : C0114d.o(l2.f1825b, l2.p(iQ));
                iQ += l2.q(iQ);
            }
        }
        while (true) {
            i2 = l2.f1842t;
            if (i2 >= iC) {
                break;
            }
            if (l2.r(iC, i2)) {
                int i4 = l2.f1842t;
                if (i4 < l2.f1843u && C0114d.m(l2.f1825b, l2.p(i4))) {
                    interfaceC0116e.h(l2.y(l2.f1842t));
                    iF = 0;
                }
                l2.K();
            } else {
                iF += l2.F();
            }
        }
        C0114d.R(i2 == iC);
        bVar.a = iF;
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "effectiveNodeIndexOut";
        }
        return H1.a.q(i2, 1) ? "anchor" : super.c(i2);
    }
}
