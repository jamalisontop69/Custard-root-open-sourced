package p030l;

import A.F;
import C.r;
import F1.j;
import p021i.p;
import p021i.q;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements r0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f5325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f5326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A f5328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f5329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float[] f5330m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AbstractC0390s f5331n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AbstractC0390s f5332o;
    public AbstractC0390s p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AbstractC0390s f5333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f5334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float[] f5335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public F f5336t;

    public v0(p pVar, q qVar, int i2, r rVar) {
        this.f5325h = pVar;
        this.f5326i = qVar;
        this.f5327j = i2;
        this.f5328k = rVar;
    }

    public final int c(int i2) {
        int i3;
        p pVar = this.f5325h;
        int i4 = pVar.f4926b;
        if (i4 < 0) {
            throw new IllegalArgumentException("fromIndex(0) > toIndex(" + i4 + ')');
        }
        int i5 = i4 - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int iC = pVar.c(i3);
                if (iC >= i2) {
                    if (iC <= i2) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = -(i6 + 1);
                break;
            }
        }
        return i3 < -1 ? -(i3 + 2) : i3;
    }

    public final float e(int i2, int i3, boolean z2) {
        A a;
        float f2;
        p pVar = this.f5325h;
        if (i2 >= pVar.f4926b - 1) {
            f2 = i3;
        } else {
            int iC = pVar.c(i2);
            int iC2 = pVar.c(i2 + 1);
            if (i3 != iC) {
                int i4 = iC2 - iC;
                u0 u0Var = (u0) this.f5326i.f(iC);
                if (u0Var == null || (a = u0Var.f5322b) == null) {
                    a = this.f5328k;
                }
                float f3 = i4;
                float fB = a.b((i3 - iC) / f3);
                return z2 ? fB : ((f3 * fB) + iC) / 1000;
            }
            f2 = iC;
        }
        return f2 / 1000;
    }

    public final void f(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        float[] fArr;
        float[] fArr2;
        boolean z2 = this.f5336t != null;
        AbstractC0390s abstractC0390s4 = this.f5331n;
        q qVar = this.f5326i;
        p pVar = this.f5325h;
        if (abstractC0390s4 == null) {
            this.f5331n = abstractC0390s.c();
            this.f5332o = abstractC0390s3.c();
            int i2 = pVar.f4926b;
            float[] fArr3 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr3[i3] = pVar.c(i3) / 1000;
            }
            this.f5330m = fArr3;
            int i4 = pVar.f4926b;
            int[] iArr = new int[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                u0 u0Var = (u0) qVar.f(pVar.c(i5));
                int i6 = u0Var != null ? u0Var.f5323c : 0;
                if (i6 != 0) {
                    z2 = true;
                }
                iArr[i5] = i6;
            }
            this.f5329l = iArr;
        }
        if (z2) {
            if (this.f5336t != null) {
                AbstractC0390s abstractC0390s5 = this.p;
                if (abstractC0390s5 == null) {
                    j.h("lastInitialValue");
                    throw null;
                }
                if (abstractC0390s5.equals(abstractC0390s)) {
                    AbstractC0390s abstractC0390s6 = this.f5333q;
                    if (abstractC0390s6 == null) {
                        j.h("lastTargetValue");
                        throw null;
                    }
                    if (abstractC0390s6.equals(abstractC0390s2)) {
                        return;
                    }
                }
            }
            this.p = abstractC0390s;
            this.f5333q = abstractC0390s2;
            int iB = abstractC0390s.b() + (abstractC0390s.b() % 2);
            this.f5334r = new float[iB];
            this.f5335s = new float[iB];
            int i7 = pVar.f4926b;
            float[][] fArr4 = new float[i7][];
            for (int i8 = 0; i8 < i7; i8++) {
                int iC = pVar.c(i8);
                if (iC != 0) {
                    if (iC != this.f5327j) {
                        fArr = new float[iB];
                        Object objF = qVar.f(iC);
                        j.b(objF);
                        u0 u0Var2 = (u0) objF;
                        for (int i9 = 0; i9 < iB; i9++) {
                            fArr[i9] = u0Var2.a.a(i9);
                        }
                    } else if (qVar.b(iC)) {
                        fArr = new float[iB];
                        Object objF2 = qVar.f(iC);
                        j.b(objF2);
                        u0 u0Var3 = (u0) objF2;
                        for (int i10 = 0; i10 < iB; i10++) {
                            fArr[i10] = u0Var3.a.a(i10);
                        }
                    } else {
                        fArr2 = new float[iB];
                        for (int i11 = 0; i11 < iB; i11++) {
                            fArr2[i11] = abstractC0390s2.a(i11);
                        }
                    }
                    fArr2 = fArr;
                } else if (qVar.b(iC)) {
                    fArr = new float[iB];
                    Object objF3 = qVar.f(iC);
                    j.b(objF3);
                    u0 u0Var4 = (u0) objF3;
                    for (int i12 = 0; i12 < iB; i12++) {
                        fArr[i12] = u0Var4.a.a(i12);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[iB];
                    for (int i13 = 0; i13 < iB; i13++) {
                        fArr2[i13] = abstractC0390s.a(i13);
                    }
                }
                fArr4[i8] = fArr2;
            }
            int[] iArr2 = this.f5329l;
            if (iArr2 == null) {
                j.h("modes");
                throw null;
            }
            float[] fArr5 = this.f5330m;
            if (fArr5 == null) {
                j.h("times");
                throw null;
            }
            this.f5336t = new F(iArr2, fArr5, fArr4);
        }
    }

    @Override // p030l.q0
    public final AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        int length;
        AbstractC0390s abstractC0390s4 = abstractC0390s;
        AbstractC0390s abstractC0390s5 = abstractC0390s2;
        int i2 = 1;
        int i3 = 0;
        int iU = (int) K1.j.u((j2 / 1000000) - ((long) 0), 0L, o());
        q qVar = this.f5326i;
        if (qVar.b(iU)) {
            Object objF = qVar.f(iU);
            j.b(objF);
            return ((u0) objF).a;
        }
        if (iU >= this.f5327j) {
            return abstractC0390s5;
        }
        if (iU <= 0) {
            return abstractC0390s4;
        }
        f(abstractC0390s4, abstractC0390s5, abstractC0390s3);
        if (this.f5336t == null) {
            int iC = c(iU);
            float fE = e(iC, iU, true);
            p pVar = this.f5325h;
            int iC2 = pVar.c(iC);
            if (qVar.b(iC2)) {
                Object objF2 = qVar.f(iC2);
                j.b(objF2);
                abstractC0390s4 = ((u0) objF2).a;
            }
            int iC3 = pVar.c(iC + 1);
            if (qVar.b(iC3)) {
                Object objF3 = qVar.f(iC3);
                j.b(objF3);
                abstractC0390s5 = ((u0) objF3).a;
            }
            AbstractC0390s abstractC0390s6 = this.f5331n;
            if (abstractC0390s6 == null) {
                j.h("valueVector");
                throw null;
            }
            int iB = abstractC0390s6.b();
            for (int i4 = 0; i4 < iB; i4++) {
                AbstractC0390s abstractC0390s7 = this.f5331n;
                if (abstractC0390s7 == null) {
                    j.h("valueVector");
                    throw null;
                }
                float fA = abstractC0390s4.a(i4);
                float fA2 = abstractC0390s5.a(i4);
                o0 o0Var = p0.a;
                abstractC0390s7.e((fA2 * fE) + ((1 - fE) * fA), i4);
            }
            AbstractC0390s abstractC0390s8 = this.f5331n;
            if (abstractC0390s8 != null) {
                return abstractC0390s8;
            }
            j.h("valueVector");
            throw null;
        }
        float fE2 = e(c(iU), iU, false);
        F f2 = this.f5336t;
        if (f2 == null) {
            j.h("arcSpline");
            throw null;
        }
        float[] fArr = this.f5334r;
        if (fArr == null) {
            j.h("posArray");
            throw null;
        }
        C0392u[][] c0392uArr = (C0392u[][]) f2.f23i;
        float f3 = c0392uArr[0][0].a;
        if (fE2 < f3 || fE2 > c0392uArr[c0392uArr.length - 1][0].f5306b) {
            if (fE2 > c0392uArr[c0392uArr.length - 1][0].f5306b) {
                length = c0392uArr.length - 1;
                f3 = c0392uArr[c0392uArr.length - 1][0].f5306b;
            } else {
                length = 0;
            }
            float f4 = fE2 - f3;
            int i5 = 0;
            int i6 = 0;
            while (i5 < fArr.length) {
                C0392u c0392u = c0392uArr[length][i6];
                if (c0392u.f5321r) {
                    float f5 = c0392u.a;
                    float f6 = c0392u.f5315k;
                    float f7 = c0392u.f5309e;
                    float f8 = c0392u.f5307c;
                    fArr[i5] = (c0392u.f5318n * f4) + ((f7 - f8) * (f3 - f5) * f6) + f8;
                    float f9 = (f3 - f5) * f6;
                    float f10 = c0392u.f5310f;
                    float f11 = c0392u.f5308d;
                    fArr[i5 + 1] = (c0392u.f5319o * f4) + ((f10 - f11) * f9) + f11;
                } else {
                    c0392u.c(f3);
                    C0392u c0392u2 = c0392uArr[length][i6];
                    fArr[i5] = (c0392u2.a() * f4) + (c0392u2.f5316l * c0392u2.f5312h) + c0392u2.f5318n;
                    C0392u c0392u3 = c0392uArr[length][i6];
                    fArr[i5 + 1] = (c0392u3.b() * f4) + (c0392u3.f5317m * c0392u3.f5313i) + c0392u3.f5319o;
                }
                i5 += 2;
                i6++;
            }
        } else {
            int length2 = c0392uArr.length;
            int i7 = 0;
            boolean z2 = false;
            while (i7 < length2) {
                int i8 = i3;
                int i9 = i8;
                while (i8 < fArr.length) {
                    C0392u c0392u4 = c0392uArr[i7][i9];
                    if (fE2 <= c0392u4.f5306b) {
                        if (c0392u4.f5321r) {
                            float f12 = c0392u4.a;
                            float f13 = c0392u4.f5315k;
                            float f14 = c0392u4.f5309e;
                            float f15 = c0392u4.f5307c;
                            fArr[i8] = ((f14 - f15) * (fE2 - f12) * f13) + f15;
                            float f16 = (fE2 - f12) * f13;
                            float f17 = c0392u4.f5310f;
                            float f18 = c0392u4.f5308d;
                            fArr[i8 + 1] = ((f17 - f18) * f16) + f18;
                        } else {
                            c0392u4.c(fE2);
                            C0392u c0392u5 = c0392uArr[i7][i9];
                            fArr[i8] = (c0392u5.f5316l * c0392u5.f5312h) + c0392u5.f5318n;
                            fArr[i8 + 1] = (c0392u5.f5317m * c0392u5.f5313i) + c0392u5.f5319o;
                        }
                        z2 = true;
                    }
                    i8 += 2;
                    i2 = 1;
                    i9++;
                }
                if (z2) {
                    break;
                }
                i7 += i2;
                i3 = 0;
            }
        }
        float[] fArr2 = this.f5334r;
        if (fArr2 == null) {
            j.h("posArray");
            throw null;
        }
        int length3 = fArr2.length;
        for (int i10 = 0; i10 < length3; i10++) {
            AbstractC0390s abstractC0390s9 = this.f5331n;
            if (abstractC0390s9 == null) {
                j.h("valueVector");
                throw null;
            }
            float[] fArr3 = this.f5334r;
            if (fArr3 == null) {
                j.h("posArray");
                throw null;
            }
            abstractC0390s9.e(fArr3[i10], i10);
        }
        AbstractC0390s abstractC0390s10 = this.f5331n;
        if (abstractC0390s10 != null) {
            return abstractC0390s10;
        }
        j.h("valueVector");
        throw null;
    }

    @Override // p030l.q0
    public final AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        int i2 = 0;
        long jU = K1.j.u((j2 / 1000000) - ((long) 0), 0L, o());
        if (jU < 0) {
            return abstractC0390s3;
        }
        f(abstractC0390s, abstractC0390s2, abstractC0390s3);
        if (this.f5336t == null) {
            AbstractC0390s abstractC0390sH = h((jU - 1) * 1000000, abstractC0390s, abstractC0390s2, abstractC0390s3);
            AbstractC0390s abstractC0390sH2 = h(jU * 1000000, abstractC0390s, abstractC0390s2, abstractC0390s3);
            int iB = abstractC0390sH.b();
            while (i2 < iB) {
                AbstractC0390s abstractC0390s4 = this.f5332o;
                if (abstractC0390s4 == null) {
                    j.h("velocityVector");
                    throw null;
                }
                abstractC0390s4.e((abstractC0390sH.a(i2) - abstractC0390sH2.a(i2)) * 1000.0f, i2);
                i2++;
            }
            AbstractC0390s abstractC0390s5 = this.f5332o;
            if (abstractC0390s5 != null) {
                return abstractC0390s5;
            }
            j.h("velocityVector");
            throw null;
        }
        int i3 = (int) jU;
        float fE = e(c(i3), i3, false);
        F f2 = this.f5336t;
        if (f2 == null) {
            j.h("arcSpline");
            throw null;
        }
        float[] fArr = this.f5335s;
        if (fArr == null) {
            j.h("slopeArray");
            throw null;
        }
        C0392u[][] c0392uArr = (C0392u[][]) f2.f23i;
        float f3 = c0392uArr[0][0].a;
        if (fE < f3) {
            fE = f3;
        } else if (fE > c0392uArr[c0392uArr.length - 1][0].f5306b) {
            fE = c0392uArr[c0392uArr.length - 1][0].f5306b;
        }
        int length = c0392uArr.length;
        boolean z2 = false;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < fArr.length) {
                C0392u c0392u = c0392uArr[i4][i6];
                if (fE <= c0392u.f5306b) {
                    if (c0392u.f5321r) {
                        fArr[i5] = c0392u.f5318n;
                        fArr[i5 + 1] = c0392u.f5319o;
                    } else {
                        c0392u.c(fE);
                        fArr[i5] = c0392uArr[i4][i6].a();
                        fArr[i5 + 1] = c0392uArr[i4][i6].b();
                    }
                    z2 = true;
                }
                i5 += 2;
                i6++;
            }
            if (z2) {
                break;
            }
        }
        float[] fArr2 = this.f5335s;
        if (fArr2 == null) {
            j.h("slopeArray");
            throw null;
        }
        int length2 = fArr2.length;
        while (i2 < length2) {
            AbstractC0390s abstractC0390s6 = this.f5332o;
            if (abstractC0390s6 == null) {
                j.h("velocityVector");
                throw null;
            }
            float[] fArr3 = this.f5335s;
            if (fArr3 == null) {
                j.h("slopeArray");
                throw null;
            }
            abstractC0390s6.e(fArr3[i2], i2);
            i2++;
        }
        AbstractC0390s abstractC0390s7 = this.f5332o;
        if (abstractC0390s7 != null) {
            return abstractC0390s7;
        }
        j.h("velocityVector");
        throw null;
    }

    @Override // p030l.r0
    public final int l() {
        return 0;
    }

    @Override // p030l.r0
    public final int o() {
        return this.f5327j;
    }
}
