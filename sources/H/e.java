package H;

import J.C0131l0;
import J.InterfaceC0119f0;
import J.O0;
import p030l.k0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1364i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f1365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1366k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(float f2, InterfaceC0119f0 interfaceC0119f0) {
        super(1);
        this.f1365j = f2;
        this.f1366k = interfaceC0119f0;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f1364i) {
            case 0:
                long j2 = ((p003b0.f) obj).a;
                float fD = p003b0.f.d(j2);
                float f2 = this.f1365j;
                float f3 = fD * f2;
                float fB = p003b0.f.b(j2) * f2;
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) this.f1366k;
                if (p003b0.f.d(((p003b0.f) interfaceC0119f0.getValue()).a) != f3 || p003b0.f.b(((p003b0.f) interfaceC0119f0.getValue()).a) != fB) {
                    interfaceC0119f0.setValue(new p003b0.f(S1.b.y(f3, fB)));
                }
                return p050s1.m.a;
            default:
                long jLongValue = ((Number) obj).longValue();
                k0 k0Var = (k0) this.f1366k;
                if (!k0Var.g()) {
                    C0131l0 c0131l0 = k0Var.f5264g;
                    if (((O0) T.n.t(c0131l0.f1923i, c0131l0)).f1856c == Long.MIN_VALUE) {
                        c0131l0.g(jLongValue);
                        k0Var.a.a.setValue(Boolean.TRUE);
                    }
                    long jRound = jLongValue - ((O0) T.n.t(c0131l0.f1923i, c0131l0)).f1856c;
                    float f4 = this.f1365j;
                    if (f4 != 0.0f) {
                        double d2 = jRound / ((double) f4);
                        if (Double.isNaN(d2)) {
                            throw new IllegalArgumentException("Cannot round NaN value.");
                        }
                        jRound = Math.round(d2);
                    }
                    if (k0Var.f5259b == null) {
                        k0Var.f5263f.g(jRound);
                    }
                    k0Var.h(jRound, f4 == 0.0f);
                }
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k0 k0Var, float f2) {
        super(1);
        this.f1366k = k0Var;
        this.f1365j = f2;
    }
}
