package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class x extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4830f;

    public x(float f2, float f3, float f4, float f5) {
        super(2, true, false);
        this.f4827c = f2;
        this.f4828d = f3;
        this.f4829e = f4;
        this.f4830f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f4827c, xVar.f4827c) == 0 && Float.compare(this.f4828d, xVar.f4828d) == 0 && Float.compare(this.f4829e, xVar.f4829e) == 0 && Float.compare(this.f4830f, xVar.f4830f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4830f) + j.a(this.f4829e, j.a(this.f4828d, Float.hashCode(this.f4827c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f4827c);
        sb.append(", dy1=");
        sb.append(this.f4828d);
        sb.append(", dx2=");
        sb.append(this.f4829e);
        sb.append(", dy2=");
        return j.h(sb, this.f4830f, ')');
    }
}
