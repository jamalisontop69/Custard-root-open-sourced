package J;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class U0 implements Iterable, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J0 f1877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0114d f1879j;

    public U0(J0 j2, int i2, P p, C0114d c0114d) {
        this.f1877h = j2;
        this.f1878i = i2;
        this.f1879j = c0114d;
        p.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new O(this.f1877h, this.f1878i, null, this.f1879j);
    }
}
