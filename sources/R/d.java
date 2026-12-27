package R;

import J.AbstractC0146t0;
import J.InterfaceC0142r0;
import J.Z0;
import O.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends O.c implements InterfaceC0142r0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f2603k = new d(n.f2369e, 0);

    @Override // O.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0146t0) {
            return super.containsKey((AbstractC0146t0) obj);
        }
        return false;
    }

    @Override // p053t1.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Z0) {
            return super.containsValue((Z0) obj);
        }
        return false;
    }

    @Override // O.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0146t0) {
            return (Z0) super.get((AbstractC0146t0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0146t0) ? obj2 : (Z0) super.getOrDefault((AbstractC0146t0) obj, (Z0) obj2);
    }
}
