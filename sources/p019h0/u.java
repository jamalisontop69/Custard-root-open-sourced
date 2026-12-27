package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class u extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4820d;

    public u(float f2, float f3) {
        super(3, false, false);
        this.f4819c = f2;
        this.f4820d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f4819c, uVar.f4819c) == 0 && Float.compare(this.f4820d, uVar.f4820d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4820d) + (Float.hashCode(this.f4819c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f4819c);
        sb.append(", dy=");
        return j.h(sb, this.f4820d, ')');
    }
}
