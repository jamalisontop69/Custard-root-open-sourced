package H;

import C0.K;
import C0.w;
import C0.y;
import G.A;
import G.G0;
import J.B;
import J.C0114d;
import J.C0148u0;
import J.C0152w0;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final y a = new y(null, new w());

    public static final void a(long j2, K k2, E1.e eVar, J.r rVar, int i2) {
        int i3;
        rVar.W(-716124955);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(k2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(eVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            B b2 = G0.a;
            C0114d.b(new C0148u0[]{A.a.a(new C0316s(j2)), b2.a(((K) rVar.l(b2)).d(k2))}, eVar, rVar, ((i3 >> 3) & 112) | 8);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new d(j2, k2, eVar, i2, 0);
        }
    }
}
