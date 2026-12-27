package I0;

/* JADX INFO: loaded from: classes.dex */
public final class l {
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
            return "Default";
        }
        if (a(i2, 2)) {
            return "Go";
        }
        if (a(i2, 3)) {
            return "Search";
        }
        if (a(i2, 4)) {
            return "Send";
        }
        if (a(i2, 5)) {
            return "Previous";
        }
        if (a(i2, 6)) {
            return "Next";
        }
        return a(i2, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.a == ((l) obj).a;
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
