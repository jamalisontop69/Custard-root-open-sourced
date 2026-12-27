package p045r;

import V.n;
import p052t0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class H extends n implements i0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f6146u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6147v;

    @Override // p052t0.i0
    public final Object L(Object obj) {
        M m2 = obj instanceof M ? (M) obj : null;
        if (m2 == null) {
            m2 = new M();
        }
        m2.a = this.f6146u;
        m2.f6157b = this.f6147v;
        return m2;
    }
}
