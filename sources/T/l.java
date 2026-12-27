package T;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable, G1.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l f2882l = new l(0, 0, 0, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f2886k;

    public l(long j2, long j3, int i2, int[] iArr) {
        this.f2883h = j2;
        this.f2884i = j3;
        this.f2885j = i2;
        this.f2886k = iArr;
    }

    public final l a(l lVar) {
        int[] iArr;
        l lVar2 = f2882l;
        if (lVar == lVar2) {
            return this;
        }
        if (this == lVar2) {
            return lVar2;
        }
        int i2 = lVar.f2885j;
        int[] iArr2 = lVar.f2886k;
        long j2 = lVar.f2884i;
        long j3 = lVar.f2883h;
        int i3 = this.f2885j;
        if (i2 == i3 && iArr2 == (iArr = this.f2886k)) {
            return new l(this.f2883h & (~j3), this.f2884i & (~j2), i3, iArr);
        }
        if (iArr2 != null) {
            for (int i4 : iArr2) {
                this = this.b(i4);
            }
        }
        int i5 = lVar.f2885j;
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    this = this.b(i6 + i5);
                }
            }
        }
        if (j3 != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if (((1 << i7) & j3) != 0) {
                    this = this.b(i7 + 64 + i5);
                }
            }
        }
        return this;
    }

    public final l b(int i2) {
        int[] iArr;
        int iB;
        int i3 = this.f2885j;
        int i4 = i2 - i3;
        if (i4 >= 0 && i4 < 64) {
            long j2 = 1 << i4;
            long j3 = this.f2884i;
            if ((j3 & j2) != 0) {
                return new l(this.f2883h, j3 & (~j2), i3, this.f2886k);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j4 = 1 << (i4 - 64);
            long j5 = this.f2883h;
            if ((j5 & j4) != 0) {
                return new l((~j4) & j5, this.f2884i, i3, this.f2886k);
            }
        } else if (i4 < 0 && (iArr = this.f2886k) != null && (iB = r.b(iArr, i2)) >= 0) {
            int length = iArr.length;
            int i5 = length - 1;
            if (i5 == 0) {
                return new l(this.f2883h, this.f2884i, this.f2885j, null);
            }
            int[] iArr2 = new int[i5];
            if (iB > 0) {
                p053t1.k.V(iArr, iArr2, 0, 0, iB);
            }
            if (iB < i5) {
                p053t1.k.V(iArr, iArr2, iB, iB + 1, length);
            }
            return new l(this.f2883h, this.f2884i, this.f2885j, iArr2);
        }
        return this;
    }

    public final boolean c(int i2) {
        int[] iArr;
        int i3 = i2 - this.f2885j;
        if (i3 >= 0 && i3 < 64) {
            return (this.f2884i & (1 << i3)) != 0;
        }
        if (i3 >= 64 && i3 < 128) {
            return (this.f2883h & (1 << (i3 - 64))) != 0;
        }
        if (i3 <= 0 && (iArr = this.f2886k) != null) {
            return r.b(iArr, i2) >= 0;
        }
        return false;
    }

    public final l d(l lVar) {
        int[] iArr;
        l lVarE = this;
        l lVarE2 = lVar;
        l lVar2 = f2882l;
        if (lVarE2 == lVar2) {
            return lVarE;
        }
        if (lVarE == lVar2) {
            return lVarE2;
        }
        int i2 = lVarE2.f2885j;
        long j2 = lVarE.f2884i;
        long j3 = lVarE.f2883h;
        int[] iArr2 = lVarE2.f2886k;
        long j4 = lVarE2.f2884i;
        long j5 = lVarE2.f2883h;
        int i3 = lVarE.f2885j;
        if (i2 == i3 && iArr2 == (iArr = lVarE.f2886k)) {
            return new l(j3 | j5, j2 | j4, i3, iArr);
        }
        int[] iArr3 = lVarE.f2886k;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    lVarE2 = lVarE2.e(i4);
                }
            }
            int i5 = lVarE.f2885j;
            if (j2 != 0) {
                for (int i6 = 0; i6 < 64; i6++) {
                    if (((1 << i6) & j2) != 0) {
                        lVarE2 = lVarE2.e(i6 + i5);
                    }
                }
            }
            if (j3 != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if (((1 << i7) & j3) != 0) {
                        lVarE2 = lVarE2.e(i7 + 64 + i5);
                    }
                }
            }
            return lVarE2;
        }
        if (iArr2 != null) {
            for (int i8 : iArr2) {
                lVarE = lVarE.e(i8);
            }
        }
        int i9 = lVarE2.f2885j;
        if (j4 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j4) != 0) {
                    lVarE = lVarE.e(i10 + i9);
                }
            }
        }
        if (j5 == 0) {
            return lVarE;
        }
        for (int i11 = 0; i11 < 64; i11++) {
            if (((1 << i11) & j5) != 0) {
                lVarE = lVarE.e(i11 + 64 + i9);
            }
        }
        return lVarE;
    }

    public final l e(int i2) {
        int i3;
        long j2;
        int i4 = this.f2885j;
        int i5 = i2 - i4;
        long j3 = this.f2884i;
        if (i5 < 0 || i5 >= 64) {
            long j4 = this.f2883h;
            if (i5 < 64 || i5 >= 128) {
                int[] iArrV0 = this.f2886k;
                if (i5 < 128) {
                    if (iArrV0 == null) {
                        return new l(j4, j3, i4, new int[]{i2});
                    }
                    int iB = r.b(iArrV0, i2);
                    if (iB < 0) {
                        int i6 = -(iB + 1);
                        int length = iArrV0.length;
                        int[] iArr = new int[length + 1];
                        p053t1.k.V(iArrV0, iArr, 0, 0, i6);
                        p053t1.k.V(iArrV0, iArr, i6 + 1, i6, length);
                        iArr[i6] = i2;
                        return new l(this.f2883h, this.f2884i, this.f2885j, iArr);
                    }
                } else if (!c(i2)) {
                    int i7 = ((i2 + 1) / 64) * 64;
                    int i8 = this.f2885j;
                    ArrayList arrayList = null;
                    long j5 = j4;
                    while (true) {
                        if (i8 >= i7) {
                            i3 = i8;
                            j2 = j3;
                            break;
                        }
                        if (j3 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrV0 != null) {
                                    for (int i9 : iArrV0) {
                                        arrayList.add(Integer.valueOf(i9));
                                    }
                                }
                            }
                            for (int i10 = 0; i10 < 64; i10++) {
                                if (((1 << i10) & j3) != 0) {
                                    arrayList.add(Integer.valueOf(i10 + i8));
                                }
                            }
                        }
                        if (j5 == 0) {
                            i3 = i7;
                            j2 = 0;
                            break;
                        }
                        i8 += 64;
                        j3 = j5;
                        j5 = 0;
                    }
                    if (arrayList != null) {
                        iArrV0 = p053t1.l.v0(arrayList);
                    }
                    return new l(j5, j2, i3, iArrV0).e(i2);
                }
            } else {
                long j6 = 1 << (i5 - 64);
                if ((j4 & j6) == 0) {
                    return new l(j6 | j4, j3, i4, this.f2886k);
                }
            }
        } else {
            long j7 = 1 << i5;
            if ((j3 & j7) == 0) {
                return new l(this.f2883h, j3 | j7, i4, this.f2886k);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return K1.j.K(new k(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(p053t1.n.d0(this));
        Iterator it = iterator();
        while (true) {
            K1.h hVar = (K1.h) it;
            if (!hVar.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) hVar.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            i2++;
            if (i2 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
