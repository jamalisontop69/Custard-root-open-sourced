package p006c0;

import S1.a;
import p008d0.c;
import p008d0.d;
import p008d0.g;
import p008d0.h;
import p008d0.j;
import p021i.q;

/* JADX INFO: renamed from: c0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0316s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4444b = I.d(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f4445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f4446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f4447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f4448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f4449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f4450h = 0;
    public final long a;

    static {
        I.d(4282664004L);
        I.d(4287137928L);
        I.d(4291611852L);
        f4445c = I.d(4294967295L);
        f4446d = I.d(4294901760L);
        I.d(4278255360L);
        f4447e = I.d(4278190335L);
        I.d(4294967040L);
        I.d(4278255615L);
        I.d(4294902015L);
        f4448f = I.c(0);
        f4449g = I.b(0.0f, 0.0f, 0.0f, 0.0f, d.f4523s);
    }

    public /* synthetic */ C0316s(long j2) {
        this.a = j2;
    }

    public static final long a(long j2, c cVar) {
        g gVarE;
        c cVarF = f(j2);
        int i2 = cVarF.f4506c;
        int i3 = cVar.f4506c;
        if ((i2 | i3) < 0) {
            gVarE = j.e(cVarF, cVar, 0);
        } else {
            q qVar = h.a;
            int i4 = i2 | (i3 << 6);
            Object objF = qVar.f(i4);
            if (objF == null) {
                objF = j.e(cVarF, cVar, 0);
                qVar.i(i4, objF);
            }
            gVarE = (g) objF;
        }
        return gVarE.a(j2);
    }

    public static long b(float f2, long j2) {
        return I.b(h(j2), g(j2), e(j2), f2, f(j2));
    }

    public static final boolean c(long j2, long j3) {
        return j2 == j3;
    }

    public static final float d(long j2) {
        float fX;
        float f2;
        if ((63 & j2) == 0) {
            fX = (float) a.X((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fX = (float) a.X((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fX / f2;
    }

    public static final float e(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) a.X((j2 >>> 32) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - x.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final c f(long j2) {
        float[] fArr = d.a;
        return d.f4525u[(int) (j2 & 63)];
    }

    public static final float g(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) a.X((j2 >>> 40) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - x.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) a.X((j2 >>> 48) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - x.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j2) {
        return "Color(" + h(j2) + ", " + g(j2) + ", " + e(j2) + ", " + d(j2) + ", " + f(j2).a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0316s) {
            return this.a == ((C0316s) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
