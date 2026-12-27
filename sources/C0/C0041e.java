package C0;

import p030l.AbstractC0382j;

/* JADX INFO: renamed from: C0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0041e {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f543d;

    public C0041e(Object obj, int i2, int i3, String str) {
        this.a = obj;
        this.f541b = i2;
        this.f542c = i3;
        this.f543d = str;
        if (i2 > i3) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0041e)) {
            return false;
        }
        C0041e c0041e = (C0041e) obj;
        return F1.j.a(this.a, c0041e.a) && this.f541b == c0041e.f541b && this.f542c == c0041e.f542c && F1.j.a(this.f543d, c0041e.f543d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.f543d.hashCode() + AbstractC0382j.a(this.f542c, AbstractC0382j.a(this.f541b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.f541b + ", end=" + this.f542c + ", tag=" + this.f543d + ')';
    }

    public C0041e(int i2, int i3, Object obj) {
        this(obj, i2, i3, "");
    }
}
