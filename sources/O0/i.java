package O0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f2384e = new i(0, 0, 0, 0);
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2387d;

    public i(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.f2385b = i3;
        this.f2386c = i4;
        this.f2387d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.f2385b == iVar.f2385b && this.f2386c == iVar.f2386c && this.f2387d == iVar.f2387d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2387d) + AbstractC0382j.a(this.f2386c, AbstractC0382j.a(this.f2385b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f2385b);
        sb.append(", ");
        sb.append(this.f2386c);
        sb.append(", ");
        return B.j.i(sb, this.f2387d, ')');
    }
}
