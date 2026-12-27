package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class E extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f2053c = new E(1, 0, 2);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        int iC = c0026o.c(0);
        for (int i2 = 0; i2 < iC; i2++) {
            interfaceC0116e.b();
        }
    }

    @Override // K.G
    public final String b(int i2) {
        return p031l0.c.r(i2, 0) ? "count" : super.b(i2);
    }
}
