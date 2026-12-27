package V;

/* JADX INFO: loaded from: classes.dex */
public final class i implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f3039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f3040c;

    public i(o oVar, o oVar2) {
        this.f3039b = oVar;
        this.f3040c = oVar2;
    }

    @Override // V.o
    public final Object a(Object obj, E1.e eVar) {
        return this.f3040c.a(this.f3039b.a(obj, eVar), eVar);
    }

    @Override // V.o
    public final boolean c(E1.c cVar) {
        return this.f3039b.c(cVar) && this.f3040c.c(cVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (F1.j.a(this.f3039b, iVar.f3039b) && F1.j.a(this.f3040c, iVar.f3040c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f3040c.hashCode() * 31) + this.f3039b.hashCode();
    }

    public final String toString() {
        return "[" + ((String) a("", h.f3038i)) + ']';
    }
}
