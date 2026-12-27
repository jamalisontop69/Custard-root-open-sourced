package p030l;

import p001a1.b;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements r0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f5343j;

    public w0(int i2, int i3, A a) {
        this.f5341h = i2;
        this.f5342i = i3;
        this.f5343j = new b(new F(i2, i3, a));
    }

    @Override // p030l.q0
    public final AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return this.f5343j.h(j2, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p030l.q0
    public final AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return this.f5343j.i(j2, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p030l.r0
    public final int l() {
        return this.f5342i;
    }

    @Override // p030l.r0
    public final int o() {
        return this.f5341h;
    }
}
