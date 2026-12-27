package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4789h;

    public k(float f2, float f3, float f4, float f5, float f6, float f7) {
        super(2, true, false);
        this.f4784c = f2;
        this.f4785d = f3;
        this.f4786e = f4;
        this.f4787f = f5;
        this.f4788g = f6;
        this.f4789h = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f4784c, kVar.f4784c) == 0 && Float.compare(this.f4785d, kVar.f4785d) == 0 && Float.compare(this.f4786e, kVar.f4786e) == 0 && Float.compare(this.f4787f, kVar.f4787f) == 0 && Float.compare(this.f4788g, kVar.f4788g) == 0 && Float.compare(this.f4789h, kVar.f4789h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4789h) + j.a(this.f4788g, j.a(this.f4787f, j.a(this.f4786e, j.a(this.f4785d, Float.hashCode(this.f4784c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f4784c);
        sb.append(", y1=");
        sb.append(this.f4785d);
        sb.append(", x2=");
        sb.append(this.f4786e);
        sb.append(", y2=");
        sb.append(this.f4787f);
        sb.append(", x3=");
        sb.append(this.f4788g);
        sb.append(", y3=");
        return j.h(sb, this.f4789h, ')');
    }
}
