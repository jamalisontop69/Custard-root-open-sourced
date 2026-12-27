package p030l;

import K1.j;

/* JADX INFO: loaded from: classes.dex */
public final class F implements D {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f5104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5106e;

    public F(int i2, int i3, A a) {
        this.a = i2;
        this.f5103b = i3;
        this.f5104c = a;
        this.f5105d = ((long) i2) * 1000000;
        this.f5106e = ((long) i3) * 1000000;
    }

    @Override // p030l.D
    public final float b(long j2, float f2, float f3, float f4) {
        float fU = this.a == 0 ? 1.0f : j.u(j2 - this.f5106e, 0L, this.f5105d) / this.f5105d;
        if (fU < 0.0f) {
            fU = 0.0f;
        }
        float fB = this.f5104c.b(fU <= 1.0f ? fU : 1.0f);
        o0 o0Var = p0.a;
        return (f3 * fB) + ((1 - fB) * f2);
    }

    @Override // p030l.D
    public final float c(long j2, float f2, float f3, float f4) {
        long jU = j.u(j2 - this.f5106e, 0L, this.f5105d);
        if (jU < 0) {
            return 0.0f;
        }
        if (jU == 0) {
            return f4;
        }
        return (b(jU, f2, f3, f4) - b(jU - 1000000, f2, f3, f4)) * 1000.0f;
    }

    @Override // p030l.D
    public final long e(float f2, float f3, float f4) {
        return ((long) (this.f5103b + this.a)) * 1000000;
    }
}
