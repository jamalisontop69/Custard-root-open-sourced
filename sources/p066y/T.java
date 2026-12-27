package p066y;

import A.z;
import C0.AbstractC0044h;
import C0.C0043g;
import C0.J;
import C0.K;
import E1.c;
import I0.F;
import I0.j;
import J.C0114d;
import J.C0135n0;
import J.C0152w0;
import J.Z;
import O0.b;
import O0.e;
import p000a0.h;
import p006c0.C0305g;
import p006c0.C0316s;
import p006c0.I;
import p046r0.r;
import p053t1.t;
import p055u0.I0;

/* JADX INFO: loaded from: classes.dex */
public final class T {
    public a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0152w0 f7551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0 f7552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f7553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F f7554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f7555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0135n0 f7556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f7557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0135n0 f7558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0043g f7559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f7560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0135n0 f7561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0135n0 f7562m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0135n0 f7563n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0135n0 f7564o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0135n0 f7565q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P f7566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f7567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0647s f7568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0647s f7569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0305g f7570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0135n0 f7572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0135n0 f7573y;

    public T(a0 a0Var, C0152w0 c0152w0, I0 i2) {
        this.a = a0Var;
        this.f7551b = c0152w0;
        this.f7552c = i2;
        z zVar = new z(5);
        C0043g c0043g = AbstractC0044h.a;
        long j2 = J.f523b;
        I0.z zVar2 = new I0.z(c0043g, j2, (J) null);
        zVar.f88i = zVar2;
        zVar.f89j = new j(c0043g, zVar2.f1717b);
        this.f7553d = zVar;
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f7555f = C0114d.M(bool, z2);
        this.f7556g = C0114d.M(new e(0), z2);
        this.f7558i = C0114d.M(null, z2);
        this.f7560k = C0114d.M(H.f7523h, z2);
        this.f7561l = C0114d.M(bool, z2);
        this.f7562m = C0114d.M(bool, z2);
        this.f7563n = C0114d.M(bool, z2);
        this.f7564o = C0114d.M(bool, z2);
        this.p = true;
        this.f7565q = C0114d.M(Boolean.TRUE, z2);
        this.f7566r = new P(i2);
        this.f7567s = C0634e.f7635m;
        this.f7568t = new C0647s(this, 5);
        this.f7569u = new C0647s(this, 4);
        this.f7570v = I.g();
        this.f7571w = C0316s.f4449g;
        this.f7572x = C0114d.M(new J(j2), z2);
        this.f7573y = C0114d.M(new J(j2), z2);
    }

    public final H a() {
        return (H) this.f7560k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f7555f.getValue()).booleanValue();
    }

    public final r c() {
        r rVar = this.f7557h;
        if (rVar == null || !rVar.M()) {
            return null;
        }
        return rVar;
    }

    public final r0 d() {
        return (r0) this.f7558i.getValue();
    }

    public final boolean e() {
        return (J.b(((J) this.f7572x.getValue()).a) && J.b(((J) this.f7573y.getValue()).a)) ? false : true;
    }

    public final void f(long j2) {
        this.f7573y.setValue(new J(j2));
    }

    public final void g(long j2) {
        this.f7572x.setValue(new J(j2));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    public final void h(C0043g c0043g, C0043g c0043g2, K k2, boolean z2, b bVar, H0.e eVar, c cVar, Q q2, h hVar, long j2) {
        this.f7567s = cVar;
        this.f7571w = j2;
        P p = this.f7566r;
        p.f7537b = q2;
        p.f7538c = hVar;
        this.f7559j = c0043g;
        a0 a0Var = this.a;
        t tVar = t.f6911h;
        if (F1.j.a(a0Var.a, c0043g2) && F1.j.a(a0Var.f7614b, k2)) {
            if (a0Var.f7617e == z2 && p031l0.c.t(a0Var.f7618f, 1) && a0Var.f7615c == Integer.MAX_VALUE && a0Var.f7616d == 1) {
                if (F1.j.a(a0Var.f7619g, bVar) && F1.j.a(a0Var.f7621i, tVar)) {
                    if (a0Var.f7620h != eVar) {
                    }
                    if (this.a != a0Var) {
                        this.p = true;
                    }
                    this.a = a0Var;
                }
                a0Var = new a0(c0043g2, k2, Integer.MAX_VALUE, 1, z2, 1, bVar, eVar, tVar);
                if (this.a != a0Var) {
                    this.p = true;
                }
                this.a = a0Var;
            }
            a0Var = new a0(c0043g2, k2, Integer.MAX_VALUE, 1, z2, 1, bVar, eVar, tVar);
            if (this.a != a0Var) {
                this.p = true;
            }
            this.a = a0Var;
        }
        a0Var = new a0(c0043g2, k2, Integer.MAX_VALUE, 1, z2, 1, bVar, eVar, tVar);
        if (this.a != a0Var) {
            this.p = true;
        }
        this.a = a0Var;
    }
}
