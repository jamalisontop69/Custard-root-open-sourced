package p051t;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final int a;

    public a(int i2) {
        this.a = i2;
        if (i2 > 0) {
            return;
        }
        throw new IllegalArgumentException(("Provided count " + i2 + " should be larger than zero").toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (this.a == ((a) obj).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
