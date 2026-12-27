package p000a0;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final int a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public static String b(int i2) {
        if (a(i2, 1)) {
            return "Next";
        }
        if (a(i2, 2)) {
            return "Previous";
        }
        if (a(i2, 3)) {
            return "Left";
        }
        if (a(i2, 4)) {
            return "Right";
        }
        if (a(i2, 5)) {
            return "Up";
        }
        if (a(i2, 6)) {
            return "Down";
        }
        if (a(i2, 7)) {
            return "Enter";
        }
        return a(i2, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.a == ((b) obj).a;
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
