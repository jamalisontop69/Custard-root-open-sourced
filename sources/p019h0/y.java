package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class y extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4832d;

    public y(float f2, float f3) {
        super(1, false, true);
        this.f4831c = f2;
        this.f4832d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f4831c, yVar.f4831c) == 0 && Float.compare(this.f4832d, yVar.f4832d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4832d) + (Float.hashCode(this.f4831c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f4831c);
        sb.append(", dy=");
        return j.h(sb, this.f4832d, ')');
    }
}
