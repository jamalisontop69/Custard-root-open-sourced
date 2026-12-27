package C;

/* JADX INFO: renamed from: C.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028q {
    public final C0027p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0027p f413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f414c;

    public C0028q(C0027p c0027p, C0027p c0027p2, boolean z2) {
        this.a = c0027p;
        this.f413b = c0027p2;
        this.f414c = z2;
    }

    public static C0028q a(C0028q c0028q, C0027p c0027p, C0027p c0027p2, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            c0027p = c0028q.a;
        }
        if ((i2 & 2) != 0) {
            c0027p2 = c0028q.f413b;
        }
        c0028q.getClass();
        return new C0028q(c0027p, c0027p2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0028q)) {
            return false;
        }
        C0028q c0028q = (C0028q) obj;
        return F1.j.a(this.a, c0028q.a) && F1.j.a(this.f413b, c0028q.f413b) && this.f414c == c0028q.f414c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f414c) + ((this.f413b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.f413b + ", handlesCrossed=" + this.f414c + ')';
    }
}
