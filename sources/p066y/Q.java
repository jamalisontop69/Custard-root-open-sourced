package p066y;

import E1.c;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Q f7539g = new Q(63, null);
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f7542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f7543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f7544f;

    public Q(int i2, c cVar) {
        cVar = (i2 & 32) != 0 ? null : cVar;
        this.a = null;
        this.f7540b = null;
        this.f7541c = null;
        this.f7542d = null;
        this.f7543e = null;
        this.f7544f = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return this.a == q2.a && this.f7540b == q2.f7540b && this.f7541c == q2.f7541c && this.f7542d == q2.f7542d && this.f7543e == q2.f7543e && this.f7544f == q2.f7544f;
    }

    public final int hashCode() {
        c cVar = this.a;
        int iHashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        c cVar2 = this.f7540b;
        int iHashCode2 = (iHashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        c cVar3 = this.f7541c;
        int iHashCode3 = (iHashCode2 + (cVar3 != null ? cVar3.hashCode() : 0)) * 31;
        c cVar4 = this.f7542d;
        int iHashCode4 = (iHashCode3 + (cVar4 != null ? cVar4.hashCode() : 0)) * 31;
        c cVar5 = this.f7543e;
        int iHashCode5 = (iHashCode4 + (cVar5 != null ? cVar5.hashCode() : 0)) * 31;
        c cVar6 = this.f7544f;
        return iHashCode5 + (cVar6 != null ? cVar6.hashCode() : 0);
    }
}
