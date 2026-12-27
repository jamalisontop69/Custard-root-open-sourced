package F1;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d {
    public final Class a;

    public n(Class cls) {
        j.e(cls, "jClass");
        this.a = cls;
    }

    @Override // F1.d
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (j.a(this.a, ((n) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
