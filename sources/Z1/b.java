package Z1;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3922d;

    public b(String str, String str2, String str3, String str4) {
        j.e(str3, "apkUrl");
        this.a = str;
        this.f3920b = str2;
        this.f3921c = str3;
        this.f3922d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.a, bVar.a) && j.a(this.f3920b, bVar.f3920b) && j.a(this.f3921c, bVar.f3921c) && j.a(this.f3922d, bVar.f3922d);
    }

    public final int hashCode() {
        return this.f3922d.hashCode() + B.j.c(B.j.c(this.a.hashCode() * 31, 31, this.f3920b), 31, this.f3921c);
    }

    public final String toString() {
        return "Release(version=" + this.a + ", label=" + this.f3920b + ", apkUrl=" + this.f3921c + ", notes=" + this.f3922d + ")";
    }
}
