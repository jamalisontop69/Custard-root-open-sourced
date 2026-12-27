package C0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final C0038b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f580g;

    public r(C0038b c0038b, int i2, int i3, int i4, int i5, float f2, float f3) {
        this.a = c0038b;
        this.f575b = i2;
        this.f576c = i3;
        this.f577d = i4;
        this.f578e = i5;
        this.f579f = f2;
        this.f580g = f3;
    }

    public final long a(long j2, boolean z2) {
        if (z2) {
            int i2 = J.f524c;
            long j3 = J.f523b;
            if (J.a(j2, j3)) {
                return j3;
            }
        }
        int i3 = J.f524c;
        int i4 = this.f575b;
        return H1.a.c(((int) (j2 >> 32)) + i4, ((int) (j2 & 4294967295L)) + i4);
    }

    public final int b(int i2) {
        int i3 = this.f576c;
        int i4 = this.f575b;
        return K1.j.t(i2, i4, i3) - i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return F1.j.a(this.a, rVar.a) && this.f575b == rVar.f575b && this.f576c == rVar.f576c && this.f577d == rVar.f577d && this.f578e == rVar.f578e && Float.compare(this.f579f, rVar.f579f) == 0 && Float.compare(this.f580g, rVar.f580g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f580g) + B.j.a(this.f579f, AbstractC0382j.a(this.f578e, AbstractC0382j.a(this.f577d, AbstractC0382j.a(this.f576c, AbstractC0382j.a(this.f575b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.f575b);
        sb.append(", endIndex=");
        sb.append(this.f576c);
        sb.append(", startLineIndex=");
        sb.append(this.f577d);
        sb.append(", endLineIndex=");
        sb.append(this.f578e);
        sb.append(", top=");
        sb.append(this.f579f);
        sb.append(", bottom=");
        return B.j.h(sb, this.f580g, ')');
    }
}
