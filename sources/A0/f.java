package A0;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final int a;

    public /* synthetic */ f(int i2) {
        this.a = i2;
    }

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.a == ((f) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (a(i2, 0)) {
            return "Button";
        }
        if (a(i2, 1)) {
            return "Checkbox";
        }
        if (a(i2, 2)) {
            return "Switch";
        }
        if (a(i2, 3)) {
            return "RadioButton";
        }
        if (a(i2, 4)) {
            return "Tab";
        }
        if (a(i2, 5)) {
            return "Image";
        }
        return a(i2, 6) ? "DropdownList" : "Unknown";
    }
}
