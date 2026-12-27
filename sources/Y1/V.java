package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class V {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3503c;

    public V(String str, String str2, String str3) {
        F1.j.e(str2, "tag");
        F1.j.e(str3, "message");
        this.a = str;
        this.f3502b = str2;
        this.f3503c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v2 = (V) obj;
        return F1.j.a(this.a, v2.a) && F1.j.a(this.f3502b, v2.f3502b) && F1.j.a(this.f3503c, v2.f3503c);
    }

    public final int hashCode() {
        return this.f3503c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3502b);
    }

    public final String toString() {
        return "LogLine(time=" + this.a + ", tag=" + this.f3502b + ", message=" + this.f3503c + ")";
    }
}
