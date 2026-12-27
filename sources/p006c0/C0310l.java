package p006c0;

import B.j;
import android.graphics.ColorFilter;

/* JADX INFO: renamed from: c0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0310l {
    public final ColorFilter a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4441c;

    public C0310l(long j2, int i2, ColorFilter colorFilter) {
        this.a = colorFilter;
        this.f4440b = j2;
        this.f4441c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0310l)) {
            return false;
        }
        C0310l c0310l = (C0310l) obj;
        return C0316s.c(this.f4440b, c0310l.f4440b) && I.n(this.f4441c, c0310l.f4441c);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Integer.hashCode(this.f4441c) + (Long.hashCode(this.f4440b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        j.n(this.f4440b, sb, ", blendMode=");
        int i2 = this.f4441c;
        if (I.n(i2, 0)) {
            str = "Clear";
        } else if (I.n(i2, 1)) {
            str = "Src";
        } else if (I.n(i2, 2)) {
            str = "Dst";
        } else if (I.n(i2, 3)) {
            str = "SrcOver";
        } else if (I.n(i2, 4)) {
            str = "DstOver";
        } else if (I.n(i2, 5)) {
            str = "SrcIn";
        } else if (I.n(i2, 6)) {
            str = "DstIn";
        } else if (I.n(i2, 7)) {
            str = "SrcOut";
        } else if (I.n(i2, 8)) {
            str = "DstOut";
        } else if (I.n(i2, 9)) {
            str = "SrcAtop";
        } else if (I.n(i2, 10)) {
            str = "DstAtop";
        } else if (I.n(i2, 11)) {
            str = "Xor";
        } else if (I.n(i2, 12)) {
            str = "Plus";
        } else if (I.n(i2, 13)) {
            str = "Modulate";
        } else if (I.n(i2, 14)) {
            str = "Screen";
        } else if (I.n(i2, 15)) {
            str = "Overlay";
        } else if (I.n(i2, 16)) {
            str = "Darken";
        } else if (I.n(i2, 17)) {
            str = "Lighten";
        } else if (I.n(i2, 18)) {
            str = "ColorDodge";
        } else if (I.n(i2, 19)) {
            str = "ColorBurn";
        } else if (I.n(i2, 20)) {
            str = "HardLight";
        } else if (I.n(i2, 21)) {
            str = "Softlight";
        } else if (I.n(i2, 22)) {
            str = "Difference";
        } else if (I.n(i2, 23)) {
            str = "Exclusion";
        } else if (I.n(i2, 24)) {
            str = "Multiply";
        } else if (I.n(i2, 25)) {
            str = "Hue";
        } else if (I.n(i2, 26)) {
            str = "Saturation";
        } else if (I.n(i2, 27)) {
            str = "Color";
        } else {
            str = I.n(i2, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
