package V1;

/* JADX INFO: loaded from: classes.dex */
public final class L {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3098c;

    public L(String str, String str2, String str3) {
        this.a = str;
        this.f3097b = str2;
        this.f3098c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l2 = (L) obj;
        return F1.j.a(this.a, l2.a) && F1.j.a(this.f3097b, l2.f3097b) && F1.j.a(this.f3098c, l2.f3098c);
    }

    public final int hashCode() {
        return this.f3098c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3097b);
    }

    public final String toString() {
        return "TweakSub(id=" + this.a + ", label=" + this.f3097b + ", desc=" + this.f3098c + ")";
    }
}
