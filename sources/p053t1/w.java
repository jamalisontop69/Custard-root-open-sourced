package p053t1;

import F1.j;
import S1.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p050s1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends x {
    public static final void c0(HashMap map, f[] fVarArr) {
        for (f fVar : fVarArr) {
            map.put(fVar.f6499h, fVar.f6500i);
        }
    }

    public static List d0(ConcurrentHashMap concurrentHashMap) {
        j.e(concurrentHashMap, "<this>");
        int size = concurrentHashMap.size();
        t tVar = t.f6911h;
        if (size == 0) {
            return tVar;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (!it.hasNext()) {
            return tVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return a.F(new f(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        arrayList.add(new f(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new f(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
