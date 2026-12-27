package p030l;

import H0.a;
import java.util.Arrays;

/* JADX INFO: renamed from: l.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static float[] f5305s;
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f5314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f5315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f5316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f5317m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f5318n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f5319o;
    public final float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5321r;

    public C0392u(int i2, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean z2;
        float f8 = f4;
        this.a = f2;
        this.f5306b = f3;
        this.f5307c = f8;
        this.f5308d = f5;
        this.f5309e = f6;
        this.f5310f = f7;
        float f9 = f6 - f8;
        float f10 = f7 - f5;
        int i3 = 1;
        boolean z3 = i2 == 1 || (i2 == 4 ? f10 > 0.0f : !(i2 != 5 || f10 >= 0.0f));
        this.f5320q = z3;
        float f11 = f3 - f2;
        float f12 = 1 / f11;
        this.f5315k = f12;
        boolean z4 = 3 == i2;
        if (z4 || Math.abs(f9) < 0.001f || Math.abs(f10) < 0.001f) {
            float fHypot = (float) Math.hypot(f10, f9);
            this.f5311g = fHypot;
            this.p = fHypot * f12;
            this.f5318n = f9 / f11;
            this.f5319o = f10 / f11;
            this.f5314j = new float[101];
            this.f5316l = Float.NaN;
            this.f5317m = Float.NaN;
            z2 = true;
        } else {
            this.f5314j = new float[101];
            this.f5316l = (z3 ? -1 : 1) * f9;
            this.f5317m = f10 * (z3 ? 1 : -1);
            this.f5318n = z3 ? f6 : f8;
            this.f5319o = z3 ? f5 : f7;
            float f13 = f5 - f7;
            int length = a.e().length;
            float fHypot2 = 0.0f;
            float f14 = 0.0f;
            float f15 = 0.0f;
            int i4 = 0;
            while (i4 < length) {
                double radians = (float) Math.toRadians((((double) i4) * 90.0d) / ((double) (a.e().length - i3)));
                float fSin = ((float) Math.sin(radians)) * f9;
                float fCos = ((float) Math.cos(radians)) * f13;
                if (i4 > 0) {
                    fHypot2 += (float) Math.hypot(fSin - f14, fCos - f15);
                    a.e()[i4] = fHypot2;
                }
                i4++;
                f13 = f13;
                f15 = fCos;
                f14 = fSin;
                i3 = 1;
            }
            this.f5311g = fHypot2;
            int length2 = a.e().length;
            for (int i5 = 0; i5 < length2; i5++) {
                float[] fArrE = a.e();
                fArrE[i5] = fArrE[i5] / fHypot2;
            }
            float[] fArr = this.f5314j;
            int length3 = fArr.length;
            for (int i6 = 0; i6 < length3; i6++) {
                float length4 = i6 / (fArr.length - 1);
                float[] fArrE2 = a.e();
                int iBinarySearch = Arrays.binarySearch(fArrE2, 0, fArrE2.length, length4);
                if (iBinarySearch >= 0) {
                    fArr[i6] = iBinarySearch / (a.e().length - 1);
                } else if (iBinarySearch == -1) {
                    fArr[i6] = 0.0f;
                } else {
                    int i7 = -iBinarySearch;
                    int i8 = i7 - 2;
                    fArr[i6] = (((length4 - a.e()[i8]) / (a.e()[i7 - 1] - a.e()[i8])) + i8) / (a.e().length - 1);
                }
            }
            this.p = this.f5311g * this.f5315k;
            z2 = z4;
        }
        this.f5321r = z2;
    }

    public final float a() {
        float f2 = this.f5316l * this.f5313i;
        float fHypot = this.p / ((float) Math.hypot(f2, (-this.f5317m) * this.f5312h));
        return this.f5320q ? (-f2) * fHypot : f2 * fHypot;
    }

    public final float b() {
        float f2 = this.f5316l * this.f5313i;
        float f3 = (-this.f5317m) * this.f5312h;
        float fHypot = this.p / ((float) Math.hypot(f2, f3));
        return this.f5320q ? (-f3) * fHypot : f3 * fHypot;
    }

    public final void c(float f2) {
        float f3 = (this.f5320q ? this.f5306b - f2 : f2 - this.a) * this.f5315k;
        float f4 = 0.0f;
        if (f3 > 0.0f) {
            f4 = 1.0f;
            if (f3 < 1.0f) {
                float[] fArr = this.f5314j;
                float length = f3 * (fArr.length - 1);
                int i2 = (int) length;
                float f5 = fArr[i2];
                f4 = ((fArr[i2 + 1] - f5) * (length - i2)) + f5;
            }
        }
        double d2 = f4 * 1.5707964f;
        this.f5312h = (float) Math.sin(d2);
        this.f5313i = (float) Math.cos(d2);
    }
}
