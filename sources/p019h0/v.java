package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class v extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4822d;

    public v(float f2, float f3) {
        super(3, false, false);
        this.f4821c = f2;
        this.f4822d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f4821c, vVar.f4821c) == 0 && Float.compare(this.f4822d, vVar.f4822d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4822d) + (Float.hashCode(this.f4821c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f4821c);
        sb.append(", dy=");
        return j.h(sb, this.f4822d, ')');
    }
}
