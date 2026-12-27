package R;

import K1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public int a;

    public b(int i2) {
        this.a = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        int iHashCode = hashCode();
        j.n(16);
        String string = Integer.toString(iHashCode, 16);
        F1.j.d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }
}
