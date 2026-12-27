package p030l;

/* JADX INFO: renamed from: l.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0393v {
    public double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f5324b;

    public C0393v(double d2, double d3) {
        this.a = d2;
        this.f5324b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0393v)) {
            return false;
        }
        C0393v c0393v = (C0393v) obj;
        return Double.compare(this.a, c0393v.a) == 0 && Double.compare(this.f5324b, c0393v.f5324b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f5324b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.a + ", _imaginary=" + this.f5324b + ')';
    }
}
