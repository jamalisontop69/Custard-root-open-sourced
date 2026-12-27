package p045r;

import F1.j;
import J.C0132m;
import J.r;
import V.b;
import V.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {
    public static final O a = new O(AbstractC0488k.a, b.f3029q);

    public static final O a(InterfaceC0483f interfaceC0483f, f fVar, r rVar, int i2) {
        if (j.a(interfaceC0483f, AbstractC0488k.a) && j.a(fVar, b.f3029q)) {
            rVar.U(-849081669);
            rVar.r(false);
            return a;
        }
        rVar.U(-849030798);
        boolean z2 = true;
        boolean z3 = (((i2 & 14) ^ 6) > 4 && rVar.g(interfaceC0483f)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !rVar.g(fVar)) && (i2 & 48) != 32) {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        Object objK = rVar.K();
        if (z4 || objK == C0132m.a) {
            objK = new O(interfaceC0483f, fVar);
            rVar.e0(objK);
        }
        O o2 = (O) objK;
        rVar.r(false);
        return o2;
    }
}
