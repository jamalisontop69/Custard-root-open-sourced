package M1;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends AbstractC0186u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2220m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p053t1.j f2223l;

    public final void k(boolean z2) {
        long j2 = this.f2221j - (z2 ? 4294967296L : 1L);
        this.f2221j = j2;
        if (j2 <= 0 && this.f2222k) {
            z();
        }
    }

    public final void m(F f2) {
        p053t1.j jVar = this.f2223l;
        if (jVar == null) {
            jVar = new p053t1.j();
            this.f2223l = jVar;
        }
        jVar.c(f2);
    }

    public abstract Thread r();

    public final void t(boolean z2) {
        this.f2221j = (z2 ? 4294967296L : 1L) + this.f2221j;
        if (z2) {
            return;
        }
        this.f2222k = true;
    }

    public final boolean v() {
        return this.f2221j >= 4294967296L;
    }

    public abstract long w();

    public final boolean x() {
        p053t1.j jVar = this.f2223l;
        if (jVar == null) {
            return false;
        }
        F f2 = (F) (jVar.isEmpty() ? null : jVar.k());
        if (f2 == null) {
            return false;
        }
        f2.run();
        return true;
    }

    public void y(long j2, K k2) {
        B.f2207q.E(j2, k2);
    }

    public abstract void z();
}
