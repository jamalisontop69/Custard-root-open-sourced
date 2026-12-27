package p033m;

import A.I;
import E1.c;
import V.n;
import p046r0.r;
import p052t0.AbstractC0534f;
import p052t0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class L extends n implements p0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e0 f5410v = new e0(7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f5411u;

    public L(I i2) {
        this.f5411u = i2;
    }

    public final void I0(r rVar) {
        this.f5411u.k(rVar);
        L l2 = (L) AbstractC0534f.k(this);
        if (l2 != null) {
            l2.I0(rVar);
        }
    }

    @Override // p052t0.p0
    public final Object O() {
        return f5410v;
    }
}
