package K;

import C.C0026o;
import J.C0112c;
import J.C0149v;
import J.InterfaceC0116e;
import J.J0;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f2095c = new r(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        J0 j2 = (J0) c0026o.d(1);
        C0112c c0112c = (C0112c) c0026o.d(0);
        l2.d();
        c0112c.getClass();
        l2.v(j2, j2.a(c0112c));
        l2.j();
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "anchor";
        }
        return H1.a.q(i2, 1) ? "from" : super.c(i2);
    }
}
