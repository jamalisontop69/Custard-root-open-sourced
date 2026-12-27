package p033m;

import F1.j;
import androidx.compose.foundation.layout.c;
import p006c0.C0316s;
import p006c0.I;
import p045r.J;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f5485b;

    public f0() {
        long jD = I.d(4284900966L);
        J jA = c.a(0.0f, 3);
        this.a = jD;
        this.f5485b = jA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.c(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        f0 f0Var = (f0) obj;
        return C0316s.c(this.a, f0Var.a) && j.a(this.f5485b, f0Var.f5485b);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return this.f5485b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        B.j.n(this.a, sb, ", drawPadding=");
        sb.append(this.f5485b);
        sb.append(')');
        return sb.toString();
    }
}
