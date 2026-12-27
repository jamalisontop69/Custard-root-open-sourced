package G;

import p006c0.C0316s;

/* JADX INFO: renamed from: G.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089o {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1214d;

    public C0089o(long j2, long j3, long j4, long j5) {
        this.a = j2;
        this.f1212b = j3;
        this.f1213c = j4;
        this.f1214d = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0089o)) {
            return false;
        }
        C0089o c0089o = (C0089o) obj;
        return C0316s.c(this.a, c0089o.a) && C0316s.c(this.f1212b, c0089o.f1212b) && C0316s.c(this.f1213c, c0089o.f1213c) && C0316s.c(this.f1214d, c0089o.f1214d);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f1214d) + B.j.b(B.j.b(Long.hashCode(this.a) * 31, 31, this.f1212b), 31, this.f1213c);
    }
}
