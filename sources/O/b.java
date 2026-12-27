package O;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f2348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2349k;

    public b(g gVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f2348j = gVar;
        this.f2349k = obj2;
    }

    @Override // O.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f2349k;
    }

    @Override // O.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f2349k;
        this.f2349k = obj;
        e eVar = (e) this.f2348j.f2363i;
        R.c cVar = eVar.f2356k;
        Object obj3 = this.f2346h;
        if (cVar.containsKey(obj3)) {
            boolean z2 = eVar.f2355j;
            if (!z2) {
                cVar.put(obj3, obj);
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                o oVar = eVar.f2353h[eVar.f2354i];
                Object obj4 = oVar.f2373h[oVar.f2375j];
                cVar.put(obj3, obj);
                eVar.c(obj4 != null ? obj4.hashCode() : 0, cVar.f2598i, obj4, 0);
            }
            eVar.f2359n = cVar.f2600k;
        }
        return obj2;
    }
}
