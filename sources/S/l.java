package S;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k {
    public final E1.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2754c;

    public l(Map map, E1.c cVar) {
        this.a = cVar;
        this.f2753b = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        this.f2754c = new LinkedHashMap();
    }

    @Override // S.k
    public final j a(String str, E1.a aVar) {
        int length = str.length();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z2 = true;
                break;
            }
            if (!K1.j.J(str.charAt(i2))) {
                break;
            }
            i2++;
        }
        if (!(!z2)) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.f2754c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(aVar);
        return new I0.n(this, str, aVar);
    }

    @Override // S.k
    public final Object b(String str) {
        LinkedHashMap linkedHashMap = this.f2753b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // S.k
    public final boolean d(Object obj) {
        return ((Boolean) this.a.k(obj)).booleanValue();
    }

    @Override // S.k
    public final Map e() {
        LinkedHashMap linkedHashMap = this.f2753b;
        F1.j.e(linkedHashMap, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : this.f2754c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objB = ((E1.a) list.get(0)).b();
                if (objB == null) {
                    continue;
                } else {
                    if (!d(objB)) {
                        throw new IllegalStateException(p031l0.c.w(objB).toString());
                    }
                    linkedHashMap2.put(str, p053t1.m.Y(objB));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    Object objB2 = ((E1.a) list.get(i2)).b();
                    if (objB2 != null && !d(objB2)) {
                        throw new IllegalStateException(p031l0.c.w(objB2).toString());
                    }
                    arrayList.add(objB2);
                }
                linkedHashMap2.put(str, arrayList);
            }
        }
        return linkedHashMap2;
    }
}
