package G;

import J.X0;
import M1.C0183q;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {
    public static final X0 a = new X0(C0097x.f1316r);

    public static final p006c0.N a(int i2, J.r rVar) {
        t0 t0Var = (t0) rVar.l(a);
        switch (AbstractC0382j.c(i2)) {
            case 0:
                return t0Var.f1248e;
            case 1:
                return b(t0Var.f1248e);
            case 2:
                return t0Var.a;
            case 3:
                return b(t0Var.a);
            case 4:
                return p063x.e.a;
            case 5:
                return t0Var.f1247d;
            case 6:
                p063x.d dVar = t0Var.f1247d;
                float f2 = (float) 0.0d;
                return p063x.d.a(dVar, new p063x.b(f2), null, new p063x.b(f2), 6);
            case 7:
                return b(t0Var.f1247d);
            case 8:
                return t0Var.f1246c;
            case 9:
                return p006c0.I.a;
            case 10:
                return t0Var.f1245b;
            default:
                throw new C0183q();
        }
    }

    public static final p063x.d b(p063x.d dVar) {
        float f2 = (float) 0.0d;
        return p063x.d.a(dVar, null, new p063x.b(f2), new p063x.b(f2), 3);
    }
}
