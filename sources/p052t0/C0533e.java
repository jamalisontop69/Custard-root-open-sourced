package p052t0;

import E1.c;
import F1.k;
import L.d;
import p006c0.S;
import p050s1.m;
import p055u0.C0618u;

/* JADX INFO: renamed from: t0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0533e extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0533e f6819j = new C0533e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0533e f6820k = new C0533e(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0533e f6821l = new C0533e(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0533e f6822m = new C0533e(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0533e f6823n = new C0533e(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0533e f6824o = new C0533e(1, 5);
    public static final C0533e p = new C0533e(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0533e f6825q = new C0533e(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0533e f6826r = new C0533e(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0533e f6827s = new C0533e(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0533e f6828t = new C0533e(1, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0533e f6829u = new C0533e(1, 11);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6830i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0533e(int i2, int i3) {
        super(i2);
        this.f6830i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6830i) {
            case 0:
                ((C0531c) obj).K0();
                break;
            case 1:
                j0 j0Var = (j0) obj;
                if (j0Var.k()) {
                    j0Var.f6852i.k0(j0Var);
                }
                break;
            case 2:
                e0 e0Var = ((Z) obj).f6801L;
                if (e0Var != null) {
                    e0Var.invalidate();
                }
                break;
            case 3:
                Z z2 = (Z) obj;
                if (z2.k()) {
                    C0548u c0548u = z2.f6797H;
                    if (c0548u == null) {
                        z2.n1(true);
                    } else {
                        C0548u c0548u2 = Z.f6788O;
                        c0548u2.getClass();
                        c0548u2.a = c0548u.a;
                        c0548u2.f6876b = c0548u.f6876b;
                        c0548u2.f6877c = c0548u.f6877c;
                        c0548u2.f6878d = c0548u.f6878d;
                        c0548u2.f6879e = c0548u.f6879e;
                        c0548u2.f6880f = c0548u.f6880f;
                        c0548u2.f6881g = c0548u.f6881g;
                        c0548u2.f6882h = c0548u.f6882h;
                        c0548u2.f6883i = c0548u.f6883i;
                        z2.n1(true);
                        if (c0548u2.a != c0548u.a || c0548u2.f6876b != c0548u.f6876b || c0548u2.f6877c != c0548u.f6877c || c0548u2.f6878d != c0548u.f6878d || c0548u2.f6879e != c0548u.f6879e || c0548u2.f6880f != c0548u.f6880f || c0548u2.f6881g != c0548u.f6881g || c0548u2.f6882h != c0548u.f6882h || !S.a(c0548u2.f6883i, c0548u.f6883i)) {
                            D d2 = z2.f6803s;
                            K k2 = d2.E;
                            if (k2.f6736n > 0) {
                                if (k2.f6735m || k2.f6734l) {
                                    d2.R(false);
                                }
                                k2.f6739r.q0();
                            }
                            f0 f0Var = d2.p;
                            if (f0Var != null) {
                                C0618u c0618u = (C0618u) f0Var;
                                ((d) c0618u.f7360O.f6760e.f88i).b(d2);
                                d2.f6647M = true;
                                c0618u.E(null);
                            }
                        }
                    }
                }
                break;
            case 4:
                c0 c0Var = (c0) obj;
                if (c0Var.k()) {
                    c0Var.f6816h.c0();
                }
                break;
            case 5:
                D d3 = (D) obj;
                if (d3.E()) {
                    d3.R(false);
                }
                break;
            case 6:
                D d4 = (D) obj;
                if (d4.E()) {
                    d4.R(false);
                }
                break;
            case 7:
                D d5 = (D) obj;
                if (d5.E()) {
                    d5.P(false);
                }
                break;
            case 8:
                D d6 = (D) obj;
                if (d6.E()) {
                    d6.P(false);
                }
                break;
            case 9:
                D d7 = (D) obj;
                if (d7.E()) {
                    D.Q(d7, false, 7);
                }
                break;
            case 10:
                D d8 = (D) obj;
                if (d8.E()) {
                    D.S(d8, false, 7);
                }
                break;
            default:
                D d9 = (D) obj;
                if (d9.E()) {
                    d9.C();
                }
                break;
        }
        return m.a;
    }
}
