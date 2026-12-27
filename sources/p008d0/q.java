package p008d0;

import C.r;
import F1.j;
import java.util.Arrays;
import p006c0.I;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final r f4546r = new r(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f4547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f4550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f4551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f4552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f4553j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f4554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f4555l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f4556m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f4557n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p f4558o;
    public final m p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4559q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public q(String str, float[] fArr, s sVar, float[] fArr2, i iVar, i iVar2, float f2, float f3, r rVar, int i2) {
        int i3;
        boolean z2;
        q qVar;
        double d2;
        super(str, b.a, i2);
        int i4 = 0;
        int i5 = 1;
        this.f4547d = sVar;
        this.f4548e = f2;
        this.f4549f = f3;
        this.f4550g = rVar;
        this.f4554k = iVar;
        this.f4555l = new p(this, i5);
        this.f4556m = new m(this, i4);
        this.f4557n = iVar2;
        this.f4558o = new p(this, i4);
        this.p = new m(this, i5);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f2 >= f3) {
            throw new IllegalArgumentException("Invalid range: min=" + f2 + ", max=" + f3 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = f4 + f5 + fArr[2];
            fArr3[0] = f4 / f6;
            fArr3[1] = f5 / f6;
            float f7 = fArr[3];
            float f8 = fArr[4];
            float f9 = f7 + f8 + fArr[5];
            fArr3[2] = f7 / f9;
            fArr3[3] = f8 / f9;
            float f10 = fArr[6];
            float f11 = fArr[7];
            float f12 = f10 + f11 + fArr[8];
            fArr3[4] = f10 / f12;
            fArr3[5] = f11 / f12;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f4551h = fArr3;
        if (fArr2 == null) {
            float f13 = fArr3[0];
            float f14 = fArr3[1];
            float f15 = fArr3[2];
            float f16 = fArr3[3];
            float f17 = fArr3[4];
            float f18 = fArr3[5];
            float f19 = 1;
            float f20 = (f19 - f13) / f14;
            float f21 = (f19 - f15) / f16;
            float f22 = (f19 - f17) / f18;
            float f23 = sVar.a;
            float f24 = sVar.f4566b;
            float f25 = (f19 - f23) / f24;
            float f26 = f13 / f14;
            float f27 = (f15 / f16) - f26;
            float f28 = (f23 / f24) - f26;
            float f29 = f21 - f20;
            float f30 = (f17 / f18) - f26;
            float f31 = (((f25 - f20) * f27) - (f28 * f29)) / (((f22 - f20) * f27) - (f29 * f30));
            float f32 = (f28 - (f30 * f31)) / f27;
            float f33 = (1.0f - f32) - f31;
            float f34 = f33 / f14;
            float f35 = f32 / f16;
            float f36 = f31 / f18;
            this.f4552i = new float[]{f34 * f13, f33, ((1.0f - f13) - f14) * f34, f35 * f15, f32, ((1.0f - f15) - f16) * f35, f36 * f17, f31, ((1.0f - f17) - f18) * f36};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f4552i = fArr2;
        }
        this.f4553j = j.g(this.f4552i);
        float fB = j.b(fArr3);
        float[] fArr4 = d.a;
        if (fB / j.b(d.f4507b) > 0.9f) {
            float[] fArr5 = d.a;
            float f37 = fArr3[0];
            float f38 = fArr5[0];
            float f39 = fArr3[1];
            float f40 = fArr5[1];
            float f41 = fArr3[2] - fArr5[2];
            float f42 = fArr3[3] - fArr5[3];
            float f43 = fArr3[4];
            float f44 = fArr5[4];
            float f45 = fArr3[5];
            float f46 = fArr5[5];
            float[] fArr6 = {f37 - f38, f39 - f40, f41, f42, f43 - f44, f45 - f46};
            if (j.f(fArr6[0], fArr6[1], f38 - f44, f40 - f46) < 0.0f) {
                i3 = 0;
            } else if (j.f(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && j.f(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && j.f(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && j.f(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i3 = 0;
                if (j.f(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i3 = 0;
            }
            int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        } else {
            i3 = 0;
            int i7 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        }
        if (i2 != 0) {
            float[] fArr7 = d.a;
            if (fArr3 != fArr7) {
                int i8 = i3;
                while (true) {
                    if (i8 < 6) {
                        if (Float.compare(fArr3[i8], fArr7[i8]) == 0 || Math.abs(fArr3[i8] - fArr7[i8]) <= 0.001f) {
                            i8++;
                        }
                    } else {
                        if (j.d(sVar, j.f4534d)) {
                            break;
                        }
                        float[] fArr8 = d.a;
                        qVar = d.f4508c;
                        d2 = 0.0d;
                        while (true) {
                            if (d2 <= 1.0d) {
                                z2 = 1;
                                break;
                            } else if (Math.abs(iVar.a(d2) - qVar.f4554k.a(d2)) <= 0.001d) {
                            }
                            d2 += 0.00392156862745098d;
                        }
                    }
                    z2 = i3;
                    break;
                }
            }
            if (j.d(sVar, j.f4534d) || f2 != 0.0f || f3 != 1.0f) {
                z2 = i3;
                break;
            }
            float[] fArr9 = d.a;
            qVar = d.f4508c;
            d2 = 0.0d;
            while (true) {
                if (d2 <= 1.0d) {
                    z2 = 1;
                    break;
                } else {
                    if (Math.abs(iVar.a(d2) - qVar.f4554k.a(d2)) <= 0.001d || Math.abs(iVar2.a(d2) - qVar.f4557n.a(d2)) > 0.001d) {
                        z2 = i3;
                        break;
                    }
                    d2 += 0.00392156862745098d;
                }
            }
        } else {
            z2 = 1;
        }
        this.f4559q = z2;
    }

    @Override // p008d0.c
    public final float a(int i2) {
        return this.f4549f;
    }

    @Override // p008d0.c
    public final float b(int i2) {
        return this.f4548e;
    }

    @Override // p008d0.c
    public final boolean c() {
        return this.f4559q;
    }

    @Override // p008d0.c
    public final long d(float f2, float f3, float f4) {
        double d2 = f2;
        m mVar = this.p;
        float fA = (float) mVar.a(d2);
        float fA2 = (float) mVar.a(f3);
        float fA3 = (float) mVar.a(f4);
        float[] fArr = this.f4552i;
        return (((long) Float.floatToRawIntBits((fArr[6] * fA3) + ((fArr[3] * fA2) + (fArr[0] * fA)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA))));
    }

    @Override // p008d0.c
    public final float e(float f2, float f3, float f4) {
        double d2 = f2;
        m mVar = this.p;
        float fA = (float) mVar.a(d2);
        float fA2 = (float) mVar.a(f3);
        float fA3 = (float) mVar.a(f4);
        float[] fArr = this.f4552i;
        return (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
    }

    @Override // p008d0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        if (Float.compare(qVar.f4548e, this.f4548e) != 0 || Float.compare(qVar.f4549f, this.f4549f) != 0 || !j.a(this.f4547d, qVar.f4547d) || !Arrays.equals(this.f4551h, qVar.f4551h)) {
            return false;
        }
        r rVar = qVar.f4550g;
        r rVar2 = this.f4550g;
        if (rVar2 != null) {
            return j.a(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (j.a(this.f4554k, qVar.f4554k)) {
            return j.a(this.f4557n, qVar.f4557n);
        }
        return false;
    }

    @Override // p008d0.c
    public final long f(float f2, float f3, float f4, float f5, c cVar) {
        float[] fArr = this.f4553j;
        float f6 = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        float f7 = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        float f8 = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        m mVar = this.f4556m;
        return I.b((float) mVar.a(f6), (float) mVar.a(f7), (float) mVar.a(f8), f5, cVar);
    }

    @Override // p008d0.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f4551h) + ((this.f4547d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f2 = this.f4548e;
        int iFloatToIntBits = (iHashCode + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        float f3 = this.f4549f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f3 == 0.0f ? 0 : Float.floatToIntBits(f3))) * 31;
        r rVar = this.f4550g;
        int iHashCode2 = iFloatToIntBits2 + (rVar != null ? rVar.hashCode() : 0);
        if (rVar != null) {
            return iHashCode2;
        }
        return this.f4557n.hashCode() + ((this.f4554k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public q(String str, float[] fArr, s sVar, final r rVar, int i2) {
        i iVar;
        i iVar2;
        double d2 = rVar.f4564f;
        double d3 = rVar.f4565g;
        if (d2 == 0.0d && d3 == 0.0d) {
            final int i3 = 0;
            iVar = new i() { // from class: d0.o
                @Override // p008d0.i
                public final double a(double d4) {
                    switch (i3) {
                        case 0:
                            r rVar2 = rVar;
                            double d5 = rVar2.f4560b;
                            double d6 = rVar2.f4563e;
                            double d7 = rVar2.f4562d;
                            return d4 >= d6 * d7 ? (Math.pow(d4, 1.0d / rVar2.a) - rVar2.f4561c) / d5 : d4 / d7;
                        case 1:
                            r rVar3 = rVar;
                            double d8 = rVar3.f4560b;
                            double d9 = rVar3.f4563e;
                            double d10 = rVar3.f4562d;
                            return d4 >= d9 * d10 ? (Math.pow(d4 - rVar3.f4564f, 1.0d / rVar3.a) - rVar3.f4561c) / d8 : (d4 - rVar3.f4565g) / d10;
                        case 2:
                            r rVar4 = rVar;
                            return d4 >= rVar4.f4563e ? Math.pow((rVar4.f4560b * d4) + rVar4.f4561c, rVar4.a) : rVar4.f4562d * d4;
                        default:
                            r rVar5 = rVar;
                            return d4 >= rVar5.f4563e ? Math.pow((rVar5.f4560b * d4) + rVar5.f4561c, rVar5.a) + rVar5.f4564f : (rVar5.f4562d * d4) + rVar5.f4565g;
                    }
                }
            };
        } else {
            final int i4 = 1;
            iVar = new i() { // from class: d0.o
                @Override // p008d0.i
                public final double a(double d4) {
                    switch (i4) {
                        case 0:
                            r rVar2 = rVar;
                            double d5 = rVar2.f4560b;
                            double d6 = rVar2.f4563e;
                            double d7 = rVar2.f4562d;
                            return d4 >= d6 * d7 ? (Math.pow(d4, 1.0d / rVar2.a) - rVar2.f4561c) / d5 : d4 / d7;
                        case 1:
                            r rVar3 = rVar;
                            double d8 = rVar3.f4560b;
                            double d9 = rVar3.f4563e;
                            double d10 = rVar3.f4562d;
                            return d4 >= d9 * d10 ? (Math.pow(d4 - rVar3.f4564f, 1.0d / rVar3.a) - rVar3.f4561c) / d8 : (d4 - rVar3.f4565g) / d10;
                        case 2:
                            r rVar4 = rVar;
                            return d4 >= rVar4.f4563e ? Math.pow((rVar4.f4560b * d4) + rVar4.f4561c, rVar4.a) : rVar4.f4562d * d4;
                        default:
                            r rVar5 = rVar;
                            return d4 >= rVar5.f4563e ? Math.pow((rVar5.f4560b * d4) + rVar5.f4561c, rVar5.a) + rVar5.f4564f : (rVar5.f4562d * d4) + rVar5.f4565g;
                    }
                }
            };
        }
        i iVar3 = iVar;
        if (d2 == 0.0d && d3 == 0.0d) {
            final int i5 = 2;
            iVar2 = new i() { // from class: d0.o
                @Override // p008d0.i
                public final double a(double d4) {
                    switch (i5) {
                        case 0:
                            r rVar2 = rVar;
                            double d5 = rVar2.f4560b;
                            double d6 = rVar2.f4563e;
                            double d7 = rVar2.f4562d;
                            return d4 >= d6 * d7 ? (Math.pow(d4, 1.0d / rVar2.a) - rVar2.f4561c) / d5 : d4 / d7;
                        case 1:
                            r rVar3 = rVar;
                            double d8 = rVar3.f4560b;
                            double d9 = rVar3.f4563e;
                            double d10 = rVar3.f4562d;
                            return d4 >= d9 * d10 ? (Math.pow(d4 - rVar3.f4564f, 1.0d / rVar3.a) - rVar3.f4561c) / d8 : (d4 - rVar3.f4565g) / d10;
                        case 2:
                            r rVar4 = rVar;
                            return d4 >= rVar4.f4563e ? Math.pow((rVar4.f4560b * d4) + rVar4.f4561c, rVar4.a) : rVar4.f4562d * d4;
                        default:
                            r rVar5 = rVar;
                            return d4 >= rVar5.f4563e ? Math.pow((rVar5.f4560b * d4) + rVar5.f4561c, rVar5.a) + rVar5.f4564f : (rVar5.f4562d * d4) + rVar5.f4565g;
                    }
                }
            };
        } else {
            final int i6 = 3;
            iVar2 = new i() { // from class: d0.o
                @Override // p008d0.i
                public final double a(double d4) {
                    switch (i6) {
                        case 0:
                            r rVar2 = rVar;
                            double d5 = rVar2.f4560b;
                            double d6 = rVar2.f4563e;
                            double d7 = rVar2.f4562d;
                            return d4 >= d6 * d7 ? (Math.pow(d4, 1.0d / rVar2.a) - rVar2.f4561c) / d5 : d4 / d7;
                        case 1:
                            r rVar3 = rVar;
                            double d8 = rVar3.f4560b;
                            double d9 = rVar3.f4563e;
                            double d10 = rVar3.f4562d;
                            return d4 >= d9 * d10 ? (Math.pow(d4 - rVar3.f4564f, 1.0d / rVar3.a) - rVar3.f4561c) / d8 : (d4 - rVar3.f4565g) / d10;
                        case 2:
                            r rVar4 = rVar;
                            return d4 >= rVar4.f4563e ? Math.pow((rVar4.f4560b * d4) + rVar4.f4561c, rVar4.a) : rVar4.f4562d * d4;
                        default:
                            r rVar5 = rVar;
                            return d4 >= rVar5.f4563e ? Math.pow((rVar5.f4560b * d4) + rVar5.f4561c, rVar5.a) + rVar5.f4564f : (rVar5.f4562d * d4) + rVar5.f4565g;
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar3, iVar2, 0.0f, 1.0f, rVar, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, float[] fArr, s sVar, final double d2, float f2, float f3, int i2) {
        i iVar;
        i iVar2 = f4546r;
        if (d2 == 1.0d) {
            iVar = iVar2;
        } else {
            final int i3 = 0;
            iVar = new i() { // from class: d0.n
                @Override // p008d0.i
                public final double a(double d3) {
                    switch (i3) {
                        case 0:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        if (d2 != 1.0d) {
            final int i4 = 1;
            iVar2 = new i() { // from class: d0.n
                @Override // p008d0.i
                public final double a(double d3) {
                    switch (i4) {
                        case 0:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar, iVar2, f2, f3, new r(d2, 1.0d, 0.0d, 0.0d, 0.0d), i2);
    }
}
