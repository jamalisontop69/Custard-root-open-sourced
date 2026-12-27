package X0;

import B.j;
import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f3277e = new c(0, 0, 0, 0);
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3280d;

    public c(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.f3278b = i3;
        this.f3279c = i4;
        this.f3280d = i5;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.a, cVar2.a), Math.max(cVar.f3278b, cVar2.f3278b), Math.max(cVar.f3279c, cVar2.f3279c), Math.max(cVar.f3280d, cVar2.f3280d));
    }

    public static c b(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f3277e : new c(i2, i3, i4, i5);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.a, this.f3278b, this.f3279c, this.f3280d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f3280d == cVar.f3280d && this.a == cVar.a && this.f3279c == cVar.f3279c && this.f3278b == cVar.f3278b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.f3278b) * 31) + this.f3279c) * 31) + this.f3280d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.f3278b);
        sb.append(", right=");
        sb.append(this.f3279c);
        sb.append(", bottom=");
        return j.i(sb, this.f3280d, '}');
    }
}
