package p045r;

import B.j;
import O0.b;
import O0.k;

/* JADX INFO: loaded from: classes.dex */
public final class B implements V {
    public final int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6128b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6129c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6130d = 0;

    @Override // p045r.V
    public final int a(b bVar) {
        return this.f6128b;
    }

    @Override // p045r.V
    public final int b(b bVar, k kVar) {
        return this.f6129c;
    }

    @Override // p045r.V
    public final int c(b bVar) {
        return this.f6130d;
    }

    @Override // p045r.V
    public final int d(b bVar, k kVar) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b2 = (B) obj;
        return this.a == b2.a && this.f6128b == b2.f6128b && this.f6129c == b2.f6129c && this.f6130d == b2.f6130d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.f6128b) * 31) + this.f6129c) * 31) + this.f6130d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.f6128b);
        sb.append(", right=");
        sb.append(this.f6129c);
        sb.append(", bottom=");
        return j.i(sb, this.f6130d, ')');
    }
}
