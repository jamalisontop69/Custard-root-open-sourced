package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class m extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4792d;

    public m(float f2, float f3) {
        super(3, false, false);
        this.f4791c = f2;
        this.f4792d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f4791c, mVar.f4791c) == 0 && Float.compare(this.f4792d, mVar.f4792d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4792d) + (Float.hashCode(this.f4791c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f4791c);
        sb.append(", y=");
        return j.h(sb, this.f4792d, ')');
    }
}
