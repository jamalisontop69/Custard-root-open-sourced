package p006c0;

import H0.a;
import M1.C0183q;
import O0.i;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import p003b0.d;
import p003b0.e;
import p008d0.b;
import p008d0.c;
import p008d0.l;
import p008d0.m;
import p008d0.q;
import p010e0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {
    public static final a a = new a(15, false);

    public static final RectF A(d dVar) {
        return new RectF(dVar.a, dVar.f4366b, dVar.f4367c, dVar.f4368d);
    }

    public static final int B(long j2) {
        float[] fArr = p008d0.d.a;
        return (int) (C0316s.a(j2, p008d0.d.f4508c) >>> 32);
    }

    public static final Bitmap.Config C(int i2) {
        if (A.a(i2, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if (A.a(i2, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if (A.a(i2, 2)) {
            return Bitmap.Config.RGB_565;
        }
        if (A.a(i2, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return A.a(i2, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final d D(RectF rectF) {
        return new d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int E(float f2, float[] fArr, int i2) {
        float f3 = 0.0f;
        if (f2 >= 0.0f) {
            f3 = 1.0f;
            if (f2 > 1.0f) {
                if (f2 <= 1.0000008f) {
                    f2 = f3;
                } else {
                    f2 = Float.NaN;
                }
            }
        } else if (f2 >= -8.34465E-7f) {
            f2 = f3;
        } else {
            f2 = Float.NaN;
        }
        fArr[i2] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    public static final C0300b a(C0304f c0304f) {
        Canvas canvas = AbstractC0301c.a;
        C0300b c0300b = new C0300b();
        c0300b.a = new Canvas(k(c0304f));
        return c0300b;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
  0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long b(float f2, float f3, float f4, float f5, c cVar) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f6;
        int i20 = 31;
        if (cVar.c()) {
            float f7 = f5 < 0.0f ? 0.0f : f5;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i21 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = i21 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
            f6 = f4 >= 0.0f ? f4 : 0.0f;
            long j2 = ((long) (i23 | ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i24 = C0316s.f4450h;
            return j2;
        }
        int i25 = b.f4504e;
        if (((int) (cVar.f4505b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i26 = cVar.f4506c;
        if (i26 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = cVar.b(0);
        float fA3 = cVar.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        if (i28 == 255) {
            i3 = i29 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i28 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i30 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i30) + 1) | (i27 << 15);
                    } else {
                        i3 = i30;
                    }
                    short s2 = (short) i4;
                    fB = cVar.b(1);
                    fA = cVar.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                fB2 = cVar.b(2);
                                fA2 = cVar.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    if (i15 != 0) {
                                        i17 = 512;
                                    } else {
                                        i17 = 0;
                                    }
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i20 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i17 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                            } else {
                                                i20 = i16;
                                            }
                                        } else if (i16 >= -10) {
                                            i19 = (i15 | 8388608) >> (1 - i16);
                                            if ((i19 & 4096) != 0) {
                                                i19 += 8192;
                                            }
                                            i17 = i19 >> 13;
                                            i20 = 0;
                                        } else {
                                            i20 = 0;
                                        }
                                        i18 = (i13 << 15) | (i20 << 10) | i17;
                                    }
                                    i17 = 0;
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                }
                                short s4 = (short) i18;
                                f6 = f5 >= 0.0f ? f5 : 0.0f;
                                long j3 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) s4) & 65535) << 16) | (((long) i26) & 63);
                                int i31 = C0316s.f4450h;
                                return j3;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                            } else {
                                i10 = 0;
                            }
                            i8 = 0;
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s5 = (short) i11;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s6 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j4 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) s6) & 65535) << 16) | (((long) i26) & 63);
                    int i32 = C0316s.f4450h;
                    return j4;
                }
                if (i2 >= -10) {
                    int i33 = (i29 | 8388608) >> (1 - i2);
                    if ((i33 & 4096) != 0) {
                        i33 += 8192;
                    }
                    i3 = i33 >> 13;
                } else {
                    i3 = 0;
                }
                i2 = 0;
            }
        }
        i4 = i3 | (i27 << 15) | (i2 << 10);
        short s7 = (short) i4;
        fB = cVar.b(1);
        fA = cVar.a(1);
        if (f3 >= fB) {
            fB = f3;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s8 = (short) i11;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s9 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j5 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s7) & 65535) << 48) | ((((long) s8) & 65535) << 32) | ((((long) s9) & 65535) << 16) | (((long) i26) & 63);
                    int i34 = C0316s.f4450h;
                    return j5;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                } else {
                    i10 = 0;
                }
                i8 = 0;
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s10 = (short) i11;
        fB2 = cVar.b(2);
        fA2 = cVar.a(2);
        if (f4 >= fB2) {
            fB2 = f4;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            if (i15 != 0) {
                i17 = 512;
            } else {
                i17 = 0;
            }
            i18 = (i13 << 15) | (i20 << 10) | i17;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i20 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i20 = i16;
                    }
                } else if (i16 >= -10) {
                    i19 = (i15 | 8388608) >> (1 - i16);
                    if ((i19 & 4096) != 0) {
                        i19 += 8192;
                    }
                    i17 = i19 >> 13;
                    i20 = 0;
                } else {
                    i20 = 0;
                }
                i18 = (i13 << 15) | (i20 << 10) | i17;
            }
            i17 = 0;
            i18 = (i13 << 15) | (i20 << 10) | i17;
        }
        short s11 = (short) i18;
        if (f5 >= 0.0f) {
        }
        long j6 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s7) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((((long) s11) & 65535) << 16) | (((long) i26) & 63);
        int i35 = C0316s.f4450h;
        return j6;
    }

    public static final long c(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = C0316s.f4450h;
        return j2;
    }

    public static final long d(long j2) {
        long j3 = j2 << 32;
        int i2 = C0316s.f4450h;
        return j3;
    }

    public static long e(int i2, int i3, int i4) {
        return c(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static C0304f f(int i2, int i3, int i4) {
        q qVar = p008d0.d.f4508c;
        C(i4);
        return new C0304f(AbstractC0309k.b(i2, i3, i4, true, qVar));
    }

    public static final C0305g g() {
        return new C0305g(new Paint(7));
    }

    public static final C0307i h() {
        return new C0307i(new Path());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long i(float f2, float f3, float f4, float f5, c cVar) {
        int i2;
        int i3;
        int i4;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 31;
        if (cVar.c()) {
            long j2 = ((long) ((((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f4) + 0.5f)))) << 32;
            int i20 = C0316s.f4450h;
            return j2;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
        int i21 = iFloatToRawIntBits3 >>> 31;
        int i22 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i23 = iFloatToRawIntBits3 & 8388607;
        int i24 = 0;
        if (i22 == 255) {
            i3 = i23 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i22 - 112;
            if (i2 >= 31) {
                i3 = 0;
                i2 = 49;
            } else {
                if (i2 > 0) {
                    int i25 = i23 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i25) + 1) | (i21 << 15);
                    } else {
                        i3 = i25;
                    }
                    short s2 = (short) i4;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i10 = 0;
                            i8 = 49;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i24 = i15 == 0 ? 0 : 512;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i19 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i24 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                            } else {
                                                i19 = i16;
                                            }
                                            long jMax = ((((long) s3) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                                            int i26 = C0316s.f4450h;
                                            return jMax;
                                        }
                                        if (i16 >= -10) {
                                            i18 = (i15 | 8388608) >> (1 - i16);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i24 = i18 >> 13;
                                            i19 = 0;
                                        } else {
                                            i19 = 0;
                                        }
                                    }
                                }
                                i17 = (i19 << 10) | (i13 << 15) | i24;
                                long jMax2 = ((((long) s3) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                                int i27 = C0316s.f4450h;
                                return jMax2;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s4 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i24 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i19 = 49;
                        } else {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i19 = i16;
                                }
                                long jMax3 = ((((long) s4) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                                int i28 = C0316s.f4450h;
                                return jMax3;
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i24 = i18 >> 13;
                                i19 = 0;
                            } else {
                                i19 = 0;
                            }
                        }
                    }
                    i17 = (i19 << 10) | (i13 << 15) | i24;
                    long jMax4 = ((((long) s4) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                    int i29 = C0316s.f4450h;
                    return jMax4;
                }
                if (i2 >= -10) {
                    int i30 = (i23 | 8388608) >> (1 - i2);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i3 = i30 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i21 << 15) | (i2 << 10);
        short s5 = (short) i4;
        iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i10 = 0;
                i8 = 49;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s6 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i24 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i19 = 49;
                        } else {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i19 = i16;
                                }
                                long jMax5 = ((((long) s6) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                                int i210 = C0316s.f4450h;
                                return jMax5;
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i24 = i18 >> 13;
                                i19 = 0;
                            } else {
                                i19 = 0;
                            }
                        }
                    }
                    i17 = (i19 << 10) | (i13 << 15) | i24;
                    long jMax6 = ((((long) s6) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                    int i211 = C0316s.f4450h;
                    return jMax6;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s7 = (short) i11;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i24 = i15 == 0 ? 0 : 512;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i19 = 49;
            } else {
                if (i16 <= 0) {
                    i24 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                    } else {
                        i19 = i16;
                    }
                    long jMax7 = ((((long) s7) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
                    int i212 = C0316s.f4450h;
                    return jMax7;
                }
                if (i16 >= -10) {
                    i18 = (i15 | 8388608) >> (1 - i16);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i24 = i18 >> 13;
                    i19 = 0;
                } else {
                    i19 = 0;
                }
            }
        }
        i17 = (i19 << 10) | (i13 << 15) | i24;
        long jMax8 = ((((long) s7) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f4506c) & 63);
        int i213 = C0316s.f4450h;
        return jMax8;
    }

    public static final float j(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final Bitmap k(C0304f c0304f) {
        if (c0304f instanceof C0304f) {
            return c0304f.a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long l(long j2, long j3) {
        float f2;
        float f3;
        long jA = C0316s.a(j2, C0316s.f(j3));
        float fD = C0316s.d(j3);
        float fD2 = C0316s.d(jA);
        float f4 = 1.0f - fD2;
        float f5 = (fD * f4) + fD2;
        float fH = C0316s.h(jA);
        float fH2 = C0316s.h(j3);
        float f6 = 0.0f;
        if (f5 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fH2 * fD) * f4) + (fH * fD2)) / f5;
        }
        float fG = C0316s.g(jA);
        float fG2 = C0316s.g(j3);
        if (f5 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((fG2 * fD) * f4) + (fG * fD2)) / f5;
        }
        float fE = C0316s.e(jA);
        float fE2 = C0316s.e(j3);
        if (f5 != 0.0f) {
            f6 = (((fE2 * fD) * f4) + (fE * fD2)) / f5;
        }
        return i(f2, f3, f6, f5, C0316s.f(j3));
    }

    public static void m(p010e0.d dVar, F f2, long j2) {
        G g2;
        g gVar = g.a;
        if (f2 instanceof D) {
            d dVar2 = ((D) f2).a;
            dVar.r0(j2, S1.b.v(dVar2.a, dVar2.f4366b), S1.b.y(dVar2.d(), dVar2.c()), 1.0f, gVar, null, 3);
            return;
        }
        if (f2 instanceof E) {
            E e2 = (E) f2;
            g2 = e2.f4385b;
            if (g2 == null) {
                e eVar = e2.a;
                float fB = p003b0.a.b(eVar.f4375h);
                dVar.v0(j2, S1.b.v(eVar.a, eVar.f4369b), S1.b.y(eVar.b(), eVar.a()), S1.b.m(fB, fB), gVar, 1.0f, null, 3);
                return;
            }
        } else {
            if (!(f2 instanceof C)) {
                throw new C0183q();
            }
            g2 = ((C) f2).a;
        }
        dVar.p(g2, j2, 1.0f, gVar, null, 3);
    }

    public static final boolean n(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean o(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean p(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean q(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean r(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean s(int i2, int i3) {
        return i2 == i3;
    }

    public static final long t(long j2, long j3, float f2) {
        l lVar = p008d0.d.f4524t;
        long jA = C0316s.a(j2, lVar);
        long jA2 = C0316s.a(j3, lVar);
        float fD = C0316s.d(jA);
        float fH = C0316s.h(jA);
        float fG = C0316s.g(jA);
        float fE = C0316s.e(jA);
        float fD2 = C0316s.d(jA2);
        float fH2 = C0316s.h(jA2);
        float fG2 = C0316s.g(jA2);
        float fE2 = C0316s.e(jA2);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return C0316s.a(i(H1.a.K(fH, fH2, f2), H1.a.K(fG, fG2, f2), H1.a.K(fE, fE2, f2), H1.a.K(fD, fD2, f2), lVar), C0316s.f(j3));
    }

    public static final float u(long j2) {
        c cVarF = C0316s.f(j2);
        if (!b.a(cVarF.f4505b, b.a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) b.b(cVarF.f4505b)));
        }
        double dH = C0316s.h(j2);
        m mVar = ((q) cVarF).p;
        double dA = mVar.a(dH);
        float fA = (float) ((mVar.a(C0316s.e(j2)) * 0.0722d) + (mVar.a(C0316s.g(j2)) * 0.7152d) + (dA * 0.2126d));
        if (fA < 0.0f) {
            fA = 0.0f;
        }
        if (fA > 1.0f) {
            return 1.0f;
        }
        return fA;
    }

    public static final void v(Matrix matrix, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[12];
        float f12 = fArr[13];
        float f13 = fArr[15];
        fArr[0] = f2;
        fArr[1] = f6;
        fArr[2] = f11;
        fArr[3] = f3;
        fArr[4] = f7;
        fArr[5] = f12;
        fArr[6] = f5;
        fArr[7] = f9;
        fArr[8] = f13;
        matrix.setValues(fArr);
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
        fArr[8] = f10;
    }

    public static final void w(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static final BlendMode x(int i2) {
        if (n(i2, 0)) {
            return BlendMode.CLEAR;
        }
        if (n(i2, 1)) {
            return BlendMode.SRC;
        }
        if (n(i2, 2)) {
            return BlendMode.DST;
        }
        if (n(i2, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (n(i2, 4)) {
            return BlendMode.DST_OVER;
        }
        if (n(i2, 5)) {
            return BlendMode.SRC_IN;
        }
        if (n(i2, 6)) {
            return BlendMode.DST_IN;
        }
        if (n(i2, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (n(i2, 8)) {
            return BlendMode.DST_OUT;
        }
        if (n(i2, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (n(i2, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (n(i2, 11)) {
            return BlendMode.XOR;
        }
        if (n(i2, 12)) {
            return BlendMode.PLUS;
        }
        if (n(i2, 13)) {
            return BlendMode.MODULATE;
        }
        if (n(i2, 14)) {
            return BlendMode.SCREEN;
        }
        if (n(i2, 15)) {
            return BlendMode.OVERLAY;
        }
        if (n(i2, 16)) {
            return BlendMode.DARKEN;
        }
        if (n(i2, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (n(i2, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (n(i2, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (n(i2, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (n(i2, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (n(i2, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (n(i2, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (n(i2, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (n(i2, 25)) {
            return BlendMode.HUE;
        }
        if (n(i2, 26)) {
            return BlendMode.SATURATION;
        }
        if (n(i2, 27)) {
            return BlendMode.COLOR;
        }
        return n(i2, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final Rect y(i iVar) {
        return new Rect(iVar.a, iVar.f2385b, iVar.f2386c, iVar.f2387d);
    }

    public static final Rect z(d dVar) {
        return new Rect((int) dVar.a, (int) dVar.f4366b, (int) dVar.f4367c, (int) dVar.f4368d);
    }
}
