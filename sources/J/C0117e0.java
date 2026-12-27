package J;

/* JADX INFO: renamed from: J.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117e0 {
    public final p021i.y a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0117e0) {
            return F1.j.a(this.a, ((C0117e0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.a + ')';
    }
}
