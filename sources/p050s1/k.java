package p050s1;

import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f6506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f6508j;

    public k(Object obj, Object obj2, Object obj3) {
        this.f6506h = obj;
        this.f6507i = obj2;
        this.f6508j = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return j.a(this.f6506h, kVar.f6506h) && j.a(this.f6507i, kVar.f6507i) && j.a(this.f6508j, kVar.f6508j);
    }

    public final int hashCode() {
        Object obj = this.f6506h;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f6507i;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f6508j;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f6506h + ", " + this.f6507i + ", " + this.f6508j + ')';
    }
}
