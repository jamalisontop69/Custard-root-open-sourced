package C0;

/* JADX INFO: loaded from: classes.dex */
public final class I {
    public final D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f522d;

    public I(D d2, D d3, D d4, D d5) {
        this.a = d2;
        this.f520b = d3;
        this.f521c = d4;
        this.f522d = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof I)) {
            return false;
        }
        I i2 = (I) obj;
        return F1.j.a(this.a, i2.a) && F1.j.a(this.f520b, i2.f520b) && F1.j.a(this.f521c, i2.f521c) && F1.j.a(this.f522d, i2.f522d);
    }

    public final int hashCode() {
        D d2 = this.a;
        int iHashCode = (d2 != null ? d2.hashCode() : 0) * 31;
        D d3 = this.f520b;
        int iHashCode2 = (iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31;
        D d4 = this.f521c;
        int iHashCode3 = (iHashCode2 + (d4 != null ? d4.hashCode() : 0)) * 31;
        D d5 = this.f522d;
        return iHashCode3 + (d5 != null ? d5.hashCode() : 0);
    }
}
