package C0;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f592c = new w(0, false);
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f593b;

    public w() {
        this.a = false;
        this.f593b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && this.f593b == wVar.f593b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f593b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.a + ", emojiSupportMatch=" + ((Object) C0046j.a(this.f593b)) + ')';
    }

    public w(int i2, boolean z2) {
        this.a = z2;
        this.f593b = i2;
    }
}
