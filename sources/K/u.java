package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f2098c = new u(3, 0, 2);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        interfaceC0116e.e(c0026o.c(0), c0026o.c(1), c0026o.c(2));
    }

    @Override // K.G
    public final String b(int i2) {
        if (p031l0.c.r(i2, 0)) {
            return "from";
        }
        if (p031l0.c.r(i2, 1)) {
            return "to";
        }
        return p031l0.c.r(i2, 2) ? "count" : super.b(i2);
    }
}
