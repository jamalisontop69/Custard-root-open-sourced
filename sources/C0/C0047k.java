package C0;

/* JADX INFO: renamed from: C0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047k extends AbstractC0049m {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f555b;

    public C0047k(String str, I i2) {
        this.a = str;
        this.f555b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0047k)) {
            return false;
        }
        C0047k c0047k = (C0047k) obj;
        if (!F1.j.a(this.a, c0047k.a)) {
            return false;
        }
        if (!F1.j.a(this.f555b, c0047k.f555b)) {
            return false;
        }
        c0047k.getClass();
        return F1.j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        I i2 = this.f555b;
        return (iHashCode + (i2 != null ? i2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.a + ')';
    }
}
