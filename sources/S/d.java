package S;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2736j = new d(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f2737k = new d(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2738i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, int i3) {
        super(i2);
        this.f2738i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f2738i) {
            case 0:
                h hVar = (h) obj2;
                Map map = hVar.a;
                F1.j.e(map, "<this>");
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                for (f fVar : hVar.f2748b.values()) {
                    if (fVar.f2742b) {
                        Map mapE = fVar.f2743c.e();
                        boolean zIsEmpty = mapE.isEmpty();
                        Object obj3 = fVar.a;
                        if (zIsEmpty) {
                            linkedHashMap.remove(obj3);
                        } else {
                            linkedHashMap.put(obj3, mapE);
                        }
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return null;
                }
                return linkedHashMap;
            default:
                return obj2;
        }
    }
}
