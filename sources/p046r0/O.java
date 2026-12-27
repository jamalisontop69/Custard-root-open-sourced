package p046r0;

import E1.c;
import H1.a;
import O0.h;
import O0.k;
import p052t0.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {
    public boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(O o2, P p) {
        o2.getClass();
        if (p instanceof S) {
            ((S) p).h(o2.a);
        }
    }

    public static void d(O o2, P p, int i2, int i3) {
        o2.getClass();
        long jB = a.b(i2, i3);
        a(o2, p);
        p.c0(h.c(jB, p.f6278l), 0.0f, null);
    }

    public static void e(O o2, P p, long j2) {
        o2.getClass();
        a(o2, p);
        p.c0(h.c(j2, p.f6278l), 0.0f, null);
    }

    public static void f(O o2, P p, int i2, int i3) {
        long jB = a.b(i2, i3);
        if (o2.b() == k.f2388h || o2.c() == 0) {
            a(o2, p);
            p.c0(h.c(jB, p.f6278l), 0.0f, null);
        } else {
            long jB2 = a.b((o2.c() - p.f6274h) - ((int) (jB >> 32)), (int) (jB & 4294967295L));
            a(o2, p);
            p.c0(h.c(jB2, p.f6278l), 0.0f, null);
        }
    }

    public static void g(O o2, P p, int i2, int i3) {
        int i4 = S.f6282b;
        Q q2 = Q.f6279j;
        long jB = a.b(i2, i3);
        if (o2.b() == k.f2388h || o2.c() == 0) {
            a(o2, p);
            p.c0(h.c(jB, p.f6278l), 0.0f, q2);
        } else {
            long jB2 = a.b((o2.c() - p.f6274h) - ((int) (jB >> 32)), (int) (jB & 4294967295L));
            a(o2, p);
            p.c0(h.c(jB2, p.f6278l), 0.0f, q2);
        }
    }

    public static void h(O o2, P p, long j2) {
        int i2 = S.f6282b;
        Q q2 = Q.f6279j;
        if (o2.b() == k.f2388h || o2.c() == 0) {
            a(o2, p);
            p.c0(h.c(j2, p.f6278l), 0.0f, q2);
        } else {
            long jB = a.b((o2.c() - p.f6274h) - ((int) (j2 >> 32)), (int) (j2 & 4294967295L));
            a(o2, p);
            p.c0(h.c(jB, p.f6278l), 0.0f, q2);
        }
    }

    public static void i(O o2, P p, c cVar) {
        o2.getClass();
        long jB = a.b(0, 0);
        a(o2, p);
        p.c0(h.c(jB, p.f6278l), 0.0f, cVar);
    }

    public static void j(O o2, P p, long j2) {
        int i2 = S.f6282b;
        Q q2 = Q.f6279j;
        o2.getClass();
        a(o2, p);
        p.c0(h.c(j2, p.f6278l), 0.0f, q2);
    }

    public abstract k b();

    public abstract int c();
}
