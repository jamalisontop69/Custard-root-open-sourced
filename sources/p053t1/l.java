package p053t1;

import C.C0034x;
import E1.c;
import F1.j;
import S1.a;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends r {
    public static ArrayList h0(Iterable iterable, int i2) {
        ArrayList arrayList;
        j.e(iterable, "<this>");
        if (i2 <= 0 || i2 <= 0) {
            throw new IllegalArgumentException(("size " + i2 + " must be greater than zero.").toString());
        }
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            arrayList = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
            int i3 = 0;
            while (i3 >= 0 && i3 < size) {
                int i4 = size - i3;
                if (i2 <= i4) {
                    i4 = i2;
                }
                ArrayList arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    arrayList2.add(list.get(i5 + i3));
                }
                arrayList.add(arrayList2);
                i3 += i2;
            }
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            j.e(it, "iterator");
            Iterator itK = !it.hasNext() ? s.f6910h : K1.j.K(new A(i2, i2, it, null));
            while (itK.hasNext()) {
                arrayList.add((List) itK.next());
            }
        }
        return arrayList;
    }

    public static boolean i0(Iterable iterable, Object obj) {
        int iIndexOf;
        j.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i2 = 0;
            for (Object obj2 : iterable) {
                if (i2 < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                if (j.a(obj, obj2)) {
                    iIndexOf = i2;
                } else {
                    i2++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static Object j0(Iterable iterable) {
        j.e(iterable, "<this>");
        if (iterable instanceof List) {
            return k0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object k0(List list) {
        j.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object l0(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void m0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, c cVar) {
        j.e(iterable, "<this>");
        j.e(charSequence, "separator");
        j.e(charSequence2, "prefix");
        j.e(charSequence3, "postfix");
        j.e(charSequence4, "truncated");
        sb.append(charSequence2);
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3++;
            if (i3 > 1) {
                sb.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (cVar != null) {
                sb.append((CharSequence) cVar.k(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) String.valueOf(next));
                }
            }
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void n0(Iterable iterable, StringBuilder sb, C0034x c0034x, int i2) {
        if ((i2 & 64) != 0) {
            c0034x = null;
        }
        m0(iterable, sb, "\n", "", "", -1, "...", c0034x);
    }

    public static String o0(Iterable iterable, String str, String str2, String str3, c cVar, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i2 & 2) != 0 ? "" : str2;
        String str6 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 32) != 0) {
            cVar = null;
        }
        j.e(iterable, "<this>");
        j.e(str4, "separator");
        j.e(str5, "prefix");
        j.e(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        m0(iterable, sb, str4, str5, str6, -1, "...", cVar);
        String string = sb.toString();
        j.d(string, "toString(...)");
        return string;
    }

    public static Object p0(List list) {
        j.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(m.Z(list));
    }

    public static Object q0(List list) {
        j.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static ArrayList r0(Collection collection, Object obj) {
        j.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList s0(Collection collection, List list) {
        j.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static List t0(Iterable iterable, int i2) {
        j.e(iterable, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        t tVar = t.f6911h;
        if (i2 == 0) {
            return tVar;
        }
        if (iterable instanceof Collection) {
            if (i2 >= ((Collection) iterable).size()) {
                return w0(iterable);
            }
            if (i2 == 1) {
                return a.F(j0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : a.F(arrayList.get(0));
        }
        return tVar;
    }

    public static final void u0(Iterable iterable, AbstractCollection abstractCollection) {
        j.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] v0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Number) it.next()).intValue();
            i2++;
        }
        return iArr;
    }

    public static List w0(Iterable iterable) {
        ArrayList arrayListX0;
        j.e(iterable, "<this>");
        boolean z2 = iterable instanceof Collection;
        t tVar = t.f6911h;
        if (z2) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return tVar;
            }
            if (size != 1) {
                return x0(collection);
            }
            return a.F(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z2) {
            arrayListX0 = x0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            u0(iterable, arrayList);
            arrayListX0 = arrayList;
        }
        int size2 = arrayListX0.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListX0 : a.F(arrayListX0.get(0));
        }
        return tVar;
    }

    public static ArrayList x0(Collection collection) {
        j.e(collection, "<this>");
        return new ArrayList(collection);
    }
}
