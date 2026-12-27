package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements f0 {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5241b;

    public g0(Object obj, Object obj2) {
        this.a = obj;
        this.f5241b = obj2;
    }

    @Override // p030l.f0
    public final Object a() {
        return this.a;
    }

    @Override // p030l.f0
    public final Object c() {
        return this.f5241b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (j.a(this.a, f0Var.a())) {
                if (j.a(this.f5241b, f0Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f5241b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
