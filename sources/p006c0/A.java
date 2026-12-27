package p006c0;

/* JADX INFO: loaded from: classes.dex */
public final class A {
    public final int a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof A) {
            return this.a == ((A) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (a(i2, 0)) {
            return "Argb8888";
        }
        if (a(i2, 1)) {
            return "Alpha8";
        }
        if (a(i2, 2)) {
            return "Rgb565";
        }
        if (a(i2, 3)) {
            return "F16";
        }
        return a(i2, 4) ? "Gpu" : "Unknown";
    }
}
