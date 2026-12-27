package p010e0;

import F1.j;
import O0.b;
import O0.k;
import p003b0.f;
import p006c0.InterfaceC0315q;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f4582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0315q f4583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4584d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.a, aVar.a) && this.f4582b == aVar.f4582b && j.a(this.f4583c, aVar.f4583c) && f.a(this.f4584d, aVar.f4584d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4584d) + ((this.f4583c.hashCode() + ((this.f4582b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.a + ", layoutDirection=" + this.f4582b + ", canvas=" + this.f4583c + ", size=" + ((Object) f.f(this.f4584d)) + ')';
    }
}
