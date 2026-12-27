package I0;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final int a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public static String b(int i2) {
        if (a(i2, -1)) {
            return "Unspecified";
        }
        if (a(i2, 0)) {
            return "None";
        }
        if (a(i2, 1)) {
            return "Characters";
        }
        if (a(i2, 2)) {
            return "Words";
        }
        return a(i2, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.a == ((o) obj).a;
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
