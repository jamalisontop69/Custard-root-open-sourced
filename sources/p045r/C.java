package p045r;

import V.e;
import V.n;
import p052t0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class C extends n implements i0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public e f6131u;

    @Override // p052t0.i0
    public final Object L(Object obj) {
        M m2 = obj instanceof M ? (M) obj : null;
        if (m2 == null) {
            m2 = new M();
        }
        m2.f6158c = new C0501y(this.f6131u);
        return m2;
    }
}
