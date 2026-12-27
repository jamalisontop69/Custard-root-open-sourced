package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class L {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f5125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5126c;

    public L(Float f2, A a) {
        this.a = f2;
        this.f5125b = a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l2 = (L) obj;
        return j.a(l2.a, this.a) && j.a(l2.f5125b, this.f5125b) && l2.f5126c == this.f5126c;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.f5125b.hashCode() + AbstractC0382j.a(this.f5126c, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
