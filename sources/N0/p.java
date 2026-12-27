package N0;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f2336c = new p(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f2337d = new p(1, true);
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2338b;

    public p(int i2, boolean z2) {
        this.a = i2;
        this.f2338b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.f2338b == pVar.f2338b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2338b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        if (equals(f2336c)) {
            return "TextMotion.Static";
        }
        return equals(f2337d) ? "TextMotion.Animated" : "Invalid";
    }
}
