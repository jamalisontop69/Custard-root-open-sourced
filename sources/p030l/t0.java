package p030l;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements q0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0 f5301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5304k;

    public t0(r0 r0Var, int i2, long j2) {
        this.f5301h = r0Var;
        this.f5302i = i2;
        this.f5303j = ((long) (r0Var.o() + r0Var.l())) * 1000000;
        this.f5304k = j2 * 1000000;
    }

    @Override // p030l.q0
    public final boolean a() {
        return true;
    }

    @Override // p030l.q0
    public final long b(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return Long.MAX_VALUE;
    }

    public final long c(long j2) {
        long j3 = j2 + this.f5304k;
        if (j3 <= 0) {
            return 0L;
        }
        long j4 = this.f5303j;
        long j5 = j3 / j4;
        return (this.f5302i == 1 || j5 % ((long) 2) == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    public final AbstractC0390s e(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        long j3 = this.f5304k;
        long j4 = j2 + j3;
        long j5 = this.f5303j;
        return j4 > j5 ? this.f5301h.i(j5 - j3, abstractC0390s, abstractC0390s3, abstractC0390s2) : abstractC0390s2;
    }

    @Override // p030l.q0
    public final AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return this.f5301h.h(c(j2), abstractC0390s, abstractC0390s2, e(j2, abstractC0390s, abstractC0390s3, abstractC0390s2));
    }

    @Override // p030l.q0
    public final AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return this.f5301h.i(c(j2), abstractC0390s, abstractC0390s2, e(j2, abstractC0390s, abstractC0390s3, abstractC0390s2));
    }
}
