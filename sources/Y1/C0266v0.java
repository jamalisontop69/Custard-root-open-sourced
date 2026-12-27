package Y1;

import java.util.List;

/* JADX INFO: renamed from: Y1.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0266v0 {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3827c;

    public C0266v0(String str, String str2, List list) {
        this.a = str;
        this.f3826b = str2;
        this.f3827c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0266v0)) {
            return false;
        }
        C0266v0 c0266v0 = (C0266v0) obj;
        return F1.j.a(this.a, c0266v0.a) && F1.j.a(this.f3826b, c0266v0.f3826b) && F1.j.a(this.f3827c, c0266v0.f3827c);
    }

    public final int hashCode() {
        return this.f3827c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3826b);
    }

    public final String toString() {
        return "SettingsGroup(label=" + this.a + ", desc=" + this.f3826b + ", rows=" + this.f3827c + ")";
    }
}
