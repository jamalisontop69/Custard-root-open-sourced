package p050s1;

import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f6502h;

    public static final Throwable a(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).f6501h;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return j.a(this.f6502h, ((i) obj).f6502h);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f6502h;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f6502h;
        if (obj instanceof h) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }
}
