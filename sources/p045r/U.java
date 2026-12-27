package p045r;

import F1.j;
import J.C0114d;
import J.C0135n0;
import J.Z;
import O0.b;
import O0.k;

/* JADX INFO: loaded from: classes.dex */
public final class U implements V {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0135n0 f6168b;

    public U(F f2, String str) {
        this.a = str;
        this.f6168b = C0114d.M(f2, Z.f1892m);
    }

    @Override // p045r.V
    public final int a(b bVar) {
        return e().f6141b;
    }

    @Override // p045r.V
    public final int b(b bVar, k kVar) {
        return e().f6142c;
    }

    @Override // p045r.V
    public final int c(b bVar) {
        return e().f6143d;
    }

    @Override // p045r.V
    public final int d(b bVar, k kVar) {
        return e().a;
    }

    public final F e() {
        return (F) this.f6168b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof U) {
            return j.a(e(), ((U) obj).e());
        }
        return false;
    }

    public final void f(F f2) {
        this.f6168b.setValue(f2);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().f6141b);
        sb.append(", right=");
        sb.append(e().f6142c);
        sb.append(", bottom=");
        return B.j.i(sb, e().f6143d, ')');
    }
}
