package p027k;

import E1.c;
import H1.a;
import J.C0111b0;
import O0.h;
import O0.j;
import java.util.Map;
import p030l.AbstractC0377e;
import p030l.U;
import p030l.n0;
import p030l.o0;
import p030l.p0;
import p030l.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static final o0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U f4992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U f4993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final U f4994d;

    static {
        C0357c c0357c = C0357c.f5030l;
        C0357c c0357c2 = C0357c.f5031m;
        o0 o0Var = p0.a;
        a = new o0(c0357c, c0357c2);
        f4992b = AbstractC0377e.l(400.0f, null, 5);
        Map map = x0.a;
        f4993c = AbstractC0377e.l(400.0f, new h(a.b(1, 1)), 1);
        f4994d = AbstractC0377e.l(400.0f, new j(K1.j.d(1, 1)), 1);
    }

    public static H a(n0 n0Var) {
        return new H(new S(new J(0.0f, n0Var), null, null, false, null, 62));
    }

    public static I b(n0 n0Var) {
        return new I(new S(new J(0.0f, n0Var), null, null, false, null, 62));
    }

    public static final H c(c cVar, n0 n0Var) {
        return new H(new S(null, new P(new C0111b0(4, cVar), n0Var), null, false, null, 61));
    }

    public static final I d(c cVar, n0 n0Var) {
        return new I(new S(null, new P(new C0111b0(5, cVar), n0Var), null, false, null, 61));
    }
}
