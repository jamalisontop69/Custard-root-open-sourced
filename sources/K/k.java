package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f2084c = new k(0, 1, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        F1.j.c(interfaceC0116e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        for (Object obj : (Object[]) c0026o.d(0)) {
            interfaceC0116e.h(obj);
        }
    }

    @Override // K.G
    public final String c(int i2) {
        return H1.a.q(i2, 0) ? "nodes" : super.c(i2);
    }
}
