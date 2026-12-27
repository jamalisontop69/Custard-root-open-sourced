package W1;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3216c;

    public h(String str, int i2, boolean z2) {
        this.a = str;
        this.f3215b = i2;
        this.f3216c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return F1.j.a(this.a, hVar.a) && this.f3215b == hVar.f3215b && this.f3216c == hVar.f3216c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3216c) + AbstractC0382j.a(this.f3215b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + ":" + this.f3215b;
    }
}
