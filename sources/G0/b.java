package G0;

import F1.j;
import F1.x;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p053t1.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final H0.a a = new H0.a(3, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1346b = new HashMap(0, 0.75f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f1347c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1350f;

    public final Object a(Object obj) {
        synchronized (this.a) {
            Object obj2 = this.f1346b.get(obj);
            if (obj2 == null) {
                this.f1350f++;
                return null;
            }
            this.f1347c.remove(obj);
            this.f1347c.add(obj);
            this.f1349e++;
            return obj2;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        Object objJ0;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (this.a) {
            try {
                this.f1348d = d() + 1;
                objPut = this.f1346b.put(obj, obj2);
                if (objPut != null) {
                    this.f1348d = d() - 1;
                }
                if (this.f1347c.contains(obj)) {
                    this.f1347c.remove(obj);
                }
                this.f1347c.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (this.a) {
                try {
                    if (d() >= 0 && (!this.f1346b.isEmpty() || d() == 0)) {
                        if (this.f1346b.isEmpty() != this.f1347c.isEmpty()) {
                            break;
                        }
                        if (d() <= 16 || this.f1346b.isEmpty()) {
                            objJ0 = null;
                            obj3 = null;
                        } else {
                            objJ0 = l.j0(this.f1347c);
                            obj3 = this.f1346b.get(objJ0);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            x.c(this.f1346b).remove(objJ0);
                            x.a(this.f1347c).remove(objJ0);
                            int iD = d();
                            j.b(objJ0);
                            this.f1348d = iD - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objJ0 == null && obj3 == null) {
                return objPut;
            }
            j.b(objJ0);
            j.b(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public final Object c(Object obj) {
        Object objRemove;
        synchronized (this.a) {
            objRemove = this.f1346b.remove(obj);
            this.f1347c.remove(obj);
            if (objRemove != null) {
                this.f1348d = d() - 1;
            }
        }
        return objRemove;
    }

    public final int d() {
        int i2;
        synchronized (this.a) {
            i2 = this.f1348d;
        }
        return i2;
    }

    public final String toString() {
        String str;
        synchronized (this.a) {
            try {
                int i2 = this.f1349e;
                int i3 = this.f1350f + i2;
                str = "LruCache[maxSize=16,hits=" + this.f1349e + ",misses=" + this.f1350f + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
