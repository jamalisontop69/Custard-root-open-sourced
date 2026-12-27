package W1;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3233c;

    public n(String str, String str2, String str3) {
        F1.j.e(str2, "incremental");
        F1.j.e(str3, "kernel");
        this.a = str;
        this.f3232b = str2;
        this.f3233c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return F1.j.a(this.a, nVar.a) && F1.j.a(this.f3232b, nVar.f3232b) && F1.j.a(this.f3233c, nVar.f3233c);
    }

    public final int hashCode() {
        return this.f3233c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3232b);
    }

    public final String toString() {
        return "DeviceInfo(device=" + this.a + ", incremental=" + this.f3232b + ", kernel=" + this.f3233c + ")";
    }
}
