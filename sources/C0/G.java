package C0;

import java.util.List;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class G {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O0.b f511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O0.k f512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final H0.e f513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f514j;

    public G(C0043g c0043g, K k2, List list, int i2, boolean z2, int i3, O0.b bVar, O0.k kVar, H0.e eVar, long j2) {
        this.a = c0043g;
        this.f506b = k2;
        this.f507c = list;
        this.f508d = i2;
        this.f509e = z2;
        this.f510f = i3;
        this.f511g = bVar;
        this.f512h = kVar;
        this.f513i = eVar;
        this.f514j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return F1.j.a(this.a, g2.a) && F1.j.a(this.f506b, g2.f506b) && F1.j.a(this.f507c, g2.f507c) && this.f508d == g2.f508d && this.f509e == g2.f509e && p031l0.c.t(this.f510f, g2.f510f) && F1.j.a(this.f511g, g2.f511g) && this.f512h == g2.f512h && F1.j.a(this.f513i, g2.f513i) && O0.a.b(this.f514j, g2.f514j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f514j) + ((this.f513i.hashCode() + ((this.f512h.hashCode() + ((this.f511g.hashCode() + AbstractC0382j.a(this.f510f, B.j.d((((this.f507c.hashCode() + ((this.f506b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31) + this.f508d) * 31, 31, this.f509e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.a);
        sb.append(", style=");
        sb.append(this.f506b);
        sb.append(", placeholders=");
        sb.append(this.f507c);
        sb.append(", maxLines=");
        sb.append(this.f508d);
        sb.append(", softWrap=");
        sb.append(this.f509e);
        sb.append(", overflow=");
        int i2 = this.f510f;
        if (p031l0.c.t(i2, 1)) {
            str = "Clip";
        } else if (p031l0.c.t(i2, 2)) {
            str = "Ellipsis";
        } else {
            str = p031l0.c.t(i2, 3) ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f511g);
        sb.append(", layoutDirection=");
        sb.append(this.f512h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f513i);
        sb.append(", constraints=");
        sb.append((Object) O0.a.k(this.f514j));
        sb.append(')');
        return sb.toString();
    }
}
