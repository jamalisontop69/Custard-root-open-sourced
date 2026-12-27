package M1;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p062w1.d f2261k;

    public j0(p062w1.i iVar, E1.e eVar) {
        super(iVar, false);
        this.f2261k = p056u1.c.d(eVar, this, this);
    }

    @Override // M1.i0
    public final void c0() {
        try {
            R1.a.h(p056u1.c.e(this.f2261k), p050s1.m.a, null);
        } catch (Throwable th) {
            d(S0.h.t(th));
            throw th;
        }
    }
}
