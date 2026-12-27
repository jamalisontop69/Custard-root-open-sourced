package G;

import F.C0054b;
import F.C0056d;
import F.C0060h;
import p052t0.AbstractC0534f;

/* JADX INFO: loaded from: classes.dex */
public final class C extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f855j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(D d2, int i2) {
        super(0);
        this.f854i = i2;
        this.f855j = d2;
    }

    @Override // E1.a
    public final Object b() {
        C0060h c0060h;
        int i2 = 0;
        D d2 = this.f855j;
        switch (this.f854i) {
            case 0:
                o0 o0Var = (o0) AbstractC0534f.i(d2, q0.f1222b);
                return (o0Var == null || (c0060h = o0Var.f1215b) == null) ? p0.a : c0060h;
            default:
                if (((o0) AbstractC0534f.i(d2, q0.f1222b)) == null) {
                    F.y yVar = d2.f856A;
                    if (yVar != null) {
                        d2.J0(yVar);
                    }
                } else if (d2.f856A == null) {
                    B b2 = new B(d2, 0);
                    C c2 = new C(d2, i2);
                    p030l.n0 n0Var = F.w.a;
                    boolean z2 = F.C.a;
                    p044q.j jVar = d2.f857w;
                    boolean z3 = d2.f858x;
                    float f2 = d2.f859y;
                    F.y c0056d = z2 ? new C0056d(jVar, z3, f2, b2, c2) : new C0054b(jVar, z3, f2, b2, c2);
                    d2.I0(c0056d);
                    d2.f856A = c0056d;
                }
                return p050s1.m.a;
        }
    }
}
