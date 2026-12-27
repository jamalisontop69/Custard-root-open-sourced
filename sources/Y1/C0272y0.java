package Y1;

/* JADX INFO: renamed from: Y1.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272y0 {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC0270x0 f3876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3877d;

    public C0272y0(String str, String str2, EnumC0270x0 enumC0270x0, String str3) {
        this.a = str;
        this.f3875b = str2;
        this.f3876c = enumC0270x0;
        this.f3877d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0272y0)) {
            return false;
        }
        C0272y0 c0272y0 = (C0272y0) obj;
        return F1.j.a(this.a, c0272y0.a) && F1.j.a(this.f3875b, c0272y0.f3875b) && this.f3876c == c0272y0.f3876c && F1.j.a(this.f3877d, c0272y0.f3877d);
    }

    public final int hashCode() {
        int iHashCode = (this.f3876c.hashCode() + B.j.c(this.a.hashCode() * 31, 31, this.f3875b)) * 31;
        String str = this.f3877d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "SettingsRowSpec(title=" + this.a + ", desc=" + this.f3875b + ", kind=" + this.f3876c + ", action=" + this.f3877d + ")";
    }
}
