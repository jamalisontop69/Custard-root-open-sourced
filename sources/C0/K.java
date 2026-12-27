package C0;

import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f525d = new K(0, 0, null, 0, 0, 0, 16777215);
    public final D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f527c;

    public K(D d2, u uVar, y yVar) {
        this.a = d2;
        this.f526b = uVar;
        this.f527c = yVar;
    }

    public static K a(K k2, long j2, long j3, H0.l lVar, H0.r rVar, long j4, long j5, y yVar, N0.g gVar, int i2) {
        N0.m cVar;
        long jA = (i2 & 1) != 0 ? k2.a.a.a() : j2;
        long j6 = (i2 & 2) != 0 ? k2.a.f488b : j3;
        H0.l lVar2 = (i2 & 4) != 0 ? k2.a.f489c : lVar;
        D d2 = k2.a;
        H0.j jVar = d2.f490d;
        H0.k kVar = d2.f491e;
        H0.r rVar2 = (i2 & 32) != 0 ? d2.f492f : rVar;
        String str = d2.f493g;
        long j7 = (i2 & 128) != 0 ? d2.f494h : j4;
        N0.a aVar = d2.f495i;
        N0.n nVar = d2.f496j;
        J0.b bVar = d2.f497k;
        long j8 = j7;
        long j9 = d2.f498l;
        N0.j jVar2 = d2.f499m;
        p006c0.M m2 = d2.f500n;
        p010e0.e eVar = d2.p;
        u uVar = k2.f526b;
        int i3 = uVar.a;
        int i4 = uVar.f583b;
        long j10 = (i2 & 131072) != 0 ? uVar.f584c : j5;
        N0.o oVar = uVar.f585d;
        y yVar2 = (524288 & i2) != 0 ? k2.f527c : yVar;
        N0.g gVar2 = (i2 & 1048576) != 0 ? uVar.f587f : gVar;
        int i5 = uVar.f588g;
        N0.g gVar3 = gVar2;
        int i6 = uVar.f589h;
        N0.p pVar = uVar.f590i;
        if (C0316s.c(jA, d2.a.a())) {
            cVar = d2.a;
        } else {
            cVar = jA != 16 ? new N0.c(jA) : N0.l.a;
        }
        return new K(new D(cVar, j6, lVar2, jVar, kVar, rVar2, str, j8, aVar, nVar, bVar, j9, jVar2, m2, yVar2 != null ? yVar2.a : null, eVar), new u(i3, i4, j10, oVar, yVar2 != null ? yVar2.f594b : null, gVar3, i5, i6, pVar), yVar2);
    }

    public static K e(K k2, long j2, long j3, H0.l lVar, H0.j jVar, H0.r rVar, long j4, N0.j jVar2, int i2, long j5, int i3) {
        long j6 = (i3 & 2) != 0 ? O0.m.f2392c : j3;
        H0.l lVar2 = (i3 & 4) != 0 ? null : lVar;
        H0.j jVar3 = (i3 & 8) != 0 ? null : jVar;
        H0.r rVar2 = (i3 & 32) != 0 ? null : rVar;
        long j7 = (i3 & 128) != 0 ? O0.m.f2392c : j4;
        long j8 = C0316s.f4449g;
        N0.j jVar4 = (i3 & 4096) != 0 ? null : jVar2;
        int i4 = (32768 & i3) != 0 ? Integer.MIN_VALUE : i2;
        long j9 = (i3 & 131072) != 0 ? O0.m.f2392c : j5;
        D dA = E.a(k2.a, j2, null, Float.NaN, j6, lVar2, jVar3, null, rVar2, null, j7, null, null, null, j8, jVar4, null, null, null);
        u uVarA = v.a(k2.f526b, i4, Integer.MIN_VALUE, j9, null, null, null, 0, Integer.MIN_VALUE, null);
        return (k2.a == dA && k2.f526b == uVarA) ? k2 : new K(dA, uVarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(K k2) {
        if (this != k2) {
            if (!F1.j.a(this.f526b, k2.f526b) || !this.a.a(k2.a)) {
                return false;
            }
        }
        return true;
    }

    public final K d(K k2) {
        return (k2 == null || k2.equals(f525d)) ? this : new K(this.a.c(k2.a), this.f526b.a(k2.f526b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k2 = (K) obj;
        return F1.j.a(this.a, k2.a) && F1.j.a(this.f526b, k2.f526b) && F1.j.a(this.f527c, k2.f527c);
    }

    public final int hashCode() {
        int iHashCode = (this.f526b.hashCode() + (this.a.hashCode() * 31)) * 31;
        y yVar = this.f527c;
        return iHashCode + (yVar != null ? yVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C0316s.i(b()));
        sb.append(", brush=");
        D d2 = this.a;
        sb.append(d2.a.b());
        sb.append(", alpha=");
        sb.append(d2.a.c());
        sb.append(", fontSize=");
        sb.append((Object) O0.m.d(d2.f488b));
        sb.append(", fontWeight=");
        sb.append(d2.f489c);
        sb.append(", fontStyle=");
        sb.append(d2.f490d);
        sb.append(", fontSynthesis=");
        sb.append(d2.f491e);
        sb.append(", fontFamily=");
        sb.append(d2.f492f);
        sb.append(", fontFeatureSettings=");
        sb.append(d2.f493g);
        sb.append(", letterSpacing=");
        sb.append((Object) O0.m.d(d2.f494h));
        sb.append(", baselineShift=");
        sb.append(d2.f495i);
        sb.append(", textGeometricTransform=");
        sb.append(d2.f496j);
        sb.append(", localeList=");
        sb.append(d2.f497k);
        sb.append(", background=");
        B.j.n(d2.f498l, sb, ", textDecoration=");
        sb.append(d2.f499m);
        sb.append(", shadow=");
        sb.append(d2.f500n);
        sb.append(", drawStyle=");
        sb.append(d2.p);
        sb.append(", textAlign=");
        u uVar = this.f526b;
        sb.append((Object) N0.i.b(uVar.a));
        sb.append(", textDirection=");
        sb.append((Object) N0.k.b(uVar.f583b));
        sb.append(", lineHeight=");
        sb.append((Object) O0.m.d(uVar.f584c));
        sb.append(", textIndent=");
        sb.append(uVar.f585d);
        sb.append(", platformStyle=");
        sb.append(this.f527c);
        sb.append(", lineHeightStyle=");
        sb.append(uVar.f587f);
        sb.append(", lineBreak=");
        sb.append((Object) N0.e.a(uVar.f588g));
        sb.append(", hyphens=");
        sb.append((Object) N0.d.b(uVar.f589h));
        sb.append(", textMotion=");
        sb.append(uVar.f590i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public K(D d2, u uVar) {
        x xVar = d2.f501o;
        w wVar = uVar.f586e;
        this(d2, uVar, (xVar == null && wVar == null) ? null : new y(xVar, wVar));
    }

    public K(long j2, long j3, H0.l lVar, long j4, int i2, long j5, int i3) {
        this(new D((i3 & 1) != 0 ? C0316s.f4449g : j2, (i3 & 2) != 0 ? O0.m.f2392c : j3, (i3 & 4) != 0 ? null : lVar, (H0.j) null, (H0.k) null, (H0.r) null, (String) null, (i3 & 128) != 0 ? O0.m.f2392c : j4, (N0.a) null, (N0.n) null, (J0.b) null, C0316s.f4449g, (N0.j) null, (p006c0.M) null, (x) null, (p010e0.e) null), new u((32768 & i3) != 0 ? Integer.MIN_VALUE : i2, Integer.MIN_VALUE, (i3 & 131072) != 0 ? O0.m.f2392c : j5, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
