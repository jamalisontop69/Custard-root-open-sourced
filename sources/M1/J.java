package M1;

/* JADX INFO: loaded from: classes.dex */
public final class J extends K {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0172f f2213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ M f2214k;

    public J(M m2, long j2, C0173g c0173g) {
        this.f2214k = m2;
        this.f2215h = j2;
        this.f2216i = -1;
        this.f2213j = c0173g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2213j.m(this.f2214k);
    }

    @Override // M1.K
    public final String toString() {
        return super.toString() + this.f2213j;
    }
}
