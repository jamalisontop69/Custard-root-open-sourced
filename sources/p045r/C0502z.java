package p045r;

import F1.j;
import O0.b;
import O0.k;

/* JADX INFO: renamed from: r.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0502z implements V {
    public final V a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f6247b;

    public C0502z(V v2, V v3) {
        this.a = v2;
        this.f6247b = v3;
    }

    @Override // p045r.V
    public final int a(b bVar) {
        int iA = this.a.a(bVar) - this.f6247b.a(bVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // p045r.V
    public final int b(b bVar, k kVar) {
        int iB = this.a.b(bVar, kVar) - this.f6247b.b(bVar, kVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // p045r.V
    public final int c(b bVar) {
        int iC = this.a.c(bVar) - this.f6247b.c(bVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // p045r.V
    public final int d(b bVar, k kVar) {
        int iD = this.a.d(bVar, kVar) - this.f6247b.d(bVar, kVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0502z)) {
            return false;
        }
        C0502z c0502z = (C0502z) obj;
        return j.a(c0502z.a, this.a) && j.a(c0502z.f6247b, this.f6247b);
    }

    public final int hashCode() {
        return this.f6247b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.f6247b + ')';
    }
}
