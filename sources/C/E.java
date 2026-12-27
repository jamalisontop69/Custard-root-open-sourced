package C;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class E {
    public final p066y.G a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f276d;

    public E(p066y.G g2, long j2, int i2, boolean z2) {
        this.a = g2;
        this.f274b = j2;
        this.f275c = i2;
        this.f276d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e2 = (E) obj;
        return this.a == e2.a && p003b0.c.b(this.f274b, e2.f274b) && this.f275c == e2.f275c && this.f276d == e2.f276d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f276d) + ((AbstractC0382j.c(this.f275c) + B.j.b(this.a.hashCode() * 31, 31, this.f274b)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append((Object) p003b0.c.j(this.f274b));
        sb.append(", anchor=");
        int i2 = this.f275c;
        if (i2 == 1) {
            str = "Left";
        } else if (i2 != 2) {
            str = i2 != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb.append(str);
        sb.append(", visible=");
        sb.append(this.f276d);
        sb.append(')');
        return sb.toString();
    }
}
