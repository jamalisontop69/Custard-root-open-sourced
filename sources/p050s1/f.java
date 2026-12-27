package p050s1;

import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f6499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6500i;

    public f(Object obj, Object obj2) {
        this.f6499h = obj;
        this.f6500i = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return j.a(this.f6499h, fVar.f6499h) && j.a(this.f6500i, fVar.f6500i);
    }

    public final int hashCode() {
        Object obj = this.f6499h;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f6500i;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f6499h + ", " + this.f6500i + ')';
    }
}
