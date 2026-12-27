package O0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2383h;

    public static final boolean a(float f2, float f3) {
        return Float.compare(f2, f3) == 0;
    }

    public static String b(float f2) {
        if (Float.isNaN(f2)) {
            return "Dp.Unspecified";
        }
        return f2 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f2383h, ((e) obj).f2383h);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Float.compare(this.f2383h, ((e) obj).f2383h) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2383h);
    }

    public final String toString() {
        return b(this.f2383h);
    }
}
