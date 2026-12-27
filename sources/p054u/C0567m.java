package p054u;

import B.j;

/* JADX INFO: renamed from: u.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0567m {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7026b;

    public C0567m(int i2, int i3) {
        this.a = i2;
        this.f7026b = i3;
        if (i2 < 0) {
            throw new IllegalArgumentException("negative start index".toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException("end index greater than start".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0567m)) {
            return false;
        }
        C0567m c0567m = (C0567m) obj;
        return this.a == c0567m.a && this.f7026b == c0567m.f7026b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7026b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.a);
        sb.append(", end=");
        return j.i(sb, this.f7026b, ')');
    }
}
