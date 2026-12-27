package G;

import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class H {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f892d;

    public H(long j2, long j3, long j4, long j5) {
        this.a = j2;
        this.f890b = j3;
        this.f891c = j4;
        this.f892d = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return C0316s.c(this.a, h2.a) && C0316s.c(this.f890b, h2.f890b) && C0316s.c(this.f891c, h2.f891c) && C0316s.c(this.f892d, h2.f892d);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f892d) + B.j.b(B.j.b(Long.hashCode(this.a) * 31, 31, this.f890b), 31, this.f891c);
    }
}
