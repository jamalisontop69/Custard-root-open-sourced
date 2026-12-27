package C0;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q implements t {
    public final ArrayList a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f574e;

    public q(Layout layout) {
        this.f571b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iE0 = L1.i.e0(((Layout) this.f571b).getText(), '\n', length, false, 4);
            length = iE0 < 0 ? ((Layout) this.f571b).getText().length() : iE0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f571b).getText().length());
        this.a = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.f572c = arrayList2;
        this.f573d = new boolean[this.a.size()];
        this.a.size();
    }

    @Override // C0.t
    public float a() {
        return ((Number) ((p050s1.d) this.f573d).getValue()).floatValue();
    }

    @Override // C0.t
    public boolean b() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((s) arrayList.get(i2)).a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // C0.t
    public float c() {
        return ((Number) ((p050s1.d) this.f574e).getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi d(int i2) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.f573d;
        boolean z2 = zArr[i2];
        ArrayList arrayList = (ArrayList) this.f572c;
        if (z2) {
            return (Bidi) arrayList.get(i2);
        }
        ArrayList arrayList2 = this.a;
        int iIntValue = i2 == 0 ? 0 : ((Number) arrayList2.get(i2 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i2)).intValue();
        int i3 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f574e;
        if (cArr == null || cArr.length < i3) {
            cArr = new char[i3];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.f571b;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i3)) {
            bidi = new Bidi(cArr2, 0, null, 0, i3, layout.getParagraphDirection(layout.getLineForOffset(h(i2))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i2, bidi);
        zArr[i2] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f574e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f574e = cArr2;
        return bidi;
    }

    public float e(int i2, boolean z2) {
        Layout layout = (Layout) this.f571b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i2));
        if (i2 > lineEnd) {
            i2 = lineEnd;
        }
        return z2 ? layout.getPrimaryHorizontal(i2) : layout.getSecondaryHorizontal(i2);
    }

    public float f(int i2, boolean z2, boolean z3) {
        int i3;
        int i4;
        if (!z3) {
            return e(i2, z2);
        }
        Layout layout = (Layout) this.f571b;
        int iC = D0.w.c(layout, i2, z3);
        int lineStart = layout.getLineStart(iC);
        int lineEnd = layout.getLineEnd(iC);
        if (i2 != lineStart && i2 != lineEnd) {
            return e(i2, z2);
        }
        if (i2 == 0 || i2 == layout.getText().length()) {
            return e(i2, z2);
        }
        int iG = g(i2, z3);
        boolean z4 = layout.getParagraphDirection(layout.getLineForOffset(h(iG))) == -1;
        int i5 = i(lineEnd, lineStart);
        int iH = h(iG);
        int i6 = lineStart - iH;
        int i7 = i5 - iH;
        Bidi bidiD = d(iG);
        Bidi bidiCreateLineBidi = bidiD != null ? bidiD.createLineBidi(i6, i7) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z2 || z4 == zIsRtlCharAt) {
                z4 = !z4;
            }
            return i2 == lineStart ? z4 : !z4 ? layout.getLineLeft(iC) : layout.getLineRight(iC);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        D0.o[] oVarArr = new D0.o[runCount];
        for (int i8 = 0; i8 < runCount; i8++) {
            oVarArr[i8] = new D0.o(bidiCreateLineBidi.getRunStart(i8) + lineStart, bidiCreateLineBidi.getRunLimit(i8) + lineStart, bidiCreateLineBidi.getRunLevel(i8) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i9 = 0; i9 < runCount2; i9++) {
            bArr[i9] = (byte) bidiCreateLineBidi.getRunLevel(i9);
        }
        Bidi.reorderVisually(bArr, 0, oVarArr, 0, runCount);
        if (i2 == lineStart) {
            int i10 = 0;
            while (true) {
                if (i10 >= runCount) {
                    i4 = -1;
                    break;
                }
                if (oVarArr[i10].a == i2) {
                    i4 = i10;
                    break;
                }
                i10++;
            }
            boolean z5 = (z2 || z4 == oVarArr[i4].f638c) ? !z4 : z4;
            if (i4 == 0 && z5) {
                return layout.getLineLeft(iC);
            }
            if (i4 != runCount - 1 || z5) {
                return z5 ? layout.getPrimaryHorizontal(oVarArr[i4 - 1].a) : layout.getPrimaryHorizontal(oVarArr[i4 + 1].a);
            }
            return layout.getLineRight(iC);
        }
        int i11 = i2 > i5 ? i(i2, lineStart) : i2;
        int i12 = 0;
        while (true) {
            if (i12 >= runCount) {
                i3 = -1;
                break;
            }
            if (oVarArr[i12].f637b == i11) {
                i3 = i12;
                break;
            }
            i12++;
        }
        boolean z6 = (z2 || z4 == oVarArr[i3].f638c) ? z4 : !z4;
        if (i3 == 0 && z6) {
            return layout.getLineLeft(iC);
        }
        if (i3 != runCount - 1 || z6) {
            return z6 ? layout.getPrimaryHorizontal(oVarArr[i3 - 1].f637b) : layout.getPrimaryHorizontal(oVarArr[i3 + 1].f637b);
        }
        return layout.getLineRight(iC);
    }

    public int g(int i2, boolean z2) {
        int i3;
        ArrayList arrayList = this.a;
        Integer numValueOf = Integer.valueOf(i2);
        int size = arrayList.size();
        F1.j.e(arrayList, "<this>");
        int i4 = 0;
        p053t1.m.c0(arrayList.size(), 0, size);
        int i5 = size - 1;
        while (true) {
            if (i4 > i5) {
                i3 = -(i4 + 1);
                break;
            }
            i3 = (i4 + i5) >>> 1;
            int iC = p056u1.c.c((Comparable) arrayList.get(i3), numValueOf);
            if (iC >= 0) {
                if (iC <= 0) {
                    break;
                }
                i5 = i3 - 1;
            } else {
                i4 = i3 + 1;
            }
        }
        int i6 = i3 < 0 ? -(i3 + 1) : i3 + 1;
        if (z2 && i6 > 0) {
            int i7 = i6 - 1;
            if (i2 == ((Number) arrayList.get(i7)).intValue()) {
                return i7;
            }
        }
        return i6;
    }

    public int h(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return ((Number) this.a.get(i2 - 1)).intValue();
    }

    public int i(int i2, int i3) {
        while (i2 > i3) {
            char cCharAt = ((Layout) this.f571b).getText().charAt(i2 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((F1.j.f(cCharAt, 8192) < 0 || F1.j.f(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i2--;
        }
        return i2;
    }

    public q(C0043g c0043g, K k2, List list, O0.b bVar, H0.e eVar) {
        u uVar;
        String strSubstring;
        int i2;
        int i3;
        C0043g c0043g2 = c0043g;
        this.f571b = c0043g2;
        this.f572c = list;
        this.f573d = S1.b.J(new p(this, 1));
        this.f574e = S1.b.J(new p(this, 0));
        C0043g c0043g3 = AbstractC0044h.a;
        int length = c0043g2.a.length();
        List list2 = c0043g2.f545c;
        list2 = list2 == null ? p053t1.t.f6911h : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            uVar = k2.f526b;
            if (i4 >= size) {
                break;
            }
            C0041e c0041e = (C0041e) list2.get(i4);
            u uVar2 = (u) c0041e.a;
            int i6 = c0041e.f541b;
            if (i6 != i5) {
                arrayList.add(new C0041e(i5, i6, uVar));
            }
            u uVarA = uVar.a(uVar2);
            int i7 = c0041e.f542c;
            arrayList.add(new C0041e(i6, i7, uVarA));
            i4++;
            i5 = i7;
        }
        if (i5 != length) {
            arrayList.add(new C0041e(i5, length, uVar));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C0041e(0, 0, uVar));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            C0041e c0041e2 = (C0041e) arrayList.get(i8);
            int i9 = c0041e2.f541b;
            int i10 = c0041e2.f542c;
            if (i9 != i10) {
                strSubstring = c0043g2.a.substring(i9, i10);
                F1.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            C0043g c0043g4 = new C0043g(strSubstring, AbstractC0044h.b(c0043g2, i9, i10), null, null);
            u uVar3 = (u) c0041e2.a;
            if (N0.k.a(uVar3.f583b, Integer.MIN_VALUE)) {
                uVar3 = new u(uVar3.a, uVar.f583b, uVar3.f584c, uVar3.f585d, uVar3.f586e, uVar3.f587f, uVar3.f588g, uVar3.f589h, uVar3.f590i);
            }
            K k3 = new K(k2.a, uVar.a(uVar3));
            List listA = c0043g4.a();
            List list3 = this.f572c;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i11 = 0;
            while (true) {
                i2 = c0041e2.f541b;
                if (i11 >= size3) {
                    break;
                }
                Object obj = list3.get(i11);
                C0041e c0041e3 = (C0041e) obj;
                if (AbstractC0044h.c(i2, i10, c0041e3.f541b, c0041e3.f542c)) {
                    arrayList3.add(obj);
                }
                i11++;
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            for (int i12 = 0; i12 < size4; i12++) {
                C0041e c0041e4 = (C0041e) arrayList3.get(i12);
                int i13 = c0041e4.f541b;
                if (i2 <= i13 && (i3 = c0041e4.f542c) <= i10) {
                    arrayList4.add(new C0041e(i13 - i2, i3 - i2, c0041e4.a));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
            }
            s sVar = new s(new K0.d(strSubstring, k3, listA, arrayList4, eVar, bVar), i2, i10);
            arrayList2 = arrayList2;
            arrayList2.add(sVar);
            i8++;
            arrayList = arrayList;
            size2 = size2;
            c0043g2 = c0043g;
        }
        this.a = arrayList2;
    }
}
