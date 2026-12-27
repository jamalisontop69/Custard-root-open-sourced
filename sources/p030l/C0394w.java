package p030l;

import B.j;
import H1.a;
import p006c0.I;

/* JADX INFO: renamed from: l.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0394w implements A {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5340e;

    public C0394w(float f2, float f3, float f4) {
        int iE;
        this.a = f2;
        this.f5337b = f3;
        this.f5338c = f4;
        if (Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f2 + ", " + f3 + ", " + f4 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f5 = (f3 - 0.0f) * 3.0f;
        float f6 = (1.0f - f3) * 3.0f;
        double d2 = f5;
        double d3 = f6;
        double d4 = 0.0f;
        double d5 = d3 * 2.0d;
        double d6 = (d2 - d5) + d4;
        if (d6 == 0.0d) {
            iE = d3 == d4 ? 0 : I.E((float) ((d5 - d4) / (d5 - (d4 * 2.0d))), fArr, 0);
        } else {
            double d7 = -Math.sqrt((d3 * d3) - (d4 * d2));
            double d8 = (-d2) + d3;
            int iE2 = I.E((float) ((-(d7 + d8)) / d6), fArr, 0);
            iE = I.E((float) ((d7 - d8) / d6), fArr, iE2) + iE2;
            if (iE > 1) {
                float f7 = fArr[0];
                float f8 = fArr[1];
                if (f7 > f8) {
                    fArr[0] = f8;
                    fArr[1] = f7;
                } else if (f7 == f8) {
                    iE--;
                }
            }
        }
        float f9 = (f6 - f5) * 2.0f;
        int iE3 = I.E((-f9) / (((0.0f - f6) * 2.0f) - f9), fArr, iE) + iE;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i2 = 0; i2 < iE3; i2++) {
            float f10 = fArr[i2];
            float f11 = (((((((((f3 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f10) + (((1.0f - (f3 * 2.0f)) + 0.0f) * 3.0f)) * f10) + f5) * f10) + 0.0f;
            fMin = Math.min(fMin, f11);
            fMax = Math.max(fMax, f11);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.f5339d = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.f5340e = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // p030l.A
    public final float b(float f2) {
        float fS;
        float fCos;
        if (f2 <= 0.0f || f2 >= 1.0f) {
            return f2;
        }
        float f3 = 0.0f - f2;
        float f4 = this.a;
        float f5 = f4 - f2;
        float f6 = this.f5338c;
        float f7 = f6 - f2;
        double d2 = f3;
        double d3 = ((d2 - (((double) f5) * 2.0d)) + ((double) f7)) * 3.0d;
        double d4 = ((double) (f5 - f3)) * 3.0d;
        double d5 = (((double) (f5 - f7)) * 3.0d) + ((double) (-f3)) + ((double) (1.0f - f2));
        float f8 = Float.NaN;
        if (Math.abs(d5 - 0.0d) >= 1.0E-7d) {
            double d6 = d3 / d5;
            double d7 = d4 / d5;
            double d8 = ((d7 * 3.0d) - (d6 * d6)) / 9.0d;
            double d9 = (((d2 / d5) * 27.0d) + ((((2.0d * d6) * d6) * d6) - ((9.0d * d6) * d7))) / 54.0d;
            double d10 = d8 * d8 * d8;
            double d11 = (d9 * d9) + d10;
            double d12 = d6 / 3.0d;
            if (d11 < 0.0d) {
                double dSqrt = Math.sqrt(-d10);
                double d13 = (-d9) / dSqrt;
                if (d13 < -1.0d) {
                    d13 = -1.0d;
                }
                if (d13 > 1.0d) {
                    d13 = 1.0d;
                }
                double dAcos = Math.acos(d13);
                double dS = a.s((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dS) - d12);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dS) - d12);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fS = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dS) - d12);
                        if (fS < 0.0f) {
                            if (fS >= -8.34465E-7f) {
                                fS = 0.0f;
                            }
                            f8 = fS;
                        } else {
                            if (fS > 1.0f) {
                                if (fS <= 1.0000008f) {
                                    fS = 1.0f;
                                }
                            }
                            f8 = fS;
                        }
                        fS = Float.NaN;
                        f8 = fS;
                    }
                }
                f8 = fCos;
            } else if (d11 == 0.0d) {
                float f9 = -a.s((float) d9);
                float f10 = (float) d12;
                float f11 = (f9 * 2.0f) - f10;
                if (f11 < 0.0f) {
                    if (f11 >= -8.34465E-7f) {
                        f11 = 0.0f;
                    } else {
                        f11 = Float.NaN;
                    }
                } else if (f11 > 1.0f) {
                    if (f11 <= 1.0000008f) {
                        f11 = 1.0f;
                    } else {
                        f11 = Float.NaN;
                    }
                }
                if (Float.isNaN(f11)) {
                    fS = (-f9) - f10;
                    if (fS < 0.0f) {
                        if (fS >= -8.34465E-7f) {
                            fS = 0.0f;
                        }
                        f8 = fS;
                    } else {
                        if (fS > 1.0f) {
                            if (fS <= 1.0000008f) {
                                fS = 1.0f;
                            }
                        }
                        f8 = fS;
                    }
                    fS = Float.NaN;
                    f8 = fS;
                } else {
                    f8 = f11;
                }
            } else {
                double dSqrt2 = Math.sqrt(d11);
                fS = (float) (((double) (a.s((float) ((-d9) + dSqrt2)) - a.s((float) (d9 + dSqrt2)))) - d12);
                if (fS < 0.0f) {
                    if (fS >= -8.34465E-7f) {
                        fS = 0.0f;
                    } else {
                        fS = Float.NaN;
                    }
                } else if (fS > 1.0f) {
                    if (fS <= 1.0000008f) {
                        fS = 1.0f;
                    } else {
                        fS = Float.NaN;
                    }
                }
                f8 = fS;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d4 * d4) - ((4.0d * d3) * d2));
            double d14 = d3 * 2.0d;
            fCos = (float) ((dSqrt3 - d4) / d14);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fS = (float) (((-d4) - dSqrt3) / d14);
                if (fS < 0.0f) {
                    if (fS >= -8.34465E-7f) {
                        fS = 0.0f;
                    }
                    f8 = fS;
                } else {
                    if (fS > 1.0f) {
                        if (fS <= 1.0000008f) {
                            fS = 1.0f;
                        }
                    }
                    f8 = fS;
                }
                fS = Float.NaN;
                f8 = fS;
            } else {
                f8 = fCos;
            }
        } else if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            fS = (float) ((-d2) / d4);
            if (fS < 0.0f) {
                if (fS >= -8.34465E-7f) {
                    fS = 0.0f;
                }
                f8 = fS;
            } else {
                if (fS > 1.0f) {
                    if (fS <= 1.0000008f) {
                        fS = 1.0f;
                    }
                }
                f8 = fS;
            }
            fS = Float.NaN;
            f8 = fS;
        }
        boolean zIsNaN = Float.isNaN(f8);
        float f12 = this.f5337b;
        if (!zIsNaN) {
            float f13 = ((((((f12 - 1.0f) + 0.33333334f) * f8) + (1.0f - (2.0f * f12))) * f8) + f12) * 3.0f * f8;
            float f14 = this.f5339d;
            if (f13 < f14) {
                f13 = f14;
            }
            float f15 = this.f5340e;
            return f13 > f15 ? f15 : f13;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f4 + ", " + f12 + ", " + f6 + ", 1.0) has no solution at " + f2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0394w) {
            C0394w c0394w = (C0394w) obj;
            if (this.a == c0394w.a && this.f5337b == c0394w.f5337b && this.f5338c == c0394w.f5338c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + j.a(this.f5338c, j.a(this.f5337b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.a + ", b=" + this.f5337b + ", c=" + this.f5338c + ", d=1.0)";
    }
}
