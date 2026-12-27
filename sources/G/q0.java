package G;

import F.C0058f;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.X0;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {
    public static final X0 a = new X0(C0097x.f1315q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J.B f1222b = new J.B(C0097x.p, J.Z.f1892m);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r0 f1223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r0 f1224d;

    static {
        long j2 = C0316s.f4449g;
        f1223c = new r0(true, Float.NaN, j2);
        f1224d = new r0(false, Float.NaN, j2);
    }

    public static final p033m.P a(float f2, J.r rVar, int i2, int i3) {
        r0 r0Var;
        p033m.P p;
        boolean z2 = true;
        boolean z3 = (i3 & 1) != 0;
        if ((i3 & 2) != 0) {
            f2 = Float.NaN;
        }
        long j2 = C0316s.f4449g;
        rVar.U(-1280632857);
        if (((Boolean) rVar.l(a)).booleanValue()) {
            p030l.n0 n0Var = F.w.a;
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(new C0316s(j2), rVar);
            boolean z4 = (((i2 & 14) ^ 6) > 4 && rVar.h(z3)) || (i2 & 6) == 4;
            if ((((i2 & 112) ^ 48) <= 32 || !rVar.d(f2)) && (i2 & 48) != 32) {
                z2 = false;
            }
            boolean z5 = z4 | z2;
            Object objK = rVar.K();
            if (z5 || objK == C0132m.a) {
                objK = new C0058f(z3, f2, interfaceC0119f0P);
                rVar.e0(objK);
            }
            p = (C0058f) objK;
        } else {
            if (O0.e.a(f2, Float.NaN) && C0316s.c(j2, j2)) {
                r0Var = z3 ? f1223c : f1224d;
            } else {
                r0Var = new r0(z3, f2, j2);
            }
            p = r0Var;
        }
        rVar.r(false);
        return p;
    }
}
