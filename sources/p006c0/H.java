package p006c0;

import F1.j;
import S1.b;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;
import p003b0.c;
import p003b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class H extends L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4389f;

    public H(List list, long j2, float f2, int i2) {
        this.f4386c = list;
        this.f4387d = j2;
        this.f4388e = f2;
        this.f4389f = i2;
    }

    @Override // p006c0.L
    public final Shader b(long j2) {
        float fD;
        float fB;
        Shader.TileMode tileModeB;
        long j3 = this.f4387d;
        if (b.I(j3)) {
            long jG = b.G(j2);
            fD = c.d(jG);
            fB = c.e(jG);
        } else {
            fD = c.d(j3) == Float.POSITIVE_INFINITY ? f.d(j2) : c.d(j3);
            fB = c.e(j3) == Float.POSITIVE_INFINITY ? f.b(j2) : c.e(j3);
        }
        long jV = b.v(fD, fB);
        float fC = this.f4388e;
        if (fC == Float.POSITIVE_INFINITY) {
            fC = f.c(j2) / 2;
        }
        float f2 = fC;
        List list = this.f4386c;
        if (list.size() < 2) {
            throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
        }
        float fD2 = c.d(jV);
        float fE = c.e(jV);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = I.B(((C0316s) list.get(i2)).a);
        }
        int i3 = this.f4389f;
        if (I.s(i3, 0)) {
            tileModeB = Shader.TileMode.CLAMP;
        } else if (I.s(i3, 1)) {
            tileModeB = Shader.TileMode.REPEAT;
        } else if (I.s(i3, 2)) {
            tileModeB = Shader.TileMode.MIRROR;
        } else {
            tileModeB = (!I.s(i3, 3) || Build.VERSION.SDK_INT < 31) ? Shader.TileMode.CLAMP : Q.a.b();
        }
        return new RadialGradient(fD2, fE, f2, iArr, (float[]) null, tileModeB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return j.a(this.f4386c, h2.f4386c) && j.a(null, null) && c.b(this.f4387d, h2.f4387d) && this.f4388e == h2.f4388e && I.s(this.f4389f, h2.f4389f);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4389f) + B.j.a(this.f4388e, B.j.b(this.f4386c.hashCode() * 961, 31, this.f4387d), 31);
    }

    public final String toString() {
        String str;
        String str2;
        long j2 = this.f4387d;
        String str3 = "";
        if (b.H(j2)) {
            str = "center=" + ((Object) c.j(j2)) + ", ";
        } else {
            str = "";
        }
        float f2 = this.f4388e;
        if (!Float.isInfinite(f2) && !Float.isNaN(f2)) {
            str3 = "radius=" + f2 + ", ";
        }
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.f4386c);
        sb.append(", stops=null, ");
        sb.append(str);
        sb.append(str3);
        sb.append("tileMode=");
        int i2 = this.f4389f;
        if (I.s(i2, 0)) {
            str2 = "Clamp";
        } else if (I.s(i2, 1)) {
            str2 = "Repeated";
        } else if (I.s(i2, 2)) {
            str2 = "Mirror";
        } else {
            str2 = I.s(i2, 3) ? "Decal" : "Unknown";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
