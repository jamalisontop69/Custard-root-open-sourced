package p030l;

import java.util.LinkedHashMap;
import java.util.Map;
import p050s1.f;
import p053t1.w;
import p053t1.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {
    public static final Map a;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        o0 o0Var = p0.f5288b;
        Float fValueOf2 = Float.valueOf(1.0f);
        f[] fVarArr = {new f(o0Var, fValueOf2), new f(p0.f5294h, fValueOf2), new f(p0.f5293g, fValueOf2), new f(p0.a, Float.valueOf(0.01f)), new f(p0.f5295i, fValueOf), new f(p0.f5291e, fValueOf), new f(p0.f5292f, fValueOf), new f(p0.f5289c, Float.valueOf(0.1f)), new f(p0.f5290d, Float.valueOf(0.1f))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(x.b0(9));
        w.c0(linkedHashMap, fVarArr);
        a = linkedHashMap;
    }
}
