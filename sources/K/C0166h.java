package K;

import C.C0026o;
import J.AbstractC0115d0;
import J.AbstractC0145t;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: renamed from: K.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0166h extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0166h f2081c = new C0166h(0, 4, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        AbstractC0115d0 abstractC0115d0 = (AbstractC0115d0) c0026o.d(2);
        AbstractC0145t abstractC0145t = (AbstractC0145t) c0026o.d(1);
        abstractC0145t.j(abstractC0115d0);
        C0114d.x("Could not resolve state for movable content");
        throw null;
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "resolvedState";
        }
        if (H1.a.q(i2, 1)) {
            return "resolvedCompositionContext";
        }
        if (H1.a.q(i2, 2)) {
            return "from";
        }
        return H1.a.q(i2, 3) ? "to" : super.c(i2);
    }
}
