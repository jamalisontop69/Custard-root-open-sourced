package p045r;

import F1.j;
import O0.b;
import O0.k;

/* JADX INFO: loaded from: classes.dex */
public final class S implements V {
    public final V a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f6165b;

    public S(V v2, V v3) {
        this.a = v2;
        this.f6165b = v3;
    }

    @Override // p045r.V
    public final int a(b bVar) {
        return Math.max(this.a.a(bVar), this.f6165b.a(bVar));
    }

    @Override // p045r.V
    public final int b(b bVar, k kVar) {
        return Math.max(this.a.b(bVar, kVar), this.f6165b.b(bVar, kVar));
    }

    @Override // p045r.V
    public final int c(b bVar) {
        return Math.max(this.a.c(bVar), this.f6165b.c(bVar));
    }

    @Override // p045r.V
    public final int d(b bVar, k kVar) {
        return Math.max(this.a.d(bVar, kVar), this.f6165b.d(bVar, kVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s2 = (S) obj;
        return j.a(s2.a, this.a) && j.a(s2.f6165b, this.f6165b);
    }

    public final int hashCode() {
        return (this.f6165b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.f6165b + ')';
    }
}
