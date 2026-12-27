package C0;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f594b;

    public y(x xVar, w wVar) {
        this.a = xVar;
        this.f594b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return F1.j.a(this.f594b, yVar.f594b) && F1.j.a(this.a, yVar.a);
    }

    public final int hashCode() {
        x xVar = this.a;
        int iHashCode = (xVar != null ? xVar.hashCode() : 0) * 31;
        w wVar = this.f594b;
        return iHashCode + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.f594b + ')';
    }
}
