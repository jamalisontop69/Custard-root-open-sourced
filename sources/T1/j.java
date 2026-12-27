package T1;

import p030l.AbstractC0390s;
import p030l.r0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements r0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2983h;

    @Override // p030l.q0
    public AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return j2 < ((long) this.f2983h) * 1000000 ? abstractC0390s : abstractC0390s2;
    }

    @Override // p030l.q0
    public AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return abstractC0390s3;
    }

    @Override // p030l.r0
    public int l() {
        return this.f2983h;
    }

    @Override // p030l.r0
    public int o() {
        return 0;
    }
}
