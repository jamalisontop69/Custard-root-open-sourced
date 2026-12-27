package p006c0;

import F1.j;
import O0.b;
import O0.k;

/* JADX INFO: loaded from: classes.dex */
public final class K implements b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public k f4390A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public F f4391B;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4398n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4399o;
    public long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4402s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4403t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4404u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N f4405v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4406w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4407x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4408y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f4409z;

    @Override // O0.b
    public final float E() {
        return this.f4409z.E();
    }

    public final void a(float f2) {
        if (this.f4395k == f2) {
            return;
        }
        this.f4392h |= 4;
        this.f4395k = f2;
    }

    public final void b(long j2) {
        if (C0316s.c(this.f4399o, j2)) {
            return;
        }
        this.f4392h |= 64;
        this.f4399o = j2;
    }

    public final void d(boolean z2) {
        if (this.f4406w != z2) {
            this.f4392h |= 16384;
            this.f4406w = z2;
        }
    }

    public final void e(float f2) {
        if (this.f4393i == f2) {
            return;
        }
        this.f4392h |= 1;
        this.f4393i = f2;
    }

    public final void f(float f2) {
        if (this.f4394j == f2) {
            return;
        }
        this.f4392h |= 2;
        this.f4394j = f2;
    }

    @Override // O0.b
    public final float g() {
        return this.f4409z.g();
    }

    public final void h(float f2) {
        if (this.f4398n == f2) {
            return;
        }
        this.f4392h |= 32;
        this.f4398n = f2;
    }

    public final void i(N n2) {
        if (j.a(this.f4405v, n2)) {
            return;
        }
        this.f4392h |= 8192;
        this.f4405v = n2;
    }

    public final void k(long j2) {
        if (C0316s.c(this.p, j2)) {
            return;
        }
        this.f4392h |= 128;
        this.p = j2;
    }

    public final void m(long j2) {
        if (S.a(this.f4404u, j2)) {
            return;
        }
        this.f4392h |= 4096;
        this.f4404u = j2;
    }
}
