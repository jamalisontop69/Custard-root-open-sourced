package p010e0;

import F1.j;
import p006c0.I;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4591d;

    public h(float f2, float f3, int i2, int i3, int i4) {
        f3 = (i4 & 2) != 0 ? 4.0f : f3;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        this.a = f2;
        this.f4589b = f3;
        this.f4590c = i2;
        this.f4591d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.a != hVar.a || this.f4589b != hVar.f4589b || !I.q(this.f4590c, hVar.f4590c) || !I.r(this.f4591d, hVar.f4591d)) {
            return false;
        }
        hVar.getClass();
        return j.a(null, null);
    }

    public final int hashCode() {
        return AbstractC0382j.a(this.f4591d, AbstractC0382j.a(this.f4590c, B.j.a(this.f4589b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.a);
        sb.append(", miter=");
        sb.append(this.f4589b);
        sb.append(", cap=");
        int i2 = this.f4590c;
        String str2 = "Unknown";
        if (I.q(i2, 0)) {
            str = "Butt";
        } else if (I.q(i2, 1)) {
            str = "Round";
        } else {
            str = I.q(i2, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i3 = this.f4591d;
        if (I.r(i3, 0)) {
            str2 = "Miter";
        } else if (I.r(i3, 1)) {
            str2 = "Round";
        } else if (I.r(i3, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
