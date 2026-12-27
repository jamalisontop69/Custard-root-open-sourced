package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends c implements g, J1.a, p050s1.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f798o;

    public h(int i2, Class cls, String str, String str2, int i3) {
        this(i2, i3, cls, b.f788h, str, str2);
    }

    @Override // F1.c
    public final J1.a a() {
        v.a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f792k.equals(hVar.f792k) && this.f793l.equals(hVar.f793l) && this.f798o == hVar.f798o && this.f797n == hVar.f797n && j.a(this.f790i, hVar.f790i) && j.a(c(), hVar.c());
        }
        if (!(obj instanceof h)) {
            return false;
        }
        J1.a aVar = this.f789h;
        if (aVar == null) {
            a();
            this.f789h = this;
            this = this;
        } else {
            r4 = aVar;
        }
        return obj.equals(r4);
    }

    public final int hashCode() {
        return this.f793l.hashCode() + B.j.c(c() == null ? 0 : c().hashCode() * 31, 31, this.f792k);
    }

    @Override // F1.g
    public final int j() {
        return this.f797n;
    }

    public final String toString() {
        J1.a aVar = this.f789h;
        if (aVar == null) {
            a();
            this.f789h = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f792k;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public h(int i2, int i3, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f797n = i2;
        this.f798o = 0;
    }
}
