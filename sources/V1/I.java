package V1;

/* JADX INFO: loaded from: classes.dex */
public final class I {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f3087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3090i;

    public I(String str, String str2, String str3, String str4, String str5, K k2, String str6, String str7, String str8, int i2) {
        k2 = (i2 & 32) != 0 ? K.f3094h : k2;
        str6 = (i2 & 64) != 0 ? "" : str6;
        str7 = (i2 & 128) != 0 ? "" : str7;
        str8 = (i2 & 256) != 0 ? "" : str8;
        F1.j.e(k2, "kind");
        F1.j.e(str6, "onCmd");
        F1.j.e(str7, "offCmd");
        F1.j.e(str8, "actionCmd");
        this.a = str;
        this.f3083b = str2;
        this.f3084c = str3;
        this.f3085d = str4;
        this.f3086e = str5;
        this.f3087f = k2;
        this.f3088g = str6;
        this.f3089h = str7;
        this.f3090i = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i2 = (I) obj;
        return F1.j.a(this.a, i2.a) && F1.j.a(this.f3083b, i2.f3083b) && F1.j.a(this.f3084c, i2.f3084c) && F1.j.a(this.f3085d, i2.f3085d) && F1.j.a(this.f3086e, i2.f3086e) && this.f3087f == i2.f3087f && F1.j.a(this.f3088g, i2.f3088g) && F1.j.a(this.f3089h, i2.f3089h) && F1.j.a(this.f3090i, i2.f3090i);
    }

    public final int hashCode() {
        return this.f3090i.hashCode() + B.j.c(B.j.c((this.f3087f.hashCode() + B.j.c(B.j.c(B.j.c(B.j.c(this.a.hashCode() * 31, 31, this.f3083b), 31, this.f3084c), 31, this.f3085d), 31, this.f3086e)) * 31, 31, this.f3088g), 31, this.f3089h);
    }

    public final String toString() {
        return "Tweak(id=" + this.a + ", label=" + this.f3083b + ", desc=" + this.f3084c + ", category=" + this.f3085d + ", sub=" + this.f3086e + ", kind=" + this.f3087f + ", onCmd=" + this.f3088g + ", offCmd=" + this.f3089h + ", actionCmd=" + this.f3090i + ")";
    }
}
