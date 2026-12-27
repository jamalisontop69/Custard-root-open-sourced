package p053t1;

import E1.c;
import F1.j;
import F1.x;
import G1.a;
import G1.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends q {
    public static void f0(Collection collection, Iterable iterable) {
        j.e(collection, "<this>");
        j.e(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void g0(List list, c cVar) {
        int iZ;
        j.e(list, "<this>");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof a) && !(list instanceof b)) {
                x.f(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) cVar.k(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            return;
        }
        int iZ2 = m.Z(list);
        int i2 = 0;
        if (iZ2 >= 0) {
            int i3 = 0;
            while (true) {
                Object obj = list.get(i2);
                if (!((Boolean) cVar.k(obj)).booleanValue()) {
                    if (i3 != i2) {
                        list.set(i3, obj);
                    }
                    i3++;
                }
                if (i2 == iZ2) {
                    break;
                } else {
                    i2++;
                }
            }
            i2 = i3;
        }
        if (i2 >= list.size() || i2 > (iZ = m.Z(list))) {
            return;
        }
        while (true) {
            list.remove(iZ);
            if (iZ == i2) {
                return;
            } else {
                iZ--;
            }
        }
    }
}
