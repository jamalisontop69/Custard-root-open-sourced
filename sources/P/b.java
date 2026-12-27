package P;

import K1.e;
import M.c;
import java.util.Iterator;
import p053t1.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f2434k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O.c f2437j;

    static {
        Q.b bVar = Q.b.a;
        f2434k = new b(bVar, bVar, O.c.f2350j);
    }

    public b(Object obj, Object obj2, O.c cVar) {
        this.f2435h = obj;
        this.f2436i = obj2;
        this.f2437j = cVar;
    }

    @Override // p053t1.b
    public final int a() {
        O.c cVar = this.f2437j;
        cVar.getClass();
        return cVar.f2352i;
    }

    @Override // p053t1.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2437j.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e(this.f2435h, this.f2437j);
    }
}
