package M1;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends d0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f2240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g0 f2241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0177k f2242n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f2243o;

    public f0(i0 i0Var, g0 g0Var, C0177k c0177k, Object obj) {
        this.f2240l = i0Var;
        this.f2241m = g0Var;
        this.f2242n = c0177k;
        this.f2243o = obj;
    }

    @Override // M1.V
    public final void e(Throwable th) {
        i0 i0Var = this.f2240l;
        i0Var.getClass();
        C0177k c0177kZ = i0.Z(this.f2242n);
        g0 g0Var = this.f2241m;
        Object obj = this.f2243o;
        if (c0177kZ != null) {
            while (A.l(c0177kZ.f2262l, false, new f0(i0Var, g0Var, c0177kZ, obj), 1) == m0.f2264h) {
                c0177kZ = i0.Z(c0177kZ);
                if (c0177kZ == null) {
                }
            }
            return;
        }
        i0Var.D(i0Var.M(g0Var, obj));
    }
}
