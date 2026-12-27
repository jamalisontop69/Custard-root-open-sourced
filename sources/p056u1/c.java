package p056u1;

import E1.e;
import F1.j;
import F1.x;
import M1.AbstractC0186u;
import R1.g;
import java.util.Collection;
import java.util.List;
import p062w1.d;
import p062w1.f;
import p062w1.i;
import p065x1.b;
import p068y1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final boolean a(Object[] objArr, int i2, int i3, List list) {
        if (i3 != list.size()) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!j.a(objArr[i2 + i4], list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public static final String b(Object[] objArr, int i2, int i3, Collection collection) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        j.d(string, "toString(...)");
        return string;
    }

    public static int c(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d d(e eVar, Object obj, d dVar) {
        j.e(eVar, "<this>");
        j.e(dVar, "completion");
        if (eVar instanceof a) {
            return ((a) eVar).l(obj, dVar);
        }
        i iVarV = dVar.v();
        return iVarV == p062w1.j.f7487h ? new b(eVar, obj, dVar) : new p065x1.c(dVar, iVarV, eVar, obj);
    }

    public static d e(d dVar) {
        j.e(dVar, "<this>");
        p068y1.c cVar = dVar instanceof p068y1.c ? (p068y1.c) dVar : null;
        if (cVar == null) {
            return dVar;
        }
        d dVar2 = cVar.f7856j;
        if (dVar2 != null) {
            return dVar2;
        }
        f fVar = (f) cVar.v().n(p062w1.e.f7485h);
        d gVar = fVar != null ? new g((AbstractC0186u) fVar, cVar) : cVar;
        cVar.f7856j = gVar;
        return gVar;
    }

    public static Object f(e eVar, Object obj, d dVar) {
        j.e(eVar, "<this>");
        i iVarV = dVar.v();
        Object dVar2 = iVarV == p062w1.j.f7487h ? new p065x1.d(dVar) : new p065x1.e(dVar, iVarV);
        x.d(2, eVar);
        return eVar.i(obj, dVar2);
    }
}
