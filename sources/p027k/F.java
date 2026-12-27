package p027k;

import E1.c;
import F1.k;
import O0.h;
import p030l.C;
import p030l.U;
import p030l.f0;

/* JADX INFO: loaded from: classes.dex */
public final class F extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f5004j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(G g2, int i2) {
        super(1);
        this.f5003i = i2;
        this.f5004j = g2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        C c2;
        C c3;
        switch (this.f5003i) {
            case 0:
                G g2 = this.f5004j;
                if (g2.D != null) {
                    g2.I0();
                }
                return new h(0L);
            case 1:
                f0 f0Var = (f0) obj;
                x xVar = x.f5088h;
                x xVar2 = x.f5089i;
                boolean zB = f0Var.b(xVar, xVar2);
                U u2 = null;
                G g3 = this.f5004j;
                if (zB) {
                    g3.f5013y.a.getClass();
                } else if (f0Var.b(xVar2, x.f5090j)) {
                    g3.f5014z.a.getClass();
                } else {
                    u2 = C.f4994d;
                }
                return u2 == null ? C.f4994d : u2;
            default:
                f0 f0Var2 = (f0) obj;
                x xVar3 = x.f5088h;
                x xVar4 = x.f5089i;
                boolean zB2 = f0Var2.b(xVar3, xVar4);
                G g4 = this.f5004j;
                if (zB2) {
                    P p = g4.f5013y.a.f5024b;
                    return (p == null || (c3 = p.f5023b) == null) ? C.f4993c : c3;
                }
                if (!f0Var2.b(xVar4, x.f5090j)) {
                    return C.f4993c;
                }
                P p2 = g4.f5014z.a.f5024b;
                return (p2 == null || (c2 = p2.f5023b) == null) ? C.f4993c : c2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(G g2, long j2) {
        super(1);
        this.f5003i = 0;
        this.f5004j = g2;
    }
}
