package K;

import C.C0026o;
import J.C0149v;
import J.E0;
import J.InterfaceC0116e;
import J.L0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f2099c = new v(0, 1, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        ((ArrayList) c0149v.f1997c).add((E0) c0026o.d(0));
    }

    @Override // K.G
    public final String c(int i2) {
        return H1.a.q(i2, 0) ? "value" : super.c(i2);
    }
}
