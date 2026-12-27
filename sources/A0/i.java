package A0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p055u0.M;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterable, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f125h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f127j;

    public final boolean a(t tVar) {
        return this.f125h.containsKey(tVar);
    }

    public final Object b(t tVar) {
        Object obj = this.f125h.get(tVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + tVar + " - consider getOrElse or getOrNull");
    }

    public final void c(t tVar, Object obj) {
        boolean z2 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f125h;
        if (!z2 || !linkedHashMap.containsKey(tVar)) {
            linkedHashMap.put(tVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(tVar);
        F1.j.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.a;
        if (str == null) {
            str = aVar.a;
        }
        p050s1.c cVar = aVar2.f90b;
        if (cVar == null) {
            cVar = aVar.f90b;
        }
        linkedHashMap.put(tVar, new a(str, cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return F1.j.a(this.f125h, iVar.f125h) && this.f126i == iVar.f126i && this.f127j == iVar.f127j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f127j) + B.j.d(this.f125h.hashCode() * 31, 31, this.f126i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f125h.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f126i) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f127j) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f125h.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(tVar.a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return M.x(this) + "{ " + ((Object) sb) + " }";
    }
}
