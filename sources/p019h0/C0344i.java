package p019h0;

import B.j;

/* JADX INFO: renamed from: h0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0344i extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4782i;

    public C0344i(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
        super(3, false, false);
        this.f4776c = f2;
        this.f4777d = f3;
        this.f4778e = f4;
        this.f4779f = z2;
        this.f4780g = z3;
        this.f4781h = f5;
        this.f4782i = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0344i)) {
            return false;
        }
        C0344i c0344i = (C0344i) obj;
        return Float.compare(this.f4776c, c0344i.f4776c) == 0 && Float.compare(this.f4777d, c0344i.f4777d) == 0 && Float.compare(this.f4778e, c0344i.f4778e) == 0 && this.f4779f == c0344i.f4779f && this.f4780g == c0344i.f4780g && Float.compare(this.f4781h, c0344i.f4781h) == 0 && Float.compare(this.f4782i, c0344i.f4782i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4782i) + j.a(this.f4781h, j.d(j.d(j.a(this.f4778e, j.a(this.f4777d, Float.hashCode(this.f4776c) * 31, 31), 31), 31, this.f4779f), 31, this.f4780g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f4776c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f4777d);
        sb.append(", theta=");
        sb.append(this.f4778e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f4779f);
        sb.append(", isPositiveArc=");
        sb.append(this.f4780g);
        sb.append(", arcStartX=");
        sb.append(this.f4781h);
        sb.append(", arcStartY=");
        return j.h(sb, this.f4782i, ')');
    }
}
