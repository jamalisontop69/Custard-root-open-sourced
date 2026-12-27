package p036n;

import S1.b;
import p003b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {
    public final long a;

    public m(long j2) {
        this.a = j2;
        if (!b.H(j2)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        return c.b(this.a, ((m) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) c.j(this.a)) + ')';
    }
}
