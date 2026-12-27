package W1;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3205b;

    public a(String str, int i2) {
        F1.j.e(str, "out");
        this.a = i2;
        this.f3205b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && F1.j.a(this.f3205b, aVar.f3205b);
    }

    public final int hashCode() {
        return this.f3205b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Res(code=" + this.a + ", out=" + this.f3205b + ")";
    }
}
