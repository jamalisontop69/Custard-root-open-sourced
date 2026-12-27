package p036n;

import B.j;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5629e;

    public c(long j2, long j3, long j4, long j5, long j6) {
        this.a = j2;
        this.f5626b = j3;
        this.f5627c = j4;
        this.f5628d = j5;
        this.f5629e = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return C0316s.c(this.a, cVar.a) && C0316s.c(this.f5626b, cVar.f5626b) && C0316s.c(this.f5627c, cVar.f5627c) && C0316s.c(this.f5628d, cVar.f5628d) && C0316s.c(this.f5629e, cVar.f5629e);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f5629e) + j.b(j.b(j.b(Long.hashCode(this.a) * 31, 31, this.f5626b), 31, this.f5627c), 31, this.f5628d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        j.n(this.a, sb, ", textColor=");
        j.n(this.f5626b, sb, ", iconColor=");
        j.n(this.f5627c, sb, ", disabledTextColor=");
        j.n(this.f5628d, sb, ", disabledIconColor=");
        sb.append((Object) C0316s.i(this.f5629e));
        sb.append(')');
        return sb.toString();
    }
}
