package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends c implements J1.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f800n;

    public p(Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f800n = false;
    }

    public final J1.a d() {
        if (this.f800n) {
            return this;
        }
        J1.a aVarA = this.f789h;
        if (aVarA == null) {
            aVarA = a();
            this.f789h = aVarA;
        }
        return aVarA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return c().equals(pVar.c()) && this.f792k.equals(pVar.f792k) && this.f793l.equals(pVar.f793l) && j.a(this.f790i, pVar.f790i);
        }
        if (obj instanceof J1.d) {
            return obj.equals(d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f793l.hashCode() + B.j.c(c().hashCode() * 31, 31, this.f792k);
    }

    public final String toString() {
        J1.a aVarD = d();
        if (aVarD != this) {
            return aVarD.toString();
        }
        return "property " + this.f792k + " (Kotlin reflection is not available)";
    }
}
