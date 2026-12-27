package K;

import C.C0026o;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f2102c = new y(0, 0, 3);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        if (l2.f1837n != 0) {
            C0114d.w("Cannot reset when inserting");
            throw null;
        }
        l2.B();
        l2.f1842t = 0;
        l2.f1843u = l2.m() - l2.f1831h;
        l2.f1832i = 0;
        l2.f1833j = 0;
        l2.f1838o = 0;
    }
}
