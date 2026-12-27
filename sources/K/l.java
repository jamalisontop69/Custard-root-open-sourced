package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.InterfaceC0143s;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f2085c = new l(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        ((E1.c) c0026o.d(0)).k((InterfaceC0143s) c0026o.d(1));
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "anchor";
        }
        return H1.a.q(i2, 1) ? "composition" : super.c(i2);
    }
}
