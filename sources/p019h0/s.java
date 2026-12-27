package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class s extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4817h;

    public s(float f2, float f3, float f4, float f5, float f6, float f7) {
        super(2, true, false);
        this.f4812c = f2;
        this.f4813d = f3;
        this.f4814e = f4;
        this.f4815f = f5;
        this.f4816g = f6;
        this.f4817h = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f4812c, sVar.f4812c) == 0 && Float.compare(this.f4813d, sVar.f4813d) == 0 && Float.compare(this.f4814e, sVar.f4814e) == 0 && Float.compare(this.f4815f, sVar.f4815f) == 0 && Float.compare(this.f4816g, sVar.f4816g) == 0 && Float.compare(this.f4817h, sVar.f4817h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4817h) + j.a(this.f4816g, j.a(this.f4815f, j.a(this.f4814e, j.a(this.f4813d, Float.hashCode(this.f4812c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f4812c);
        sb.append(", dy1=");
        sb.append(this.f4813d);
        sb.append(", dx2=");
        sb.append(this.f4814e);
        sb.append(", dy2=");
        sb.append(this.f4815f);
        sb.append(", dx3=");
        sb.append(this.f4816g);
        sb.append(", dy3=");
        return j.h(sb, this.f4817h, ')');
    }
}
