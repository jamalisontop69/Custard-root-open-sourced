package N0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f2332c = new n(1.0f, 0.0f);
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2333b;

    public n(float f2, float f3) {
        this.a = f2;
        this.f2333b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.a == nVar.a && this.f2333b == nVar.f2333b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2333b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.a);
        sb.append(", skewX=");
        return B.j.h(sb, this.f2333b, ')');
    }
}
