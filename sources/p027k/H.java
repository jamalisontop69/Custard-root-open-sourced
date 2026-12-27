package p027k;

import F1.j;
import S0.h;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f5015b = new H(new S(null, null, null, false, null, 63));
    public final S a;

    public H(S s2) {
        this.a = s2;
    }

    public final H a(H h2) {
        h hVar = null;
        S s2 = h2.a;
        J j2 = s2.a;
        S s3 = this.a;
        if (j2 == null) {
            j2 = s3.a;
        }
        J j3 = j2;
        P p = s2.f5024b;
        if (p == null) {
            p = s3.f5024b;
        }
        s3.getClass();
        s2.getClass();
        s3.getClass();
        Map map = s3.f5026d;
        j.e(map, "<this>");
        Map map2 = s2.f5026d;
        j.e(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new H(new S(j3, p, hVar, false, linkedHashMap, 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof H) && j.a(((H) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(f5015b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        S s2 = this.a;
        J j2 = s2.a;
        sb.append(j2 != null ? j2.toString() : null);
        sb.append(",\nSlide - ");
        P p = s2.f5024b;
        sb.append(p != null ? p.toString() : null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        s2.getClass();
        sb.append((String) null);
        return sb.toString();
    }
}
