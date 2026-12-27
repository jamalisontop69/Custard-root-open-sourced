package p008d0;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f4560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f4562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f4563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f4564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f4565g;

    public /* synthetic */ r(double d2, double d3, double d4, double d5, double d6) {
        this(d2, d3, d4, d5, d6, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.a, rVar.a) == 0 && Double.compare(this.f4560b, rVar.f4560b) == 0 && Double.compare(this.f4561c, rVar.f4561c) == 0 && Double.compare(this.f4562d, rVar.f4562d) == 0 && Double.compare(this.f4563e, rVar.f4563e) == 0 && Double.compare(this.f4564f, rVar.f4564f) == 0 && Double.compare(this.f4565g, rVar.f4565g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f4565g) + ((Double.hashCode(this.f4564f) + ((Double.hashCode(this.f4563e) + ((Double.hashCode(this.f4562d) + ((Double.hashCode(this.f4561c) + ((Double.hashCode(this.f4560b) + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.a + ", a=" + this.f4560b + ", b=" + this.f4561c + ", c=" + this.f4562d + ", d=" + this.f4563e + ", e=" + this.f4564f + ", f=" + this.f4565g + ')';
    }

    public r(double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.a = d2;
        this.f4560b = d3;
        this.f4561c = d4;
        this.f4562d = d5;
        this.f4563e = d6;
        this.f4564f = d7;
        this.f4565g = d8;
        if (Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d6 < 0.0d || d6 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d6);
        }
        if (d6 == 0.0d && (d3 == 0.0d || d2 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d6 >= 1.0d && d5 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d3 == 0.0d || d2 == 0.0d) && d5 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d5 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d3 < 0.0d || d2 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
