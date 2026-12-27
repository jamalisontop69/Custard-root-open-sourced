package p050s1;

import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Throwable f6501h;

    public h(Throwable th) {
        j.e(th, "exception");
        this.f6501h = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (j.a(this.f6501h, ((h) obj).f6501h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6501h.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f6501h + ')';
    }
}
