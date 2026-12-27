package H;

import p030l.AbstractC0377e;
import p030l.B;
import p030l.f0;
import p030l.n0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f1414i = new o(3);

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        Object n0Var;
        f0 f0Var = (f0) obj;
        J.r rVar = (J.r) obj2;
        ((Number) obj3).intValue();
        rVar.U(-1154662212);
        c cVar = c.f1355h;
        c cVar2 = c.f1356i;
        if (f0Var.b(cVar, cVar2)) {
            n0Var = AbstractC0377e.m(67, 0, B.f5101b, 2);
        } else {
            n0Var = (f0Var.b(cVar2, cVar) || f0Var.b(c.f1357j, cVar2)) ? new n0(83, 67, B.f5101b) : AbstractC0377e.l(0.0f, null, 7);
        }
        rVar.r(false);
        return n0Var;
    }
}
