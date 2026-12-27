package P0;

import F1.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {
    public final float[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f2440b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero".toString());
        }
        this.a = fArr;
        this.f2440b = fArr2;
    }

    @Override // P0.a
    public final float a(float f2) {
        return H0.a.g(f2, this.a, this.f2440b);
    }

    @Override // P0.a
    public final float b(float f2) {
        return H0.a.g(f2, this.f2440b, this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.a, cVar.a) && Arrays.equals(this.f2440b, cVar.f2440b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2440b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.a);
        j.d(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f2440b);
        j.d(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
