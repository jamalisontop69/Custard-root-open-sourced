package W1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final List a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3207b;

    public c(List list, boolean z2) {
        this.a = list;
        this.f3207b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return F1.j.a(this.a, cVar.a) && this.f3207b == cVar.f3207b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3207b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Update(endpoints=" + this.a + ", done=" + this.f3207b + ")";
    }
}
