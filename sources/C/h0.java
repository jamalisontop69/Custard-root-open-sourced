package C;

import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f395b;

    public h0(long j2, long j3) {
        this.a = j2;
        this.f395b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return C0316s.c(this.a, h0Var.a) && C0316s.c(this.f395b, h0Var.f395b);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f395b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        B.j.n(this.a, sb, ", selectionBackgroundColor=");
        sb.append((Object) C0316s.i(this.f395b));
        sb.append(')');
        return sb.toString();
    }
}
