package p045r;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class F {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6143d;

    public F(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.f6141b = i3;
        this.f6142c = i4;
        this.f6143d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f2 = (F) obj;
        return this.a == f2.a && this.f6141b == f2.f6141b && this.f6142c == f2.f6142c && this.f6143d == f2.f6143d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.f6141b) * 31) + this.f6142c) * 31) + this.f6143d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.f6141b);
        sb.append(", right=");
        sb.append(this.f6142c);
        sb.append(", bottom=");
        return j.i(sb, this.f6143d, ')');
    }
}
