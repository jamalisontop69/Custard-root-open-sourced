package B;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f244c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f245d = null;

    public k(String str, String str2) {
        this.a = str;
        this.f243b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return F1.j.a(this.a, kVar.a) && F1.j.a(this.f243b, kVar.f243b) && this.f244c == kVar.f244c && F1.j.a(this.f245d, kVar.f245d);
    }

    public final int hashCode() {
        int iD = j.d(j.c(this.a.hashCode() * 31, 31, this.f243b), 31, this.f244c);
        e eVar = this.f245d;
        return iD + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f245d + ", isShowingSubstitution=" + this.f244c + ')';
    }
}
