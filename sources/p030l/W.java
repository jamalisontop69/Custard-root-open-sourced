package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class W implements q0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f5146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5147i;

    public W(q0 q0Var, long j2) {
        this.f5146h = q0Var;
        this.f5147i = j2;
    }

    @Override // p030l.q0
    public final boolean a() {
        return this.f5146h.a();
    }

    @Override // p030l.q0
    public final long b(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return this.f5146h.b(abstractC0390s, abstractC0390s2, abstractC0390s3) + this.f5147i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof W)) {
            return false;
        }
        W w2 = (W) obj;
        return w2.f5147i == this.f5147i && j.a(w2.f5146h, this.f5146h);
    }

    @Override // p030l.q0
    public final AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        long j3 = this.f5147i;
        return j2 < j3 ? abstractC0390s : this.f5146h.h(j2 - j3, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    public final int hashCode() {
        return Long.hashCode(this.f5147i) + (this.f5146h.hashCode() * 31);
    }

    @Override // p030l.q0
    public final AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        long j3 = this.f5147i;
        return j2 < j3 ? abstractC0390s3 : this.f5146h.i(j2 - j3, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }
}
