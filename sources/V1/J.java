package V1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class J {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3093d;

    public J(String str, String str2, String str3, List list) {
        this.a = str;
        this.f3091b = str2;
        this.f3092c = str3;
        this.f3093d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return F1.j.a(this.a, j2.a) && F1.j.a(this.f3091b, j2.f3091b) && F1.j.a(this.f3092c, j2.f3092c) && F1.j.a(this.f3093d, j2.f3093d);
    }

    public final int hashCode() {
        return this.f3093d.hashCode() + B.j.c(B.j.c(this.a.hashCode() * 31, 31, this.f3091b), 31, this.f3092c);
    }

    public final String toString() {
        return "TweakCategory(id=" + this.a + ", label=" + this.f3091b + ", desc=" + this.f3092c + ", subs=" + this.f3093d + ")";
    }
}
