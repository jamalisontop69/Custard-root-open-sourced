package p027k;

import O0.b;

/* JADX INFO: loaded from: classes.dex */
public final class L {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5021b;

    public L(float f2, b bVar) {
        this.a = f2;
        float fG = bVar.g();
        float f3 = M.a;
        this.f5021b = fG * 386.0878f * 160.0f * 0.84f;
    }

    public final K a(float f2) {
        double dB = b(f2);
        double d2 = M.a;
        double d3 = d2 - 1.0d;
        return new K(f2, (float) (Math.exp((d2 / d3) * dB) * ((double) (this.a * this.f5021b))), (long) (Math.exp(dB / d3) * 1000.0d));
    }

    public final double b(float f2) {
        float[] fArr = AbstractC0356b.a;
        return Math.log(((double) (Math.abs(f2) * 0.35f)) / ((double) (this.a * this.f5021b)));
    }
}
