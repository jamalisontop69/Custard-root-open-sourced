package p045r;

import F1.j;
import J.C0132m;
import J.r;
import V.b;
import V.e;

/* JADX INFO: renamed from: r.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0497u {
    public static final C0499w a = new C0499w(AbstractC0488k.f6210c, b.f3031s);

    public static final C0499w a(InterfaceC0485h interfaceC0485h, e eVar, r rVar, int i2) {
        if (j.a(interfaceC0485h, AbstractC0488k.f6210c) && eVar.equals(b.f3031s)) {
            rVar.U(345962472);
            rVar.r(false);
            return a;
        }
        rVar.U(346016319);
        boolean z2 = true;
        boolean z3 = (((i2 & 14) ^ 6) > 4 && rVar.g(interfaceC0485h)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !rVar.g(eVar)) && (i2 & 48) != 32) {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        Object objK = rVar.K();
        if (z4 || objK == C0132m.a) {
            objK = new C0499w(interfaceC0485h, eVar);
            rVar.e0(objK);
        }
        C0499w c0499w = (C0499w) objK;
        rVar.r(false);
        return c0499w;
    }
}
