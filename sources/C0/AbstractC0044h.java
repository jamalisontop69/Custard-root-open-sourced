package C0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: C0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0044h {
    public static final C0043g a = new C0043g("", null, 6);

    public static final ArrayList a(List list, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(("start (" + i2 + ") should be less than or equal to end (" + i3 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            C0041e c0041e = (C0041e) obj;
            if (c(i2, i3, c0041e.f541b, c0041e.f542c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C0041e c0041e2 = (C0041e) arrayList.get(i5);
            arrayList2.add(new C0041e(c0041e2.a, Math.max(i2, c0041e2.f541b) - i2, Math.min(i3, c0041e2.f542c) - i2, c0041e2.f543d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C0043g c0043g, int i2, int i3) {
        List list;
        if (i2 == i3 || (list = c0043g.f544b) == null) {
            return null;
        }
        if (i2 == 0 && i3 >= c0043g.a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            C0041e c0041e = (C0041e) obj;
            if (c(i2, i3, c0041e.f541b, c0041e.f542c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C0041e c0041e2 = (C0041e) arrayList.get(i5);
            arrayList2.add(new C0041e(K1.j.t(c0041e2.f541b, i2, i3) - i2, K1.j.t(c0041e2.f542c, i2, i3) - i2, c0041e2.a));
        }
        return arrayList2;
    }

    public static final boolean c(int i2, int i3, int i4, int i5) {
        if (Math.max(i2, i4) < Math.min(i3, i5)) {
            return true;
        }
        if (i2 <= i4 && i5 <= i3) {
            if (i3 != i5) {
                return true;
            }
            if ((i4 == i5) == (i2 == i3)) {
                return true;
            }
        }
        if (i4 <= i2 && i3 <= i5) {
            if (i5 != i3) {
                return true;
            }
            if ((i2 == i3) == (i4 == i5)) {
                return true;
            }
        }
        return false;
    }
}
