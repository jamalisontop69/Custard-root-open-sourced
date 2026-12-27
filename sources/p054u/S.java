package p054u;

import E1.e;
import F1.k;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class S extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final S f6967i = new S(2);

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        Map mapE = ((T) obj2).e();
        if (mapE.isEmpty()) {
            return null;
        }
        return mapE;
    }
}
