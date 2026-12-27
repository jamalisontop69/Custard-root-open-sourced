package X1;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3300f;

    public d(String str, String str2, String str3, String str4, boolean z2, String str5) {
        this.a = str;
        this.f3296b = str2;
        this.f3297c = str3;
        this.f3298d = str4;
        this.f3299e = z2;
        this.f3300f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return j.a(this.a, dVar.a) && j.a(this.f3296b, dVar.f3296b) && j.a(this.f3297c, dVar.f3297c) && j.a(this.f3298d, dVar.f3298d) && this.f3299e == dVar.f3299e && j.a(this.f3300f, dVar.f3300f);
    }

    public final int hashCode() {
        int iC = B.j.c(this.a.hashCode() * 31, 31, this.f3296b);
        String str = this.f3297c;
        return this.f3300f.hashCode() + B.j.d(B.j.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f3298d), 31, this.f3299e);
    }

    public final String toString() {
        return "ScriptEntry(id=" + this.a + ", name=" + this.f3296b + ", category=" + this.f3297c + ", target=" + this.f3298d + ", enabled=" + this.f3299e + ", fileName=" + this.f3300f + ")";
    }
}
