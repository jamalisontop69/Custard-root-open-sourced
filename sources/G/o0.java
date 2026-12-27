package G;

import F.C0060h;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {
    public final long a = C0316s.f4449g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0060h f1215b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return C0316s.c(this.a, o0Var.a) && F1.j.a(this.f1215b, o0Var.f1215b);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        int iHashCode = Long.hashCode(this.a) * 31;
        C0060h c0060h = this.f1215b;
        return iHashCode + (c0060h != null ? c0060h.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        B.j.n(this.a, sb, ", rippleAlpha=");
        sb.append(this.f1215b);
        sb.append(')');
        return sb.toString();
    }
}
