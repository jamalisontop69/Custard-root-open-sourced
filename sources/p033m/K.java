package p033m;

import V.n;
import p046r0.r;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0544p;
import p052t0.Z;
import p052t0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class K extends n implements p0, InterfaceC0544p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e0 f5407w = new e0(6);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f5409v;

    public final L I0() {
        if (!this.f3055t) {
            return null;
        }
        p0 p0VarJ = AbstractC0534f.j(this, L.f5410v);
        if (p0VarJ instanceof L) {
            return (L) p0VarJ;
        }
        return null;
    }

    @Override // p052t0.p0
    public final Object O() {
        return f5407w;
    }

    @Override // p052t0.InterfaceC0544p
    public final void a0(Z z2) {
        L lI0;
        this.f5409v = z2;
        if (this.f5408u) {
            if (!z2.Q0().f3055t) {
                L lI1 = I0();
                if (lI1 != null) {
                    lI1.I0(null);
                    return;
                }
                return;
            }
            r rVar = this.f5409v;
            if (rVar == null || !rVar.M() || (lI0 = I0()) == null) {
                return;
            }
            lI0.I0(this.f5409v);
        }
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
