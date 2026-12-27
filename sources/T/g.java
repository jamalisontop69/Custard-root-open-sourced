package T;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2870d;

    public g(int i2, l lVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = lVar;
        this.f2868b = i2;
        if (i2 != 0) {
            l lVarE = e();
            I0.n nVar = n.a;
            int[] iArr = lVarE.f2886k;
            if (iArr != null) {
                i2 = iArr[0];
            } else {
                long j2 = lVarE.f2884i;
                int i3 = lVarE.f2885j;
                if (j2 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                } else {
                    long j3 = lVarE.f2883h;
                    if (j3 != 0) {
                        i3 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                    }
                }
                i2 = iNumberOfTrailingZeros + i3;
            }
            synchronized (n.f2890b) {
                iA = n.f2893e.a(i2);
            }
        } else {
            iA = -1;
        }
        this.f2870d = iA;
    }

    public static void p(g gVar) {
        n.a.l(gVar);
    }

    public final void a() {
        synchronized (n.f2890b) {
            b();
            o();
        }
    }

    public void b() {
        n.f2891c = n.f2891c.b(d());
    }

    public abstract void c();

    public int d() {
        return this.f2868b;
    }

    public l e() {
        return this.a;
    }

    public abstract E1.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract E1.c i();

    public final g j() {
        I0.n nVar = n.a;
        g gVar = (g) nVar.c();
        nVar.l(this);
        return gVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(v vVar);

    public void o() {
        int i2 = this.f2870d;
        if (i2 >= 0) {
            n.u(i2);
            this.f2870d = -1;
        }
    }

    public void q(int i2) {
        this.f2868b = i2;
    }

    public void r(l lVar) {
        this.a = lVar;
    }

    public void s(int i2) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public abstract g t(E1.c cVar);
}
