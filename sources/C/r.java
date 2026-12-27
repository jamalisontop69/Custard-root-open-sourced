package C;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p008d0.i, p030l.A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f415b = 0;
    public final /* synthetic */ int a;

    public /* synthetic */ r(int i2) {
        this.a = i2;
    }

    @Override // p008d0.i
    public double a(double d2) {
        double d3;
        switch (this.a) {
            case 7:
                double dPow = d2 < 0.0d ? -d2 : d2;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d3 = 0.9478672985781991d;
                } else {
                    d3 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d3, d2);
            case 8:
                double d4 = d2 < 0.0d ? -d2 : d2;
                return Math.copySign(d4 >= 0.04045d ? Math.pow((0.9478672985781991d * d4) + 0.05213270142180095d, 2.4d) : d4 * 0.07739938080495357d, d2);
            default:
                return d2;
        }
    }

    @Override // p030l.A
    public float b(float f2) {
        return f2;
    }

    public C0028q c(T t2) {
        C0027p c0027pK;
        C0027p c0027p;
        switch (this.a) {
            case 0:
                C0026o c0026o = (C0026o) t2.f312d;
                return new C0028q(c0026o.a(c0026o.f407b), c0026o.a(c0026o.f408c), t2.f() == 1);
            case 1:
                return H1.a.e(t2, C0029s.f417c);
            case 2:
                return H1.a.e(t2, C0029s.f416b);
            default:
                C0028q c0028q = (C0028q) t2.f311c;
                if (c0028q == null) {
                    return H1.a.e(t2, C0029s.f417c);
                }
                C0026o c0026o2 = (C0026o) t2.f312d;
                boolean z2 = t2.f310b;
                C0027p c0027p2 = c0028q.f413b;
                C0027p c0027p3 = c0028q.a;
                if (z2) {
                    c0027pK = H1.a.k(t2, c0026o2, c0027p3);
                    c0027p = c0027p2;
                    c0027p2 = c0027p3;
                    c0027p3 = c0027pK;
                } else {
                    c0027pK = H1.a.k(t2, c0026o2, c0027p2);
                    c0027p = c0027pK;
                }
                if (F1.j.a(c0027pK, c0027p2)) {
                    return c0028q;
                }
                boolean z3 = true;
                if (t2.f() != 1 && (t2.f() != 3 || c0027p3.f411b <= c0027p.f411b)) {
                    z3 = false;
                }
                C0028q c0028q2 = new C0028q(c0027p3, c0027p, z3);
                C0026o c0026o3 = (C0026o) t2.f312d;
                C0027p c0027p4 = c0028q2.a;
                long j2 = c0027p4.f412c;
                C0027p c0027p5 = c0028q2.f413b;
                if (j2 != c0027p5.f412c) {
                    boolean z4 = c0028q2.f414c;
                    if ((z4 ? c0027p4 : c0027p5).f411b != 0) {
                        return c0028q2;
                    }
                    if (z4) {
                        c0027p4 = c0027p5;
                    }
                    if (((C0.H) c0026o3.f410e).a.a.a.length() != c0027p4.f411b) {
                        return c0028q2;
                    }
                } else if (c0027p4.f411b != c0027p5.f411b) {
                    return c0028q2;
                }
                String str = ((C0.H) c0026o3.f410e).a.a.a;
                C0028q c0028q3 = (C0028q) t2.f311c;
                if (c0028q3 == null || str.length() == 0) {
                    return c0028q2;
                }
                String str2 = ((C0.H) c0026o3.f410e).a.a.a;
                int length = str2.length();
                boolean z5 = t2.f310b;
                int i2 = c0026o3.f407b;
                if (i2 == 0) {
                    int iM = p066y.O.m(str2, 0);
                    return z5 ? C0028q.a(c0028q2, H1.a.m(c0028q2.a, c0026o3, iM), null, true, 2) : C0028q.a(c0028q2, null, H1.a.m(c0028q2.f413b, c0026o3, iM), false, 1);
                }
                if (i2 == length) {
                    int iP = p066y.O.p(str2, length);
                    return z5 ? C0028q.a(c0028q2, H1.a.m(c0028q2.a, c0026o3, iP), null, false, 2) : C0028q.a(c0028q2, null, H1.a.m(c0028q2.f413b, c0026o3, iP), true, 1);
                }
                boolean z6 = c0028q3.f414c;
                int iP2 = z5 ^ z6 ? p066y.O.p(str2, i2) : p066y.O.m(str2, i2);
                return z5 ? C0028q.a(c0028q2, H1.a.m(c0028q2.a, c0026o3, iP2), null, z6, 2) : C0028q.a(c0028q2, null, H1.a.m(c0028q2.f413b, c0026o3, iP2), z6, 1);
        }
    }

    public boolean d(p003b0.d dVar, p003b0.d dVar2) {
        switch (this.a) {
            case 4:
                return dVar.g(dVar2);
            default:
                return dVar2.a(dVar.b());
        }
    }
}
