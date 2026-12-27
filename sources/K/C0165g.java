package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;
import java.util.List;

/* JADX INFO: renamed from: K.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0165g extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0165g f2080c = new C0165g(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        int i2 = ((R.b) c0026o.d(0)).a;
        List list = (List) c0026o.d(1);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            F1.j.c(interfaceC0116e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            int i4 = i2 + i3;
            interfaceC0116e.a(i4, obj);
            interfaceC0116e.c(i4, obj);
        }
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "effectiveNodeIndex";
        }
        return H1.a.q(i2, 1) ? "nodes" : super.c(i2);
    }
}
