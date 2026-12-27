package G;

import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.InterfaceC0315q;
import p030l.C0376d;
import p030l.C0384l;
import p030l.C0387o;
import p039o.X0;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f915l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J0(float f2, Object obj, Object obj2, int i2) {
        super(1);
        this.f912i = i2;
        this.f913j = f2;
        this.f914k = obj;
        this.f915l = obj2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        long jRound;
        switch (this.f912i) {
            case 0:
                p046r0.O o2 = (p046r0.O) obj;
                C0376d c0376d = ((L0) this.f915l).f927x;
                p046r0.O.f(o2, (p046r0.P) this.f914k, (int) (c0376d != null ? ((Number) c0376d.d()).floatValue() : this.f913j), 0);
                return p050s1.m.a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                X0 x2 = (X0) this.f914k;
                if (x2.f5936b == Long.MIN_VALUE) {
                    x2.f5936b = jLongValue;
                }
                float f2 = x2.f5939e;
                C0387o c0387o = new C0387o(f2);
                float f3 = this.f913j;
                C0387o c0387o2 = X0.f5935f;
                if (f3 == 0.0f) {
                    jRound = x2.a.b(new C0387o(f2), c0387o2, x2.f5937c);
                } else {
                    double d2 = (jLongValue - x2.f5936b) / f3;
                    if (Double.isNaN(d2)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    jRound = Math.round(d2);
                }
                long j2 = jRound;
                float f4 = ((C0387o) x2.a.h(j2, c0387o, c0387o2, x2.f5937c)).a;
                x2.f5937c = (C0387o) x2.a.i(j2, c0387o, c0387o2, x2.f5937c);
                x2.f5936b = jLongValue;
                float f5 = x2.f5939e - f4;
                x2.f5939e = f4;
                ((E1.c) this.f915l).k(Float.valueOf(f5));
                return p050s1.m.a;
            case 2:
                C0384l c0384l = (C0384l) obj;
                float f6 = this.f913j;
                float fP = 0.0f;
                if (f6 > 0.0f) {
                    fP = K1.j.q(((Number) c0384l.f5272e.getValue()).floatValue(), f6);
                } else if (f6 < 0.0f) {
                    fP = K1.j.p(((Number) c0384l.f5272e.getValue()).floatValue(), f6);
                }
                F1.r rVar = (F1.r) this.f914k;
                float f7 = fP - rVar.f802h;
                if (f7 != ((p039o.U) this.f915l).a(f7) || fP != ((Number) c0384l.f5272e.getValue()).floatValue()) {
                    c0384l.a();
                }
                rVar.f802h += f7;
                return p050s1.m.a;
            default:
                p052t0.F f8 = (p052t0.F) obj;
                f8.a();
                float f9 = this.f913j;
                C0304f c0304f = (C0304f) this.f914k;
                C0310l c0310l = (C0310l) this.f915l;
                I0.n nVar = f8.f6678h.f4586i;
                long jH = nVar.h();
                nVar.d().k();
                try {
                    A.F f10 = (A.F) nVar.a;
                    f10.E(f9, 0.0f);
                    InterfaceC0315q interfaceC0315qD = ((I0.n) f10.f23i).d();
                    interfaceC0315qD.q(p003b0.c.d(0L), p003b0.c.e(0L));
                    interfaceC0315qD.r();
                    interfaceC0315qD.q(-p003b0.c.d(0L), -p003b0.c.e(0L));
                    f8.y(c0304f, 0L, 1.0f, p010e0.g.a, c0310l, 3);
                    return p050s1.m.a;
                } finally {
                    nVar.d().c();
                    nVar.p(jH);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(X0 x2, float f2, E1.c cVar) {
        super(1);
        this.f912i = 1;
        this.f914k = x2;
        this.f913j = f2;
        this.f915l = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(p046r0.P p, L0 l2, float f2) {
        super(1);
        this.f912i = 0;
        this.f914k = p;
        this.f915l = l2;
        this.f913j = f2;
    }
}
