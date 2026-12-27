package N0;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final int a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public static String b(int i2) {
        if (a(i2, 1)) {
            return "Ltr";
        }
        if (a(i2, 2)) {
            return "Rtl";
        }
        if (a(i2, 3)) {
            return "Content";
        }
        if (a(i2, 4)) {
            return "ContentOrLtr";
        }
        if (a(i2, 5)) {
            return "ContentOrRtl";
        }
        return a(i2, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.a == ((k) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
