package C0;

import p006c0.AbstractC0313o;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class D {
    public final N0.m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H0.l f489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0.j f490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H0.k f491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H0.r f492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N0.a f495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N0.n f496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J0.b f497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final N0.j f499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p006c0.M f500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f501o;
    public final p010e0.e p;

    public D(long j2, long j3, H0.l lVar, H0.j jVar, H0.k kVar, H0.r rVar, String str, long j4, N0.a aVar, N0.n nVar, J0.b bVar, long j5, N0.j jVar2, p006c0.M m2, x xVar, p010e0.e eVar) {
        this(j2 != 16 ? new N0.c(j2) : N0.l.a, j3, lVar, jVar, kVar, rVar, str, j4, aVar, nVar, bVar, j5, jVar2, m2, xVar, eVar);
    }

    public final boolean a(D d2) {
        if (this == d2) {
            return true;
        }
        return O0.m.a(this.f488b, d2.f488b) && F1.j.a(this.f489c, d2.f489c) && F1.j.a(this.f490d, d2.f490d) && F1.j.a(this.f491e, d2.f491e) && F1.j.a(this.f492f, d2.f492f) && F1.j.a(this.f493g, d2.f493g) && O0.m.a(this.f494h, d2.f494h) && F1.j.a(this.f495i, d2.f495i) && F1.j.a(this.f496j, d2.f496j) && F1.j.a(this.f497k, d2.f497k) && C0316s.c(this.f498l, d2.f498l) && F1.j.a(this.f501o, d2.f501o);
    }

    public final boolean b(D d2) {
        return F1.j.a(this.a, d2.a) && F1.j.a(this.f499m, d2.f499m) && F1.j.a(this.f500n, d2.f500n) && F1.j.a(this.p, d2.p);
    }

    public final D c(D d2) {
        if (d2 == null) {
            return this;
        }
        N0.m mVar = d2.a;
        return E.a(this, mVar.a(), mVar.b(), mVar.c(), d2.f488b, d2.f489c, d2.f490d, d2.f491e, d2.f492f, d2.f493g, d2.f494h, d2.f495i, d2.f496j, d2.f497k, d2.f498l, d2.f499m, d2.f500n, d2.f501o, d2.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d2 = (D) obj;
        return a(d2) && b(d2);
    }

    public final int hashCode() {
        N0.m mVar = this.a;
        long jA = mVar.a();
        int i2 = C0316s.f4450h;
        int iHashCode = Long.hashCode(jA) * 31;
        AbstractC0313o abstractC0313oB = mVar.b();
        int iHashCode2 = (Float.hashCode(mVar.c()) + ((iHashCode + (abstractC0313oB != null ? abstractC0313oB.hashCode() : 0)) * 31)) * 31;
        O0.n[] nVarArr = O0.m.f2391b;
        int iB = B.j.b(iHashCode2, 31, this.f488b);
        H0.l lVar = this.f489c;
        int i3 = (iB + (lVar != null ? lVar.f1438h : 0)) * 31;
        H0.j jVar = this.f490d;
        int iHashCode3 = (i3 + (jVar != null ? Integer.hashCode(jVar.a) : 0)) * 31;
        H0.k kVar = this.f491e;
        int iHashCode4 = (iHashCode3 + (kVar != null ? Integer.hashCode(kVar.a) : 0)) * 31;
        H0.r rVar = this.f492f;
        int iHashCode5 = (iHashCode4 + (rVar != null ? rVar.hashCode() : 0)) * 31;
        String str = this.f493g;
        int iB2 = B.j.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f494h);
        N0.a aVar = this.f495i;
        int iHashCode6 = (iB2 + (aVar != null ? Float.hashCode(aVar.a) : 0)) * 31;
        N0.n nVar = this.f496j;
        int iHashCode7 = (iHashCode6 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        J0.b bVar = this.f497k;
        int iB3 = B.j.b((iHashCode7 + (bVar != null ? bVar.f2047h.hashCode() : 0)) * 31, 31, this.f498l);
        N0.j jVar2 = this.f499m;
        int i4 = (iB3 + (jVar2 != null ? jVar2.a : 0)) * 31;
        p006c0.M m2 = this.f500n;
        int iHashCode8 = (i4 + (m2 != null ? m2.hashCode() : 0)) * 31;
        x xVar = this.f501o;
        int iHashCode9 = (iHashCode8 + (xVar != null ? xVar.hashCode() : 0)) * 31;
        p010e0.e eVar = this.p;
        return iHashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        N0.m mVar = this.a;
        sb.append((Object) C0316s.i(mVar.a()));
        sb.append(", brush=");
        sb.append(mVar.b());
        sb.append(", alpha=");
        sb.append(mVar.c());
        sb.append(", fontSize=");
        sb.append((Object) O0.m.d(this.f488b));
        sb.append(", fontWeight=");
        sb.append(this.f489c);
        sb.append(", fontStyle=");
        sb.append(this.f490d);
        sb.append(", fontSynthesis=");
        sb.append(this.f491e);
        sb.append(", fontFamily=");
        sb.append(this.f492f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f493g);
        sb.append(", letterSpacing=");
        sb.append((Object) O0.m.d(this.f494h));
        sb.append(", baselineShift=");
        sb.append(this.f495i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f496j);
        sb.append(", localeList=");
        sb.append(this.f497k);
        sb.append(", background=");
        B.j.n(this.f498l, sb, ", textDecoration=");
        sb.append(this.f499m);
        sb.append(", shadow=");
        sb.append(this.f500n);
        sb.append(", platformStyle=");
        sb.append(this.f501o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public D(N0.m mVar, long j2, H0.l lVar, H0.j jVar, H0.k kVar, H0.r rVar, String str, long j3, N0.a aVar, N0.n nVar, J0.b bVar, long j4, N0.j jVar2, p006c0.M m2, x xVar, p010e0.e eVar) {
        this.a = mVar;
        this.f488b = j2;
        this.f489c = lVar;
        this.f490d = jVar;
        this.f491e = kVar;
        this.f492f = rVar;
        this.f493g = str;
        this.f494h = j3;
        this.f495i = aVar;
        this.f496j = nVar;
        this.f497k = bVar;
        this.f498l = j4;
        this.f499m = jVar2;
        this.f500n = m2;
        this.f501o = xVar;
        this.p = eVar;
    }

    public D(long j2, long j3, H0.l lVar, H0.j jVar, H0.k kVar, H0.r rVar, String str, long j4, N0.a aVar, N0.n nVar, J0.b bVar, long j5, N0.j jVar2, p006c0.M m2, int i2) {
        this((i2 & 1) != 0 ? C0316s.f4449g : j2, (i2 & 2) != 0 ? O0.m.f2392c : j3, (i2 & 4) != 0 ? null : lVar, (i2 & 8) != 0 ? null : jVar, (i2 & 16) != 0 ? null : kVar, (i2 & 32) != 0 ? null : rVar, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? O0.m.f2392c : j4, (i2 & 256) != 0 ? null : aVar, (i2 & 512) != 0 ? null : nVar, (i2 & 1024) != 0 ? null : bVar, (i2 & 2048) != 0 ? C0316s.f4449g : j5, (i2 & 4096) != 0 ? null : jVar2, (i2 & 8192) != 0 ? null : m2, (x) null, (p010e0.e) null);
    }
}
