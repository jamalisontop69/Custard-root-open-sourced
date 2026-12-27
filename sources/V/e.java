package V;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final float a;

    public e(float f2) {
        this.a = f2;
    }

    public final int a(int i2, int i3, O0.k kVar) {
        float f2 = (i3 - i2) / 2.0f;
        O0.k kVar2 = O0.k.f2388h;
        float f3 = this.a;
        if (kVar != kVar2) {
            f3 *= -1;
        }
        return Math.round((1 + f3) * f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.a, ((e) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return B.j.h(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
