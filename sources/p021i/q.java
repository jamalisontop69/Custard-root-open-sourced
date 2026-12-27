package p021i;

import F1.j;
import p024j.a;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public long[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f4928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4931f;

    public q(int i2) {
        this.a = E.a;
        this.f4927b = k.a;
        this.f4928c = a.f4986c;
        if (i2 >= 0) {
            g(E.f(i2));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f4930e = 0;
        long[] jArr = this.a;
        if (jArr != E.a) {
            k.b0(jArr);
            long[] jArr2 = this.a;
            int i2 = this.f4929d;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j2)) | j2;
        }
        k.a0(this.f4928c, 0, this.f4929d);
        this.f4931f = E.c(this.f4929d) - this.f4930e;
    }

    public final boolean b(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f4929d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.f4927b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final boolean c(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f4929d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.f4927b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0091  */
    public final int d(int i2) {
        long j2;
        int i3;
        int[] iArr;
        int i4;
        byte b2 = -862048943;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f4929d;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j3 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j4 = i7;
            int i13 = i10;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (this.f4927b[iNumberOfTrailingZeros] == i2) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iE = e(i6);
                long j7 = 128;
                long j8 = 255;
                if (this.f4931f == 0) {
                    long j9 = 254;
                    if (((this.a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                        j2 = j4;
                    } else {
                        int i14 = this.f4929d;
                        if (i14 > 8) {
                            i3 = i6;
                            if (Long.compareUnsigned(((long) this.f4930e) * 32, ((long) i14) * 25) <= 0) {
                                long[] jArr2 = this.a;
                                int i15 = this.f4929d;
                                int[] iArr2 = this.f4927b;
                                Object[] objArr = this.f4928c;
                                E.a(jArr2, i15);
                                int i16 = 0;
                                int iB = -1;
                                while (i16 != i15) {
                                    int i17 = i16 >> 3;
                                    int i18 = (i16 & 7) << 3;
                                    long j10 = (jArr2[i17] >> i18) & 255;
                                    if (j10 == j7) {
                                        iB = i16;
                                        i16++;
                                    } else if (j10 != j9) {
                                        i16++;
                                    } else {
                                        int iHashCode2 = Integer.hashCode(iArr2[i16]) * (-862048943);
                                        int i19 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i20 = i19 >>> 7;
                                        int iE2 = e(i20);
                                        int i21 = i20 & i15;
                                        if (((iE2 - i21) & i15) / 8 == ((i16 - i21) & i15) / 8) {
                                            jArr2[i17] = (jArr2[i17] & (~(255 << i18))) | (((long) (i19 & 127)) << i18);
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i16++;
                                        } else {
                                            int i22 = i16;
                                            int i23 = iE2 >> 3;
                                            long j11 = jArr2[i23];
                                            int i24 = (iE2 & 7) << 3;
                                            if (((j11 >> i24) & 255) == 128) {
                                                iArr = iArr2;
                                                jArr2[i23] = ((~(255 << i24)) & j11) | (((long) (i19 & 127)) << i24);
                                                jArr2[i17] = (jArr2[i17] & (~(255 << i18))) | (128 << i18);
                                                iArr[iE2] = iArr[i22];
                                                iArr[i22] = 0;
                                                objArr[iE2] = objArr[i22];
                                                objArr[i22] = null;
                                                iB = i22;
                                                i4 = i15;
                                            } else {
                                                int i25 = i15;
                                                iArr = iArr2;
                                                jArr2[i23] = (((long) (i19 & 127)) << i24) | ((~(255 << i24)) & j11);
                                                int i26 = iB;
                                                if (i26 == -1) {
                                                    i4 = i25;
                                                    iB = E.b(jArr2, i22 + 1, i4);
                                                } else {
                                                    i4 = i25;
                                                    iB = i26;
                                                }
                                                iArr[iB] = iArr[iE2];
                                                iArr[iE2] = iArr[i22];
                                                iArr[i22] = iArr[iB];
                                                objArr[iB] = objArr[iE2];
                                                objArr[iE2] = objArr[i22];
                                                objArr[i22] = objArr[iB];
                                                i22--;
                                            }
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i16 = i22 + 1;
                                            i15 = i4;
                                            j4 = j4;
                                            iArr2 = iArr;
                                        }
                                        j7 = 128;
                                        j9 = 254;
                                    }
                                }
                                j2 = j4;
                                this.f4931f = E.c(this.f4929d) - this.f4930e;
                            }
                            iE = e(i3);
                        } else {
                            i3 = i6;
                        }
                        j2 = j4;
                        int iD = E.d(this.f4929d);
                        long[] jArr3 = this.a;
                        int[] iArr3 = this.f4927b;
                        Object[] objArr2 = this.f4928c;
                        int i27 = this.f4929d;
                        g(iD);
                        long[] jArr4 = this.a;
                        int[] iArr4 = this.f4927b;
                        Object[] objArr3 = this.f4928c;
                        int i28 = this.f4929d;
                        int i29 = 0;
                        while (i29 < i27) {
                            if (((jArr3[i29 >> 3] >> ((i29 & 7) << 3)) & j8) < 128) {
                                int i30 = iArr3[i29];
                                int iHashCode3 = Integer.hashCode(i30) * (-862048943);
                                int i31 = iHashCode3 ^ (iHashCode3 << 16);
                                int iE3 = e(i31 >>> 7);
                                long j12 = i31 & 127;
                                int i32 = iE3 >> 3;
                                int i33 = (iE3 & 7) << 3;
                                long j13 = (jArr4[i32] & (~(255 << i33))) | (j12 << i33);
                                jArr4[i32] = j13;
                                jArr4[(((iE3 - 7) & i28) + (i28 & 7)) >> 3] = j13;
                                iArr4[iE3] = i30;
                                objArr3[iE3] = objArr2[i29];
                            }
                            i29++;
                            jArr3 = jArr3;
                            iArr3 = iArr3;
                            j8 = 255;
                        }
                        iE = e(i3);
                    }
                } else {
                    j2 = j4;
                }
                this.f4930e++;
                int i34 = this.f4931f;
                long[] jArr5 = this.a;
                int i35 = iE >> 3;
                long j14 = jArr5[i35];
                int i36 = (iE & 7) << 3;
                this.f4931f = i34 - (((j14 >> i36) & 255) != 128 ? 0 : 1);
                int i37 = this.f4929d;
                long j15 = ((~(255 << i36)) & j14) | (j2 << i36);
                jArr5[i35] = j15;
                jArr5[(((iE - 7) & i37) + (i37 & 7)) >> 3] = j15;
                return iE;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
            b2 = b2;
        }
    }

    public final int e(int i2) {
        int i3 = this.f4929d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = j2 & ((~j2) << 7) & (-9187201950435737472L);
            if (j3 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j3) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.f4930e != this.f4930e) {
            return false;
        }
        int[] iArr = this.f4927b;
        Object[] objArr = this.f4928c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj2 = objArr[i5];
                            if (obj2 == null) {
                                if (qVar.f(i6) != null || !qVar.c(i6)) {
                                    return false;
                                }
                            } else if (!obj2.equals(qVar.f(i6))) {
                                return false;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public final Object f(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f4929d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.f4927b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f4928c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void g(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, E.e(i2)) : 0;
        this.f4929d = iMax;
        if (iMax == 0) {
            jArr = E.a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.b0(jArr);
        }
        this.a = jArr;
        int i3 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j2)) | j2;
        this.f4931f = E.c(this.f4929d) - this.f4930e;
        this.f4927b = new int[iMax];
        this.f4928c = new Object[iMax];
    }

    public final Object h(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f4929d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.f4927b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f4930e--;
        long[] jArr2 = this.a;
        int i10 = this.f4929d;
        int i11 = iNumberOfTrailingZeros >> 3;
        int i12 = (iNumberOfTrailingZeros & 7) << 3;
        long j5 = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
        jArr2[i11] = j5;
        jArr2[(((iNumberOfTrailingZeros - 7) & i10) + (i10 & 7)) >> 3] = j5;
        Object[] objArr = this.f4928c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f4927b;
        Object[] objArr = this.f4928c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        int i2 = 0;
        if (length >= 0) {
            int i3 = 0;
            int iHashCode = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = (i3 << 3) + i5;
                            int i7 = iArr[i6];
                            Object obj = objArr[i6];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i7);
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        return iHashCode;
                    }
                }
                if (i3 != length) {
                    i3++;
                } else {
                    i2 = iHashCode;
                }
            }
        }
        return i2;
    }

    public final void i(int i2, Object obj) {
        int iD = d(i2);
        this.f4927b[iD] = i2;
        this.f4928c[iD] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f4930e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f4927b;
        Object[] objArr = this.f4928c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            Object obj = objArr[i6];
                            sb.append(i7);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i3++;
                            if (i3 < this.f4930e) {
                                sb.append(", ");
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.d(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ q() {
        this(6);
    }
}
