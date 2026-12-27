package p051t;

import O.m;
import S1.a;
import java.util.ArrayList;
import java.util.List;
import p054u.C0562h;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f6604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f6605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6606i;

    public t(f fVar) {
        this.a = fVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new r(0, 0));
        this.f6599b = arrayList;
        this.f6603f = -1;
        this.f6604g = new ArrayList();
        this.f6605h = p053t1.t.f6911h;
    }

    public final int a() {
        return ((int) Math.sqrt((((double) d()) * 1.0d) / ((double) this.f6606i))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    public final m b(int i2) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        List list;
        if (!this.a.f6518c) {
            int i6 = this.f6606i;
            int i7 = i2 * i6;
            int iD = d() - i7;
            if (i6 > iD) {
                i6 = iD;
            }
            if (i6 < 0) {
                i6 = 0;
            }
            if (i6 == this.f6605h.size()) {
                list = this.f6605h;
            } else {
                ArrayList arrayList = new ArrayList(i6);
                for (int i8 = 0; i8 < i6; i8++) {
                    arrayList.add(new b(a.f(1)));
                }
                this.f6605h = arrayList;
                list = arrayList;
            }
            return new m(i7, list);
        }
        int iA = i2 / a();
        ArrayList arrayList2 = this.f6599b;
        int iMin = Math.min(iA, arrayList2.size() - 1);
        int iA2 = a() * iMin;
        int iIntValue = ((r) arrayList2.get(iMin)).a;
        int iE = ((r) arrayList2.get(iMin)).f6597b;
        int i9 = this.f6600c;
        ArrayList arrayList3 = this.f6604g;
        if (iA2 <= i9 && i9 <= i2) {
            iIntValue = this.f6601d;
            iE = this.f6602e;
            iA2 = i9;
        } else if (iMin == this.f6603f && (i3 = i2 - iA2) < arrayList3.size()) {
            iIntValue = ((Number) arrayList3.get(i3)).intValue();
            iA2 = i2;
            iE = 0;
        }
        if (iA2 % a() == 0) {
            int i10 = i2 - iA2;
            z2 = 2 <= i10 && i10 < a();
        }
        if (z2) {
            this.f6603f = iMin;
            arrayList3.clear();
        }
        if (iA2 > i2) {
            throw new IllegalStateException("currentLine > lineIndex".toString());
        }
        while (iA2 < i2 && iIntValue < d()) {
            if (z2) {
                arrayList3.add(Integer.valueOf(iIntValue));
            }
            int i11 = 0;
            while (i11 < this.f6606i && iIntValue < d()) {
                if (iE == 0) {
                    i5 = iE;
                    iE = e(iIntValue);
                } else {
                    i5 = 0;
                }
                i11 += iE;
                if (i11 > this.f6606i) {
                    break;
                }
                iIntValue++;
                iE = i5;
            }
            iA2++;
            if (iA2 % a() == 0 && iIntValue < d()) {
                if (arrayList2.size() != iA2 / a()) {
                    throw new IllegalStateException("invalid starting point".toString());
                }
                arrayList2.add(new r(iIntValue, iE));
            }
        }
        this.f6600c = i2;
        this.f6601d = iIntValue;
        this.f6602e = iE;
        ArrayList arrayList4 = new ArrayList();
        int i12 = 0;
        int i13 = iIntValue;
        while (i12 < this.f6606i && i13 < d()) {
            if (iE == 0) {
                int i14 = iE;
                iE = e(i13);
                i4 = i14;
            } else {
                i4 = 0;
            }
            i12 += iE;
            if (i12 > this.f6606i) {
                break;
            }
            i13++;
            arrayList4.add(new b(a.f(iE)));
            iE = i4;
        }
        return new m(iIntValue, arrayList4);
    }

    public final int c(int i2) {
        int i3;
        if (d() <= 0) {
            return 0;
        }
        if (i2 >= d()) {
            throw new IllegalArgumentException("ItemIndex > total count".toString());
        }
        if (!this.a.f6518c) {
            return i2 / this.f6606i;
        }
        ArrayList arrayList = this.f6599b;
        int size = arrayList.size();
        p053t1.m.c0(arrayList.size(), 0, size);
        int i4 = size - 1;
        int i5 = 0;
        while (true) {
            if (i5 > i4) {
                i3 = -(i5 + 1);
                break;
            }
            i3 = (i5 + i4) >>> 1;
            int i6 = ((r) arrayList.get(i3)).a - i2;
            if (i6 >= 0) {
                if (i6 <= 0) {
                    break;
                }
                i4 = i3 - 1;
            } else {
                i5 = i3 + 1;
            }
        }
        if (i3 < 0) {
            i3 = (-i3) - 2;
        }
        int iA = a() * i3;
        int i7 = ((r) arrayList.get(i3)).a;
        if (i7 > i2) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex".toString());
        }
        int i8 = 0;
        while (i7 < i2) {
            int i9 = i7 + 1;
            int iE = e(i7);
            i8 += iE;
            int i10 = this.f6606i;
            if (i8 >= i10) {
                if (i8 == i10) {
                    iA++;
                    i8 = 0;
                } else {
                    iA++;
                    i8 = iE;
                }
            }
            if (iA % a() == 0 && iA / a() >= arrayList.size()) {
                arrayList.add(new r(i9 - (i8 > 0 ? 1 : 0), 0));
            }
            i7 = i9;
        }
        return e(i2) + i8 > this.f6606i ? iA + 1 : iA;
    }

    public final int d() {
        return this.a.f6517b.f402h;
    }

    public final int e(int i2) {
        s sVar = s.a;
        s.f6598b = this.f6606i;
        C0562h c0562hF = this.a.f6517b.f(i2);
        return (int) ((b) ((e) c0562hF.f6998c).f6514b.i(sVar, Integer.valueOf(i2 - c0562hF.a))).a;
    }
}
