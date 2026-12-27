package p021i;

import F1.j;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: i.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0351f extends H implements Map {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0346a f4909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0348c f4910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0350e f4911m;

    @Override // java.util.Map
    public final Set entrySet() {
        C0346a c0346a = this.f4909k;
        if (c0346a != null) {
            return c0346a;
        }
        C0346a c0346a2 = new C0346a(this);
        this.f4909k = c0346a2;
        return c0346a2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i2 = this.f4893j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i2 != this.f4893j;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0348c c0348c = this.f4910l;
        if (c0348c != null) {
            return c0348c;
        }
        C0348c c0348c2 = new C0348c(this);
        this.f4910l = c0348c2;
        return c0348c2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f4893j;
        int i2 = this.f4893j;
        int[] iArr = this.f4891h;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            j.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f4891h = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4892i, size * 2);
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f4892i = objArrCopyOf;
        }
        if (this.f4893j != i2) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0350e c0350e = this.f4911m;
        if (c0350e != null) {
            return c0350e;
        }
        C0350e c0350e2 = new C0350e(this);
        this.f4911m = c0350e2;
        return c0350e2;
    }
}
