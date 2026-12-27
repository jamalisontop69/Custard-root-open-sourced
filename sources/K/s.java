package K;

import C.C0026o;
import J.C0112c;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.J0;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f2096c = new s(0, 3, 1);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        J0 j2 = (J0) c0026o.d(1);
        C0112c c0112c = (C0112c) c0026o.d(0);
        C0161c c0161c = (C0161c) c0026o.d(2);
        L0 l0D = j2.d();
        try {
            if (!c0161c.f2076j.V()) {
                C0114d.w("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0161c.f2075i.U(interfaceC0116e, l0D, c0149v);
            l0D.e(true);
            l2.d();
            c0112c.getClass();
            l2.v(j2, j2.a(c0112c));
            l2.j();
        } catch (Throwable th) {
            l0D.e(false);
            throw th;
        }
    }

    @Override // K.G
    public final String c(int i2) {
        if (H1.a.q(i2, 0)) {
            return "anchor";
        }
        if (H1.a.q(i2, 1)) {
            return "from";
        }
        return H1.a.q(i2, 2) ? "fixups" : super.c(i2);
    }
}
