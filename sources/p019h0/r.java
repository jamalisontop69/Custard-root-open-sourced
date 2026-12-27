package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4811i;

    public r(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
        super(3, false, false);
        this.f4805c = f2;
        this.f4806d = f3;
        this.f4807e = f4;
        this.f4808f = z2;
        this.f4809g = z3;
        this.f4810h = f5;
        this.f4811i = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f4805c, rVar.f4805c) == 0 && Float.compare(this.f4806d, rVar.f4806d) == 0 && Float.compare(this.f4807e, rVar.f4807e) == 0 && this.f4808f == rVar.f4808f && this.f4809g == rVar.f4809g && Float.compare(this.f4810h, rVar.f4810h) == 0 && Float.compare(this.f4811i, rVar.f4811i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4811i) + j.a(this.f4810h, j.d(j.d(j.a(this.f4807e, j.a(this.f4806d, Float.hashCode(this.f4805c) * 31, 31), 31), 31, this.f4808f), 31, this.f4809g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f4805c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f4806d);
        sb.append(", theta=");
        sb.append(this.f4807e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f4808f);
        sb.append(", isPositiveArc=");
        sb.append(this.f4809g);
        sb.append(", arcStartDx=");
        sb.append(this.f4810h);
        sb.append(", arcStartDy=");
        return j.h(sb, this.f4811i, ')');
    }
}
