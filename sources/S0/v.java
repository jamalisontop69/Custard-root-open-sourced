package S0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public final boolean a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2809b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2810c = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.a == vVar.a && this.f2809b == vVar.f2809b && this.f2810c == vVar.f2810c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + B.j.d((AbstractC0382j.c(1) + B.j.d(Boolean.hashCode(this.a) * 31, 31, this.f2809b)) * 31, 31, this.f2810c);
    }
}
