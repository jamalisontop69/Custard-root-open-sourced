package p045r;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class M {
    public float a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6157b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0501y f6158c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return Float.compare(this.a, m2.a) == 0 && this.f6157b == m2.f6157b && j.a(this.f6158c, m2.f6158c) && j.a(null, null);
    }

    public final int hashCode() {
        int iD = B.j.d(Float.hashCode(this.a) * 31, 31, this.f6157b);
        C0501y c0501y = this.f6158c;
        return (iD + (c0501y == null ? 0 : c0501y.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.f6157b + ", crossAxisAlignment=" + this.f6158c + ", flowLayoutData=null)";
    }
}
