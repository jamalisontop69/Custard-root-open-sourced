package p008d0;

import p006c0.I;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i2, int i3, long j2, String str) {
        super(str, j2, i2);
        this.f4536d = i3;
    }

    @Override // p008d0.c
    public final float a(int i2) {
        switch (this.f4536d) {
            case 0:
                return i2 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // p008d0.c
    public final float b(int i2) {
        switch (this.f4536d) {
            case 0:
                return i2 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // p008d0.c
    public final long d(float f2, float f3, float f4) {
        switch (this.f4536d) {
            case 0:
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                if (f3 < -128.0f) {
                    f3 = -128.0f;
                }
                if (f3 > 128.0f) {
                    f3 = 128.0f;
                }
                float f5 = (f2 + 16.0f) / 116.0f;
                float f6 = (f3 * 0.002f) + f5;
                float f7 = f6 > 0.20689656f ? f6 * f6 * f6 : (f6 - 0.13793103f) * 0.12841855f;
                float f8 = f5 > 0.20689656f ? f5 * f5 * f5 : (f5 - 0.13793103f) * 0.12841855f;
                float[] fArr = j.f4535e;
                return (((long) Float.floatToRawIntBits(f7 * fArr[0])) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f8 * fArr[1])));
            default:
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3 <= 2.0f ? f3 : 2.0f)) & 4294967295L);
        }
    }

    @Override // p008d0.c
    public final float e(float f2, float f3, float f4) {
        switch (this.f4536d) {
            case 0:
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                if (f4 < -128.0f) {
                    f4 = -128.0f;
                }
                if (f4 > 128.0f) {
                    f4 = 128.0f;
                }
                float f5 = ((f2 + 16.0f) / 116.0f) - (f4 * 0.005f);
                return (f5 > 0.20689656f ? f5 * f5 * f5 : 0.12841855f * (f5 - 0.13793103f)) * j.f4535e[2];
            default:
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                if (f4 > 2.0f) {
                    return 2.0f;
                }
                return f4;
        }
    }

    @Override // p008d0.c
    public final long f(float f2, float f3, float f4, float f5, c cVar) {
        switch (this.f4536d) {
            case 0:
                float[] fArr = j.f4535e;
                float f6 = f2 / fArr[0];
                float f7 = f3 / fArr[1];
                float f8 = f4 / fArr[2];
                float fCbrt = f6 > 0.008856452f ? (float) Math.cbrt(f6) : (f6 * 7.787037f) + 0.13793103f;
                float fCbrt2 = f7 > 0.008856452f ? (float) Math.cbrt(f7) : (f7 * 7.787037f) + 0.13793103f;
                float fCbrt3 = f8 > 0.008856452f ? (float) Math.cbrt(f8) : (f8 * 7.787037f) + 0.13793103f;
                float f9 = (116.0f * fCbrt2) - 16.0f;
                float f10 = (fCbrt - fCbrt2) * 500.0f;
                float f11 = (fCbrt2 - fCbrt3) * 200.0f;
                if (f9 < 0.0f) {
                    f9 = 0.0f;
                }
                if (f9 > 100.0f) {
                    f9 = 100.0f;
                }
                if (f10 < -128.0f) {
                    f10 = -128.0f;
                }
                if (f10 > 128.0f) {
                    f10 = 128.0f;
                }
                if (f11 < -128.0f) {
                    f11 = -128.0f;
                }
                return I.b(f9, f10, f11 <= 128.0f ? f11 : 128.0f, f5, cVar);
            default:
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                if (f3 > 2.0f) {
                    f3 = 2.0f;
                }
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                return I.b(f2, f3, f4 <= 2.0f ? f4 : 2.0f, f5, cVar);
        }
    }
}
