package M1;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends C0173g {
    public final i0 p;

    public e0(p062w1.d dVar, C0179m c0179m) {
        super(1, dVar);
        this.p = c0179m;
    }

    @Override // M1.C0173g
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // M1.C0173g
    public final Throwable p(i0 i0Var) {
        Throwable thD;
        Object objR = this.p.R();
        if (!(objR instanceof g0) || (thD = ((g0) objR).d()) == null) {
            return objR instanceof C0181o ? ((C0181o) objR).a : i0Var.i();
        }
        return thD;
    }
}
