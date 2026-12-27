package O;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p053t1.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f2367h;

    public l(c cVar) {
        this.f2367h = cVar;
    }

    @Override // p053t1.b
    public final int a() {
        c cVar = this.f2367h;
        cVar.getClass();
        return cVar.f2352i;
    }

    @Override // p053t1.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2367h.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        n nVar = this.f2367h.f2351h;
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new p(2);
        }
        return new k(nVar, oVarArr);
    }
}
