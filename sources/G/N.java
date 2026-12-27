package G;

import J.C0114d;
import J.C0132m;
import J.C0148u0;
import J.C0152w0;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {
    static {
        new J.X(C0097x.f1314o);
    }

    public static final void a(C0096w c0096w, t0 t0Var, M0 m2, R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(-2127166334);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(c0096w) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(t0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(m2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(aVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            rVar.R();
            if ((i2 & 1) != 0 && !rVar.z()) {
                rVar.P();
            }
            rVar.s();
            p033m.P pA = q0.a(0.0f, rVar, 0, 7);
            long j2 = c0096w.a;
            boolean zF = rVar.f(j2);
            Object objK = rVar.K();
            if (zF || objK == C0132m.a) {
                objK = new C.h0(j2, C0316s.b(0.4f, j2));
                rVar.e0(objK);
            }
            C0114d.b(new C0148u0[]{AbstractC0098y.a.a(c0096w), androidx.compose.foundation.d.a.a(pA), F.B.a.a(C0099z.a), u0.a.a(t0Var), C.i0.a.a((C.h0) objK), N0.a.a(m2)}, R.f.b(-1066563262, new C0081k(m2, 2, aVar), rVar), rVar, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0083l(c0096w, t0Var, m2, aVar, i2, 1);
        }
    }
}
