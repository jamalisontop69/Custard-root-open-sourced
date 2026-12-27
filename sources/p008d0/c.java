package p008d0;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4506c;

    public c(String str, long j2, int i2) {
        this.a = str;
        this.f4505b = j2;
        this.f4506c = i2;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i2 < -1 || i2 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i2);

    public abstract float b(int i2);

    public boolean c() {
        return false;
    }

    public abstract long d(float f2, float f3, float f4);

    public abstract float e(float f2, float f3, float f4);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4506c == cVar.f4506c && j.a(this.a, cVar.a)) {
            return b.a(this.f4505b, cVar.f4505b);
        }
        return false;
    }

    public abstract long f(float f2, float f3, float f4, float f5, c cVar);

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i2 = b.f4504e;
        return B.j.b(iHashCode, 31, this.f4505b) + this.f4506c;
    }

    public final String toString() {
        return this.a + " (id=" + this.f4506c + ", model=" + ((Object) b.b(this.f4505b)) + ')';
    }
}
