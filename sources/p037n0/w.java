package p037n0;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.a == ((w) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.a + ')';
    }
}
