package J;

/* JADX INFO: loaded from: classes.dex */
public final class T {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1866b;

    public T(Integer num, Object obj) {
        this.a = num;
        this.f1866b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t2 = (T) obj;
        return F1.j.a(this.a, t2.a) && F1.j.a(this.f1866b, t2.f1866b);
    }

    public final int hashCode() {
        int iHashCode;
        Object obj = this.a;
        int iHashCode2 = 0;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        int i2 = iHashCode * 31;
        Object obj2 = this.f1866b;
        if (obj2 instanceof Enum) {
            iHashCode2 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return iHashCode2 + i2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.a + ", right=" + this.f1866b + ')';
    }
}
