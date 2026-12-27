package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f2103c = new z(0, 1, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        ((ArrayList) c0149v.f1999e).add((E1.a) c0026o.d(0));
    }

    @Override // K.G
    public final String c(int i2) {
        return H1.a.q(i2, 0) ? "effect" : super.c(i2);
    }
}
