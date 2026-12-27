package p006c0;

import F1.j;
import S1.b;
import java.util.Arrays;
import p003b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class B {
    public final float[] a;

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long j2, float[] fArr) {
        float fD = c.d(j2);
        float fE = c.e(j2);
        float f2 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return b.v(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f2, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f2);
    }

    public static final void c(float[] fArr, p003b0.b bVar) {
        long jB = b(b.v(bVar.a, bVar.f4362b), fArr);
        long jB2 = b(b.v(bVar.a, bVar.f4364d), fArr);
        long jB3 = b(b.v(bVar.f4363c, bVar.f4362b), fArr);
        long jB4 = b(b.v(bVar.f4363c, bVar.f4364d), fArr);
        bVar.a = Math.min(Math.min(c.d(jB), c.d(jB2)), Math.min(c.d(jB3), c.d(jB4)));
        bVar.f4362b = Math.min(Math.min(c.e(jB), c.e(jB2)), Math.min(c.e(jB3), c.e(jB4)));
        bVar.f4363c = Math.max(Math.max(c.d(jB), c.d(jB2)), Math.max(c.d(jB3), c.d(jB4)));
        bVar.f4364d = Math.max(Math.max(c.e(jB), c.e(jB2)), Math.max(c.e(jB3), c.e(jB4)));
    }

    public static final void d(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                fArr[(i3 * 4) + i2] = i2 == i3 ? 1.0f : 0.0f;
                i3++;
            }
            i2++;
        }
    }

    public static final void e(float[] fArr, float f2) {
        double d2 = (((double) f2) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f3 = fArr[0];
        float f4 = fArr[4];
        float f5 = (fSin * f4) + (fCos * f3);
        float f6 = -fSin;
        float f7 = (f4 * fCos) + (f3 * f6);
        float f8 = fArr[1];
        float f9 = fArr[5];
        float f10 = (fSin * f9) + (fCos * f8);
        float f11 = (f9 * fCos) + (f8 * f6);
        float f12 = fArr[2];
        float f13 = fArr[6];
        float f14 = (fSin * f13) + (fCos * f12);
        float f15 = (f13 * fCos) + (f12 * f6);
        float f16 = fArr[3];
        float f17 = fArr[7];
        float f18 = (fSin * f17) + (fCos * f16);
        fArr[0] = f5;
        fArr[1] = f10;
        fArr[2] = f14;
        fArr[3] = f18;
        fArr[4] = f7;
        fArr[5] = f11;
        fArr[6] = f15;
        fArr[7] = (fCos * f17) + (f6 * f16);
    }

    public static final void f(float[] fArr, float f2, float f3, float f4) {
        fArr[0] = fArr[0] * f2;
        fArr[1] = fArr[1] * f2;
        fArr[2] = fArr[2] * f2;
        fArr[3] = fArr[3] * f2;
        fArr[4] = fArr[4] * f3;
        fArr[5] = fArr[5] * f3;
        fArr[6] = fArr[6] * f3;
        fArr[7] = fArr[7] * f3;
        fArr[8] = fArr[8] * f4;
        fArr[9] = fArr[9] * f4;
        fArr[10] = fArr[10] * f4;
        fArr[11] = fArr[11] * f4;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float fJ = I.j(fArr, 0, fArr2, 0);
        float fJ2 = I.j(fArr, 0, fArr2, 1);
        float fJ3 = I.j(fArr, 0, fArr2, 2);
        float fJ4 = I.j(fArr, 0, fArr2, 3);
        float fJ5 = I.j(fArr, 1, fArr2, 0);
        float fJ6 = I.j(fArr, 1, fArr2, 1);
        float fJ7 = I.j(fArr, 1, fArr2, 2);
        float fJ8 = I.j(fArr, 1, fArr2, 3);
        float fJ9 = I.j(fArr, 2, fArr2, 0);
        float fJ10 = I.j(fArr, 2, fArr2, 1);
        float fJ11 = I.j(fArr, 2, fArr2, 2);
        float fJ12 = I.j(fArr, 2, fArr2, 3);
        float fJ13 = I.j(fArr, 3, fArr2, 0);
        float fJ14 = I.j(fArr, 3, fArr2, 1);
        float fJ15 = I.j(fArr, 3, fArr2, 2);
        float fJ16 = I.j(fArr, 3, fArr2, 3);
        fArr[0] = fJ;
        fArr[1] = fJ2;
        fArr[2] = fJ3;
        fArr[3] = fJ4;
        fArr[4] = fJ5;
        fArr[5] = fJ6;
        fArr[6] = fJ7;
        fArr[7] = fJ8;
        fArr[8] = fJ9;
        fArr[9] = fJ10;
        fArr[10] = fJ11;
        fArr[11] = fJ12;
        fArr[12] = fJ13;
        fArr[13] = fJ14;
        fArr[14] = fJ15;
        fArr[15] = fJ16;
    }

    public static final void h(float[] fArr, float f2, float f3, float f4) {
        float f5 = (fArr[8] * f4) + (fArr[4] * f3) + (fArr[0] * f2) + fArr[12];
        float f6 = (fArr[9] * f4) + (fArr[5] * f3) + (fArr[1] * f2) + fArr[13];
        float f7 = (fArr[10] * f4) + (fArr[6] * f3) + (fArr[2] * f2) + fArr[14];
        float f8 = (fArr[11] * f4) + (fArr[7] * f3) + (fArr[3] * f2) + fArr[15];
        fArr[12] = f5;
        fArr[13] = f6;
        fArr[14] = f7;
        fArr[15] = f8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            return j.a(this.a, ((B) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return L1.j.S(sb.toString());
    }
}
