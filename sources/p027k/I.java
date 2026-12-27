package p027k;

import F1.j;
import S0.h;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f5016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I f5017c;
    public final S a;

    static {
        LinkedHashMap linkedHashMap = null;
        J j2 = null;
        P p = null;
        h hVar = null;
        f5016b = new I(new S(j2, p, hVar, false, linkedHashMap, 63));
        f5017c = new I(new S(j2, p, hVar, true, linkedHashMap, 47));
    }

    public I(S s2) {
        this.a = s2;
    }

    public final I a(I i2) {
        S s2 = i2.a;
        J j2 = s2.a;
        S s3 = this.a;
        if (j2 == null) {
            j2 = s3.a;
        }
        P p = s2.f5024b;
        if (p == null) {
            p = s3.f5024b;
        }
        P p2 = p;
        s3.getClass();
        S s4 = i2.a;
        s4.getClass();
        s3.getClass();
        boolean z2 = s4.f5025c || s3.f5025c;
        Map map = s3.f5026d;
        j.e(map, "<this>");
        Map map2 = s4.f5026d;
        j.e(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new I(new S(j2, p2, null, z2, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof I) && j.a(((I) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(f5016b)) {
            return "ExitTransition.None";
        }
        if (equals(f5017c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(s2.f5025c);
        return sb.toString();
    }
}
