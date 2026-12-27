package K;

import C.C0026o;
import J.C0121g0;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: renamed from: K.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0164f extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0164f f2079c = new C0164f(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        R.b bVar = (R.b) c0026o.d(1);
        int i2 = bVar != null ? bVar.a : 0;
        C0159a c0159a = (C0159a) c0026o.d(0);
        if (i2 > 0) {
            interfaceC0116e = new C0121g0(interfaceC0116e, i2);
        }
        c0159a.S(interfaceC0116e, l2, c0149v);
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "changes";
        }
        return H1.a.q(i2, 1) ? "effectiveNodeIndex" : super.c(i2);
    }
}
