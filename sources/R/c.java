package R;

import F1.j;
import J.AbstractC0146t0;
import J.Z0;
import O.i;
import O.n;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractMap implements Map, G1.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q.b f2597h = new Q.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f2598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f2602m;

    public c(d dVar) {
        this.f2598i = dVar.f2351h;
        this.f2601l = dVar.f2352i;
        this.f2602m = dVar;
    }

    public final d a() {
        n nVar = this.f2598i;
        d dVar = this.f2602m;
        if (nVar != dVar.f2351h) {
            this.f2597h = new Q.b();
            dVar = new d(this.f2598i, this.f2601l);
        }
        this.f2602m = dVar;
        return dVar;
    }

    public final boolean b(Object obj) {
        return this.f2598i.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.f2598i.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f2598i = n.f2369e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0146t0) {
            return b((AbstractC0146t0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Z0) {
            return super.containsValue((Z0) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f2599j = null;
        n nVarN = this.f2598i.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (nVarN == null) {
            nVarN = n.f2369e;
        }
        this.f2598i = nVarN;
        return this.f2599j;
    }

    public final void e(int i2) {
        this.f2601l = i2;
        this.f2600k++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new O.f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0146t0) {
            return (Z0) c((AbstractC0146t0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0146t0) ? obj2 : (Z0) super.getOrDefault((AbstractC0146t0) obj, (Z0) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new O.f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f2599j = null;
        this.f2598i = this.f2598i.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f2599j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        O.c cVarA = null;
        O.c cVar = map instanceof O.c ? (O.c) map : null;
        if (cVar == null) {
            c cVar2 = map instanceof c ? (c) map : null;
            if (cVar2 != null) {
                cVarA = cVar2.a();
            }
        } else {
            cVarA = cVar;
        }
        if (cVarA == null) {
            super.putAll(map);
            return;
        }
        Q.a aVar = new Q.a();
        aVar.a = 0;
        int i2 = this.f2601l;
        n nVar = this.f2598i;
        n nVar2 = cVarA.f2351h;
        j.c(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f2598i = nVar.m(nVar2, 0, aVar, this);
        int i3 = (cVarA.f2352i + i2) - aVar.a;
        if (i2 != i3) {
            e(i3);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i2 = this.f2601l;
        n nVarO = this.f2598i.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (nVarO == null) {
            nVarO = n.f2369e;
        }
        this.f2598i = nVarO;
        return i2 != this.f2601l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2601l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new i(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0146t0) {
            return (Z0) d((AbstractC0146t0) obj);
        }
        return null;
    }
}
