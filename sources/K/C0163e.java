package K;

import C.C0026o;
import J.C0112c;
import J.C0114d;
import J.C0149v;
import J.F0;
import J.InterfaceC0116e;
import J.L0;
import java.util.ArrayList;

/* JADX INFO: renamed from: K.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0163e extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0163e f2078c = new C0163e(0, 2, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        C0112c c0112c = (C0112c) c0026o.d(0);
        Object objD = c0026o.d(1);
        if (objD instanceof F0) {
            ((ArrayList) c0149v.f1997c).add(((F0) objD).a);
        }
        if (l2.f1837n != 0) {
            C0114d.w("Can only append a slot if not current inserting");
            throw null;
        }
        int i2 = l2.f1832i;
        int i3 = l2.f1833j;
        int iC = l2.c(c0112c);
        int iF = l2.f(l2.f1825b, l2.p(iC + 1));
        l2.f1832i = iF;
        l2.f1833j = iF;
        l2.t(1, iC);
        if (i2 >= iF) {
            i2++;
            i3++;
        }
        l2.f1826c[iF] = objD;
        l2.f1832i = i2;
        l2.f1833j = i3;
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "anchor";
        }
        return H1.a.q(i2, 1) ? "value" : super.c(i2);
    }
}
