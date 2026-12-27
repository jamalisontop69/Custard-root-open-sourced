package N0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2324c = new g(f.f2322b, 17);
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2325b;

    public g(float f2, int i2) {
        this.a = f2;
        this.f2325b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        float f2 = gVar.a;
        float f3 = f.a;
        return Float.compare(this.a, f2) == 0 && this.f2325b == gVar.f2325b;
    }

    public final int hashCode() {
        float f2 = f.a;
        return Integer.hashCode(this.f2325b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f2 = this.a;
        if (f2 == 0.0f) {
            float f3 = f.a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f2 == f.a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f2 == f.f2322b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f2 == f.f2323c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f2 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i2 = this.f2325b;
        if (i2 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i2 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i2 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i2 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
