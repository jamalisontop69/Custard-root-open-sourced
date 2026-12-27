package p046r0;

import E1.c;
import K1.j;
import O0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6276j = j.d(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6277k = S.a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6278l = 0;

    public Object N() {
        return null;
    }

    public final int X() {
        return (int) (this.f6276j >> 32);
    }

    public final void a0() {
        this.f6274h = j.t((int) (this.f6276j >> 32), a.j(this.f6277k), a.h(this.f6277k));
        int iT = j.t((int) (this.f6276j & 4294967295L), a.i(this.f6277k), a.g(this.f6277k));
        this.f6275i = iT;
        int i2 = this.f6274h;
        long j2 = this.f6276j;
        this.f6278l = H1.a.b((i2 - ((int) (j2 >> 32))) / 2, (iT - ((int) (j2 & 4294967295L))) / 2);
    }

    public abstract void c0(long j2, float f2, c cVar);

    public final void e0(long j2) {
        if (O0.j.a(this.f6276j, j2)) {
            return;
        }
        this.f6276j = j2;
        a0();
    }

    public final void g0(long j2) {
        if (a.b(this.f6277k, j2)) {
            return;
        }
        this.f6277k = j2;
        a0();
    }
}
