package H0;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final int a;

    public /* synthetic */ j(int i2) {
        this.a = i2;
    }

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.a == ((j) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (a(i2, 0)) {
            return "Normal";
        }
        return a(i2, 1) ? "Italic" : "Invalid";
    }
}
