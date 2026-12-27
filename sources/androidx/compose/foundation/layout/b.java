package androidx.compose.foundation.layout;

import F1.j;
import V.g;
import V.o;
import p045r.InterfaceC0495s;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0495s {
    public final O0.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4067b;

    public b(long j2, O0.b bVar) {
        this.a = bVar;
        this.f4067b = j2;
    }

    @Override // p045r.InterfaceC0495s
    public final o a(g gVar) {
        return new BoxChildDataElement(gVar);
    }

    public final float b() {
        long j2 = this.f4067b;
        if (!O0.a.d(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.W(O0.a.h(j2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.a, bVar.a) && O0.a.b(this.f4067b, bVar.f4067b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4067b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + ((Object) O0.a.k(this.f4067b)) + ')';
    }
}
