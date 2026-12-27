package B;

import C0.C0043g;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0043g f222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f223c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f224d = null;

    public f(C0043g c0043g, C0043g c0043g2) {
        this.a = c0043g;
        this.f222b = c0043g2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return F1.j.a(this.a, fVar.a) && F1.j.a(this.f222b, fVar.f222b) && this.f223c == fVar.f223c && F1.j.a(this.f224d, fVar.f224d);
    }

    public final int hashCode() {
        int iD = j.d((this.f222b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.f223c);
        d dVar = this.f224d;
        return iD + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.f222b) + ", isShowingSubstitution=" + this.f223c + ", layoutCache=" + this.f224d + ')';
    }
}
