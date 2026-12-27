package I0;

import C0.C0043g;

/* JADX INFO: loaded from: classes.dex */
public final class G {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1667b;

    public G(C0043g c0043g, t tVar) {
        this.a = c0043g;
        this.f1667b = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return F1.j.a(this.a, g2.a) && F1.j.a(this.f1667b, g2.f1667b);
    }

    public final int hashCode() {
        return this.f1667b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.f1667b + ')';
    }
}
