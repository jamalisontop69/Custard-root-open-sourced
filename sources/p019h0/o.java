package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class o extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4798f;

    public o(float f2, float f3, float f4, float f5) {
        super(1, false, true);
        this.f4795c = f2;
        this.f4796d = f3;
        this.f4797e = f4;
        this.f4798f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f4795c, oVar.f4795c) == 0 && Float.compare(this.f4796d, oVar.f4796d) == 0 && Float.compare(this.f4797e, oVar.f4797e) == 0 && Float.compare(this.f4798f, oVar.f4798f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4798f) + j.a(this.f4797e, j.a(this.f4796d, Float.hashCode(this.f4795c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f4795c);
        sb.append(", y1=");
        sb.append(this.f4796d);
        sb.append(", x2=");
        sb.append(this.f4797e);
        sb.append(", y2=");
        return j.h(sb, this.f4798f, ')');
    }
}
