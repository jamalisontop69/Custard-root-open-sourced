package L1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends H1.a {
    public static String S(String str) {
        int length;
        Comparable comparable;
        F1.j.e(str, "<this>");
        List listI0 = i.i0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI0) {
            if (!i.g0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p053t1.n.d0(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!K1.j.J(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listI0.size();
        int iZ = p053t1.m.Z(listI0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listI0) {
            int i2 = length + 1;
            if (length < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str3 = (String) obj2;
            String strB0 = ((length == 0 || length == iZ) && i.g0(str3)) ? null : i.b0(str3, iIntValue);
            if (strB0 != null) {
                arrayList3.add(strB0);
            }
            length = i2;
        }
        StringBuilder sb = new StringBuilder(length3);
        p053t1.l.n0(arrayList3, sb, null, 124);
        String string = sb.toString();
        F1.j.d(string, "toString(...)");
        return string;
    }
}
