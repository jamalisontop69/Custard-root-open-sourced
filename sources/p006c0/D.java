package p006c0;

import F1.j;
import p003b0.d;

/* JADX INFO: loaded from: classes.dex */
public final class D extends F {
    public final d a;

    public D(d dVar) {
        this.a = dVar;
    }

    @Override // p006c0.F
    public final d a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return j.a(this.a, ((D) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
