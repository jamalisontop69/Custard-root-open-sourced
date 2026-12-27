package p027k;

import A.I;
import J.C0132m;
import J.W0;
import J.r;
import p006c0.C0316s;
import p008d0.c;
import p030l.AbstractC0377e;
import p030l.AbstractC0380h;
import p030l.InterfaceC0385m;
import p030l.U;
import p030l.n0;
import p030l.o0;
import p030l.p0;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {
    public static final U a = AbstractC0377e.l(0.0f, null, 7);

    public static final W0 a(long j2, n0 n0Var, String str, r rVar, int i2, int i3) {
        InterfaceC0385m interfaceC0385m = n0Var;
        if ((i3 & 2) != 0) {
            interfaceC0385m = a;
        }
        InterfaceC0385m interfaceC0385m2 = interfaceC0385m;
        if ((i3 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zG = rVar.g(C0316s.f(j2));
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            c cVarF = C0316s.f(j2);
            C0357c c0357c = C0357c.f5029k;
            I i4 = new I(cVarF, 17);
            o0 o0Var = p0.a;
            o0 o0Var2 = new o0(c0357c, i4);
            rVar.e0(o0Var2);
            objK = o0Var2;
        }
        return AbstractC0380h.a(new C0316s(j2), (o0) objK, interfaceC0385m2, str2, null, rVar, ((i2 << 3) & 896) | ((i2 << 6) & 57344));
    }
}
