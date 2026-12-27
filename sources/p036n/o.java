package p036n;

import F1.j;
import J.C0114d;
import J.C0135n0;
import J.Z;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final C0135n0 a = C0114d.M(l.a, Z.f1892m);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            return j.a((n) ((o) obj).a.getValue(), (n) this.a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((n) this.a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((n) this.a.getValue()) + ')';
    }
}
