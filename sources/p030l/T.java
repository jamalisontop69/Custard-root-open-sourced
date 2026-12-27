package p030l;

/* JADX INFO: loaded from: classes.dex */
public final class T {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f5137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f5140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f5141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5142g;

    public final long a(float f2, float f3, long j2) {
        double dCos;
        double dExp;
        if (!this.f5138c) {
            if (this.a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f4 = this.f5142g;
            double d2 = f4;
            double d3 = d2 * d2;
            if (f4 > 1.0f) {
                double d4 = this.f5137b;
                double d5 = d3 - ((double) 1);
                this.f5139d = (Math.sqrt(d5) * d4) + (((double) (-f4)) * d4);
                double d6 = -this.f5142g;
                double d7 = this.f5137b;
                this.f5140e = (d6 * d7) - (Math.sqrt(d5) * d7);
            } else if (f4 >= 0.0f && f4 < 1.0f) {
                this.f5141f = Math.sqrt(((double) 1) - d3) * this.f5137b;
            }
            this.f5138c = true;
        }
        float f5 = f2 - this.a;
        double d8 = j2 / 1000.0d;
        float f6 = this.f5142g;
        if (f6 > 1.0f) {
            double d9 = f5;
            double d10 = this.f5140e;
            double d11 = f3;
            double d12 = this.f5139d;
            double d13 = d9 - (((d10 * d9) - d11) / (d10 - d12));
            double d14 = ((d9 * d10) - d11) / (d10 - d12);
            dExp = (Math.exp(this.f5139d * d8) * d14) + (Math.exp(d10 * d8) * d13);
            double d15 = this.f5140e;
            double dExp2 = Math.exp(d15 * d8) * d13 * d15;
            double d16 = this.f5139d;
            dCos = (Math.exp(d16 * d8) * d14 * d16) + dExp2;
        } else if (f6 == 1.0f) {
            double d17 = this.f5137b;
            double d18 = f5;
            double d19 = (d17 * d18) + ((double) f3);
            double d20 = (d19 * d8) + d18;
            dExp = Math.exp((-d17) * d8) * d20;
            double dExp3 = Math.exp((-this.f5137b) * d8) * d20;
            double d21 = this.f5137b;
            dCos = (Math.exp((-d21) * d8) * d19) + (dExp3 * (-d21));
        } else {
            double d22 = ((double) 1) / this.f5141f;
            double d23 = this.f5137b;
            double d24 = f5;
            double d25 = ((((double) f6) * d23 * d24) + ((double) f3)) * d22;
            double dExp4 = Math.exp(((double) (-f6)) * d23 * d8) * ((Math.sin(this.f5141f * d8) * d25) + (Math.cos(this.f5141f * d8) * d24));
            double d26 = this.f5137b;
            float f7 = this.f5142g;
            double d27 = (-d26) * dExp4 * ((double) f7);
            double dExp5 = Math.exp(((double) (-f7)) * d26 * d8);
            double d28 = this.f5141f;
            double dSin = Math.sin(d28 * d8) * (-d28) * d24;
            double d29 = this.f5141f;
            dCos = (((Math.cos(d29 * d8) * d25 * d29) + dSin) * dExp5) + d27;
            dExp = dExp4;
        }
        return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp + ((double) this.a))) << 32);
    }
}
