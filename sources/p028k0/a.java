package p028k0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.a == ((a) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (i2 == 1) {
            return "Touch";
        }
        return i2 == 2 ? "Keyboard" : "Error";
    }
}
