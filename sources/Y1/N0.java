package Y1;

import p019h0.C0341f;

/* JADX INFO: loaded from: classes.dex */
public final class N0 {
    public final V1.z a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0341f f3433c;

    public N0(V1.z zVar, String str, C0341f c0341f) {
        this.a = zVar;
        this.f3432b = str;
        this.f3433c = c0341f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        N0 n2 = (N0) obj;
        return this.a == n2.a && F1.j.a(this.f3432b, n2.f3432b) && F1.j.a(this.f3433c, n2.f3433c);
    }

    public final int hashCode() {
        return this.f3433c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3432b);
    }

    public final String toString() {
        return "ShellShortcut(screen=" + this.a + ", label=" + this.f3432b + ", icon=" + this.f3433c + ")";
    }
}
