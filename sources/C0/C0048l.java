package C0;

/* JADX INFO: renamed from: C0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0048l extends AbstractC0049m {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f556b;

    public C0048l(String str, I i2) {
        this.a = str;
        this.f556b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0048l)) {
            return false;
        }
        C0048l c0048l = (C0048l) obj;
        if (!F1.j.a(this.a, c0048l.a)) {
            return false;
        }
        if (!F1.j.a(this.f556b, c0048l.f556b)) {
            return false;
        }
        c0048l.getClass();
        return F1.j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        I i2 = this.f556b;
        return (iHashCode + (i2 != null ? i2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.a + ')';
    }
}
