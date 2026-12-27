package O;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p053t1.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f2366i;

    public /* synthetic */ j(c cVar, int i2) {
        this.f2365h = i2;
        this.f2366i = cVar;
    }

    @Override // p053t1.b
    public final int a() {
        switch (this.f2365h) {
            case 0:
                c cVar = this.f2366i;
                cVar.getClass();
                return cVar.f2352i;
            default:
                c cVar2 = this.f2366i;
                cVar2.getClass();
                return cVar2.f2352i;
        }
    }

    @Override // p053t1.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f2365h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                c cVar = this.f2366i;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f2366i.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f2365h) {
            case 0:
                n nVar = this.f2366i.f2351h;
                o[] oVarArr = new o[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    oVarArr[i2] = new p(0);
                }
                return new k(nVar, oVarArr);
            default:
                n nVar2 = this.f2366i.f2351h;
                o[] oVarArr2 = new o[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    oVarArr2[i3] = new p(1);
                }
                return new k(nVar2, oVarArr2);
        }
    }
}
