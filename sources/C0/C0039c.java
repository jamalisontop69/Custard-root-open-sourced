package C0;

import p030l.AbstractC0382j;

/* JADX INFO: renamed from: C0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0039c {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f537d;

    public /* synthetic */ C0039c(int i2, int i3, Object obj) {
        this(obj, i2, i3, "");
    }

    public final C0041e a(int i2) {
        int i3 = this.f536c;
        if (i3 != Integer.MIN_VALUE) {
            i2 = i3;
        }
        if (i2 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first".toString());
        }
        return new C0041e(this.a, this.f535b, i2, this.f537d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0039c)) {
            return false;
        }
        C0039c c0039c = (C0039c) obj;
        return F1.j.a(this.a, c0039c.a) && this.f535b == c0039c.f535b && this.f536c == c0039c.f536c && F1.j.a(this.f537d, c0039c.f537d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.f537d.hashCode() + AbstractC0382j.a(this.f536c, AbstractC0382j.a(this.f535b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.a + ", start=" + this.f535b + ", end=" + this.f536c + ", tag=" + this.f537d + ')';
    }

    public C0039c(Object obj, int i2, int i3, String str) {
        this.a = obj;
        this.f535b = i2;
        this.f536c = i3;
        this.f537d = str;
    }
}
