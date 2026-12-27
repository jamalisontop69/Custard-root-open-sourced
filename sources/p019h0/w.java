package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class w extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4826f;

    public w(float f2, float f3, float f4, float f5) {
        super(1, false, true);
        this.f4823c = f2;
        this.f4824d = f3;
        this.f4825e = f4;
        this.f4826f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f4823c, wVar.f4823c) == 0 && Float.compare(this.f4824d, wVar.f4824d) == 0 && Float.compare(this.f4825e, wVar.f4825e) == 0 && Float.compare(this.f4826f, wVar.f4826f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4826f) + j.a(this.f4825e, j.a(this.f4824d, Float.hashCode(this.f4823c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f4823c);
        sb.append(", dy1=");
        sb.append(this.f4824d);
        sb.append(", dx2=");
        sb.append(this.f4825e);
        sb.append(", dy2=");
        return j.h(sb, this.f4826f, ')');
    }
}
