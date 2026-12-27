package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4794d;

    public n(float f2, float f3) {
        super(3, false, false);
        this.f4793c = f2;
        this.f4794d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f4793c, nVar.f4793c) == 0 && Float.compare(this.f4794d, nVar.f4794d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4794d) + (Float.hashCode(this.f4793c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f4793c);
        sb.append(", y=");
        return j.h(sb, this.f4794d, ')');
    }
}
