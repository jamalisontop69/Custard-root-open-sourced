package p027k;

import B.j;

/* JADX INFO: renamed from: k.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355a {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5027b;

    public C0355a(float f2, float f3) {
        this.a = f2;
        this.f5027b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0355a)) {
            return false;
        }
        C0355a c0355a = (C0355a) obj;
        return Float.compare(this.a, c0355a.a) == 0 && Float.compare(this.f5027b, c0355a.f5027b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5027b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.a);
        sb.append(", velocityCoefficient=");
        return j.h(sb, this.f5027b, ')');
    }
}
