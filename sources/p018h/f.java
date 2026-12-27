package p018h;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f4655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakHashMap f4656j = new WeakHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4657k = 0;

    public c a(Object obj) {
        c cVar = this.f4654h;
        while (cVar != null && !cVar.f4647h.equals(obj)) {
            cVar = cVar.f4649j;
        }
        return cVar;
    }

    public Object b(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f4657k--;
        WeakHashMap weakHashMap = this.f4656j;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f4650k;
        if (cVar != null) {
            cVar.f4649j = cVarA.f4649j;
        } else {
            this.f4654h = cVarA.f4649j;
        }
        c cVar2 = cVarA.f4649j;
        if (cVar2 != null) {
            cVar2.f4650k = cVar;
        } else {
            this.f4655i = cVar;
        }
        cVarA.f4649j = null;
        cVarA.f4650k = null;
        return cVarA.f4648i;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f4657k != fVar.f4657k) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f4654h, this.f4655i, 0);
        this.f4656j.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
