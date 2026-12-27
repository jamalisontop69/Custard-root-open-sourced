package p027k;

import F1.j;
import S0.h;
import java.util.LinkedHashMap;
import java.util.Map;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class S {
    public final J a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f5026d;

    public S(J j2, P p, h hVar, boolean z2, Map map) {
        this.a = j2;
        this.f5024b = p;
        this.f5025c = z2;
        this.f5026d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s2 = (S) obj;
        if (!j.a(this.a, s2.a) || !j.a(this.f5024b, s2.f5024b) || !j.a(null, null)) {
            return false;
        }
        s2.getClass();
        return j.a(null, null) && this.f5025c == s2.f5025c && j.a(this.f5026d, s2.f5026d);
    }

    public final int hashCode() {
        J j2 = this.a;
        int iHashCode = (j2 == null ? 0 : j2.hashCode()) * 31;
        P p = this.f5024b;
        return this.f5026d.hashCode() + B.j.d((((iHashCode + (p == null ? 0 : p.hashCode())) * 961) + 0) * 31, 31, this.f5025c);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.f5024b + ", changeSize=null, scale=" + ((Object) null) + ", hold=" + this.f5025c + ", effectsMap=" + this.f5026d + ')';
    }

    public /* synthetic */ S(J j2, P p, h hVar, boolean z2, LinkedHashMap linkedHashMap, int i2) {
        this((i2 & 1) != 0 ? null : j2, (i2 & 2) != 0 ? null : p, (i2 & 8) != 0 ? null : hVar, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? u.f6912h : linkedHashMap);
    }
}
