package G;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public final p063x.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p063x.d f1245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p063x.d f1246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p063x.d f1247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p063x.d f1248e;

    public t0(p063x.d dVar, p063x.d dVar2, p063x.d dVar3, p063x.d dVar4, p063x.d dVar5) {
        this.a = dVar;
        this.f1245b = dVar2;
        this.f1246c = dVar3;
        this.f1247d = dVar4;
        this.f1248e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return F1.j.a(this.a, t0Var.a) && F1.j.a(this.f1245b, t0Var.f1245b) && F1.j.a(this.f1246c, t0Var.f1246c) && F1.j.a(this.f1247d, t0Var.f1247d) && F1.j.a(this.f1248e, t0Var.f1248e);
    }

    public final int hashCode() {
        return this.f1248e.hashCode() + ((this.f1247d.hashCode() + ((this.f1246c.hashCode() + ((this.f1245b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.f1245b + ", medium=" + this.f1246c + ", large=" + this.f1247d + ", extraLarge=" + this.f1248e + ')';
    }
}
