package J;

/* JADX INFO: renamed from: J.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0123h0 {
    public final String a;

    public C0123h0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0123h0) && F1.j.a(this.a, ((C0123h0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.a + ')';
    }
}
