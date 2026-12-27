package p008d0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4566b;

    public s(float f2, float f3) {
        this.a = f2;
        this.f4566b = f3;
    }

    public final float[] a() {
        float f2 = this.a;
        float f3 = this.f4566b;
        return new float[]{f2 / f3, 1.0f, ((1.0f - f2) - f3) / f3};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.a, sVar.a) == 0 && Float.compare(this.f4566b, sVar.f4566b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4566b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        return j.h(sb, this.f4566b, ')');
    }
}
