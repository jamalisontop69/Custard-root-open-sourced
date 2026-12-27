package N0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f2334c = new o(p031l0.c.D(0), p031l0.c.D(0));
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2335b;

    public o(long j2, long j3) {
        this.a = j2;
        this.f2335b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return O0.m.a(this.a, oVar.a) && O0.m.a(this.f2335b, oVar.f2335b);
    }

    public final int hashCode() {
        O0.n[] nVarArr = O0.m.f2391b;
        return Long.hashCode(this.f2335b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) O0.m.d(this.a)) + ", restLine=" + ((Object) O0.m.d(this.f2335b)) + ')';
    }
}
