package B;

import C0.C0038b;
import C0.K;
import C0.t;
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K f206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H0.e f207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f211g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O0.b f213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0038b f214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f215k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public O0.k f219o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f212h = a.a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f216l = K1.j.d(0, 0);
    public long p = p031l0.c.p(0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f220q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f221r = -1;

    public e(String str, K k2, H0.e eVar, int i2, boolean z2, int i3, int i4) {
        this.a = str;
        this.f206b = k2;
        this.f207c = eVar;
        this.f208d = i2;
        this.f209e = z2;
        this.f210f = i3;
        this.f211g = i4;
    }

    public final int a(int i2, O0.k kVar) {
        int i3 = this.f220q;
        int i4 = this.f221r;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        int iK = O.k(b(p031l0.c.a(0, i2, 0, Integer.MAX_VALUE), kVar).b());
        this.f220q = i2;
        this.f221r = iK;
        return iK;
    }

    public final C0038b b(long j2, O0.k kVar) {
        int i2;
        t tVarD = d(kVar);
        long jV = p031l0.c.v(j2, this.f209e, this.f208d, tVarD.c());
        boolean z2 = this.f209e;
        int i3 = this.f208d;
        int i4 = this.f210f;
        if (z2 || !p031l0.c.t(i3, 2)) {
            if (i4 < 1) {
                i4 = 1;
            }
            i2 = i4;
        } else {
            i2 = 1;
        }
        return new C0038b((K0.d) tVarD, i2, p031l0.c.t(this.f208d, 2), jV);
    }

    public final void c(O0.b bVar) {
        long jA;
        O0.b bVar2 = this.f213i;
        if (bVar != null) {
            int i2 = a.f183b;
            jA = a.a(bVar.g(), bVar.E());
        } else {
            jA = a.a;
        }
        if (bVar2 == null) {
            this.f213i = bVar;
            this.f212h = jA;
            return;
        }
        if (bVar == null || this.f212h != jA) {
            this.f213i = bVar;
            this.f212h = jA;
            this.f214j = null;
            this.f218n = null;
            this.f219o = null;
            this.f220q = -1;
            this.f221r = -1;
            this.p = p031l0.c.p(0, 0, 0, 0);
            this.f216l = K1.j.d(0, 0);
            this.f215k = false;
        }
    }

    public final t d(O0.k kVar) {
        t dVar = this.f218n;
        if (dVar == null || kVar != this.f219o || dVar.b()) {
            this.f219o = kVar;
            String str = this.a;
            K kQ = K1.j.Q(this.f206b, kVar);
            O0.b bVar = this.f213i;
            F1.j.b(bVar);
            H0.e eVar = this.f207c;
            p053t1.t tVar = p053t1.t.f6911h;
            dVar = new K0.d(str, kQ, tVar, tVar, eVar, bVar);
        }
        this.f218n = dVar;
        return dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f214j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j2 = this.f212h;
        int i2 = a.f183b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j2 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j2 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
