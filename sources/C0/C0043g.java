package C0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: C0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0043g implements CharSequence {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f546d;

    static {
        A.z zVar = C.a;
    }

    public C0043g(String str, List list, List list2, List list3) {
        List listT;
        this.a = str;
        this.f544b = list;
        this.f545c = list2;
        this.f546d = list3;
        if (list2 != null) {
            C0042f c0042f = new C0042f();
            int i2 = 0;
            if (list2.size() <= 1) {
                listT = p053t1.l.w0(list2);
            } else {
                Object[] array = list2.toArray(new Object[0]);
                F1.j.e(array, "<this>");
                if (array.length > 1) {
                    Arrays.sort(array, c0042f);
                }
                listT = p053t1.k.T(array);
            }
            int size = listT.size();
            int i3 = -1;
            while (i2 < size) {
                C0041e c0041e = (C0041e) listT.get(i2);
                if (c0041e.f541b < i3) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.a.length();
                int i4 = c0041e.f542c;
                if (i4 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c0041e.f541b + ", " + i4 + ") is out of boundary").toString());
                }
                i2++;
                i3 = i4;
            }
        }
    }

    public final List a() {
        List list = this.f544b;
        return list == null ? p053t1.t.f6911h : list;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0043g subSequence(int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(("start (" + i2 + ") should be less or equal to end (" + i3 + ')').toString());
        }
        String str = this.a;
        if (i2 == 0 && i3 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i2, i3);
        F1.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C0043g(strSubstring, AbstractC0044h.a(this.f544b, i2, i3), AbstractC0044h.a(this.f545c, i2, i3), AbstractC0044h.a(this.f546d, i2, i3));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.a.charAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0043g)) {
            return false;
        }
        C0043g c0043g = (C0043g) obj;
        return F1.j.a(this.a, c0043g.a) && F1.j.a(this.f544b, c0043g.f544b) && F1.j.a(this.f545c, c0043g.f545c) && F1.j.a(this.f546d, c0043g.f546d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.f544b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f545c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f546d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0043g(String str, ArrayList arrayList, int i2) {
        List list = (i2 & 2) != 0 ? p053t1.t.f6911h : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
