package p033m;

import F1.j;
import p006c0.C0304f;
import p006c0.G;
import p006c0.InterfaceC0315q;
import p010e0.b;

/* JADX INFO: renamed from: m.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413p {
    public C0304f a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0315q f5538b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f5539c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G f5540d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0413p)) {
            return false;
        }
        C0413p c0413p = (C0413p) obj;
        return j.a(this.a, c0413p.a) && j.a(this.f5538b, c0413p.f5538b) && j.a(this.f5539c, c0413p.f5539c) && j.a(this.f5540d, c0413p.f5540d);
    }

    public final int hashCode() {
        C0304f c0304f = this.a;
        int iHashCode = (c0304f == null ? 0 : c0304f.hashCode()) * 31;
        InterfaceC0315q interfaceC0315q = this.f5538b;
        int iHashCode2 = (iHashCode + (interfaceC0315q == null ? 0 : interfaceC0315q.hashCode())) * 31;
        b bVar = this.f5539c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        G g2 = this.f5540d;
        return iHashCode3 + (g2 != null ? g2.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.f5538b + ", canvasDrawScope=" + this.f5539c + ", borderPath=" + this.f5540d + ')';
    }
}
