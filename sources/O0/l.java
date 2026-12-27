package O0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements P0.a {
    public final float a;

    public l(float f2) {
        this.a = f2;
    }

    @Override // P0.a
    public final float a(float f2) {
        return f2 * this.a;
    }

    @Override // P0.a
    public final float b(float f2) {
        return f2 / this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.a, ((l) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return B.j.h(new StringBuilder("LinearFontScaleConverter(fontScale="), this.a, ')');
    }
}
