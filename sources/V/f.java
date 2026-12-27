package V;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final float a;

    public f(float f2) {
        this.a = f2;
    }

    public final int a(int i2, int i3) {
        return Math.round((1 + this.a) * ((i3 - i2) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.a, ((f) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return B.j.h(new StringBuilder("Vertical(bias="), this.a, ')');
    }
}
