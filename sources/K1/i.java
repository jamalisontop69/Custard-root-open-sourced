package K1;

import A.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends j {
    public static Object X(d dVar) {
        c cVar = new c(dVar);
        if (cVar.hasNext()) {
            return cVar.next();
        }
        return null;
    }

    public static g Y(Object obj, E1.c cVar) {
        return obj == null ? b.a : new f(0, cVar, new y(obj, 12));
    }

    public static d Z(g gVar, E1.c cVar) {
        return new d(new f(1, cVar, gVar), false, m.f2152i);
    }

    public static List a0(g gVar) {
        Iterator it = gVar.iterator();
        if (!it.hasNext()) {
            return t.f6911h;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return S1.a.F(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
