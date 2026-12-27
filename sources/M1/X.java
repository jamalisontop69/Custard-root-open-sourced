package M1;

/* JADX INFO: loaded from: classes.dex */
public final class X extends d0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2230m;

    public /* synthetic */ X(Object obj, int i2) {
        this.f2229l = i2;
        this.f2230m = obj;
    }

    @Override // M1.V
    public final void e(Throwable th) {
        switch (this.f2229l) {
            case 0:
                ((V) this.f2230m).e(th);
                break;
            case 1:
                Object objR = k().R();
                boolean z2 = objR instanceof C0181o;
                C0173g c0173g = (C0173g) this.f2230m;
                if (!z2) {
                    c0173g.d(A.u(objR));
                } else {
                    c0173g.d(S0.h.t(((C0181o) objR).a));
                }
                break;
            default:
                ((p062w1.d) this.f2230m).d(p050s1.m.a);
                break;
        }
    }
}
