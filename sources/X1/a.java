package X1;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3282c;

    public a(String str, String str2, boolean z2) {
        this.a = str;
        this.f3281b = str2;
        this.f3282c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.a, aVar.a) && j.a(this.f3281b, aVar.f3281b) && this.f3282c == aVar.f3282c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3282c) + B.j.c(this.a.hashCode() * 31, 31, this.f3281b);
    }

    public final String toString() {
        return "ScriptCategory(id=" + this.a + ", name=" + this.f3281b + ", enabled=" + this.f3282c + ")";
    }
}
