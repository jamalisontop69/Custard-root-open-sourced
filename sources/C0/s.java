package C0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final t a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f582c;

    public s(K0.d dVar, int i2, int i3) {
        this.a = dVar;
        this.f581b = i2;
        this.f582c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return F1.j.a(this.a, sVar.a) && this.f581b == sVar.f581b && this.f582c == sVar.f582c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f582c) + AbstractC0382j.a(this.f581b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.f581b);
        sb.append(", endIndex=");
        return B.j.i(sb, this.f582c, ')');
    }
}
