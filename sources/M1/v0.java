package M1;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends R1.q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThreadLocal f2281l;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(p062w1.d dVar, p062w1.i iVar) {
        w0 w0Var = w0.f2282h;
        super(dVar, iVar.n(w0Var) == null ? iVar.j(w0Var) : iVar);
        this.f2281l = new ThreadLocal();
        if (dVar.v().n(p062w1.e.f7485h) instanceof AbstractC0186u) {
            return;
        }
        Object objL = R1.a.l(iVar, null);
        R1.a.g(iVar, objL);
        l0(iVar, objL);
    }

    @Override // R1.q, M1.i0
    public final void E(Object obj) {
        if (this.threadLocalIsSet) {
            p050s1.f fVar = (p050s1.f) this.f2281l.get();
            if (fVar != null) {
                R1.a.g((p062w1.i) fVar.f6499h, fVar.f6500i);
            }
            this.f2281l.remove();
        }
        Object objQ = A.q(obj);
        p062w1.d dVar = this.f2712k;
        p062w1.i iVarV = dVar.v();
        Object objL = R1.a.l(iVarV, null);
        v0 v0VarV = objL != R1.a.f2688f ? A.v(dVar, iVarV, objL) : null;
        try {
            this.f2712k.d(objQ);
        } finally {
            if (v0VarV == null || v0VarV.k0()) {
                R1.a.g(iVarV, objL);
            }
        }
    }

    public final boolean k0() {
        boolean z2 = this.threadLocalIsSet && this.f2281l.get() == null;
        this.f2281l.remove();
        return !z2;
    }

    public final void l0(p062w1.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f2281l.set(new p050s1.f(iVar, obj));
    }
}
