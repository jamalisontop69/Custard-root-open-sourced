package M1;

/* JADX INFO: renamed from: M1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0182p {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.c f2270b;

    public C0182p(Object obj, E1.c cVar) {
        this.a = obj;
        this.f2270b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0182p)) {
            return false;
        }
        C0182p c0182p = (C0182p) obj;
        return F1.j.a(this.a, c0182p.a) && F1.j.a(this.f2270b, c0182p.f2270b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.f2270b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.f2270b + ')';
    }
}
