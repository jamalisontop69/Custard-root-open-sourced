package p030l;

import A.I;
import C.C0034x;
import E1.c;
import J.C0114d;
import J.C0132m;
import J.Z;
import J.r;
import S1.b;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static final /* synthetic */ int a = 0;

    static {
        b.J(l0.f5277i);
    }

    public static final e0 a(k0 k0Var, o0 o0Var, String str, r rVar, int i2, int i3) {
        d0 d0Var;
        if ((i3 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i4 = (i2 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i4 > 4 && rVar.g(k0Var)) || (i2 & 6) == 4;
        Object objK = rVar.K();
        Object obj = C0132m.a;
        if (z3 || objK == obj) {
            objK = new e0(k0Var, o0Var, str);
            rVar.e0(objK);
        }
        e0 e0Var = (e0) objK;
        if ((i4 <= 4 || !rVar.g(k0Var)) && (i2 & 6) != 4) {
            z2 = false;
        }
        boolean zI = rVar.i(e0Var) | z2;
        Object objK2 = rVar.K();
        if (zI || objK2 == obj) {
            objK2 = new C0034x(k0Var, 23, e0Var);
            rVar.e0(objK2);
        }
        C0114d.c(e0Var, (c) objK2, rVar);
        if (k0Var.g() && (d0Var = (d0) e0Var.f5229b.getValue()) != null) {
            c cVar = d0Var.f5220j;
            k0 k0Var2 = e0Var.f5230c;
            d0Var.f5218h.f(cVar.k(k0Var2.f().a()), d0Var.f5220j.k(k0Var2.f().c()), (C) d0Var.f5219i.k(k0Var2.f()));
        }
        return e0Var;
    }

    public static final h0 b(k0 k0Var, Object obj, Object obj2, C c2, o0 o0Var, r rVar) {
        boolean zG = rVar.g(k0Var);
        Object objK = rVar.K();
        Object obj3 = C0132m.a;
        if (zG || objK == obj3) {
            AbstractC0390s abstractC0390s = (AbstractC0390s) o0Var.a.k(obj2);
            abstractC0390s.d();
            objK = new h0(k0Var, obj, abstractC0390s, o0Var);
            rVar.e0(objK);
        }
        h0 h0Var = (h0) objK;
        if (k0Var.g()) {
            h0Var.f(obj, obj2, c2);
        } else {
            h0Var.g(obj2, c2);
        }
        boolean zG2 = rVar.g(k0Var) | rVar.g(h0Var);
        Object objK2 = rVar.K();
        if (zG2 || objK2 == obj3) {
            objK2 = new C0034x(k0Var, 24, h0Var);
            rVar.e0(objK2);
        }
        C0114d.c(h0Var, (c) objK2, rVar);
        return h0Var;
    }

    public static final k0 c(Serializable serializable, String str, r rVar, int i2) {
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (objK == z2) {
            objK = new k0(new N(serializable), null, str);
            rVar.e0(objK);
        }
        k0 k0Var = (k0) objK;
        k0Var.a(serializable, rVar, (i2 & 8) | 48 | (i2 & 14));
        Object objK2 = rVar.K();
        if (objK2 == z2) {
            objK2 = new I(k0Var, 18);
            rVar.e0(objK2);
        }
        C0114d.c(k0Var, (c) objK2, rVar);
        return k0Var;
    }
}
