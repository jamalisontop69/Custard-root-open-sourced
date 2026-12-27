package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class V implements InterfaceC0385m {
    public final InterfaceC0385m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5145b;

    public V(C c2, long j2) {
        this.a = c2;
        this.f5145b = j2;
    }

    @Override // p030l.InterfaceC0385m
    public final q0 a(o0 o0Var) {
        return new W(this.a.a(o0Var), this.f5145b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V)) {
            return false;
        }
        V v2 = (V) obj;
        return v2.f5145b == this.f5145b && j.a(v2.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f5145b) + (this.a.hashCode() * 31);
    }
}
