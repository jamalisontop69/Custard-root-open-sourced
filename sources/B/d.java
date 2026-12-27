package B;

import C0.C0043g;
import C0.G;
import C0.H;
import C0.K;
import C0.o;
import C0.q;
import java.util.List;
import p053t1.t;
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K f192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H0.e f193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f199i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O0.b f201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public O0.k f203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public H f204n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f200j = a.a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f205o = -1;
    public int p = -1;

    public d(C0043g c0043g, K k2, H0.e eVar, int i2, boolean z2, int i3, int i4, List list) {
        this.a = c0043g;
        this.f192b = k2;
        this.f193c = eVar;
        this.f194d = i2;
        this.f195e = z2;
        this.f196f = i3;
        this.f197g = i4;
        this.f198h = list;
    }

    public final int a(int i2, O0.k kVar) {
        int i3 = this.f205o;
        int i4 = this.p;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        int iK = O.k(b(p031l0.c.a(0, i2, 0, Integer.MAX_VALUE), kVar).f565e);
        this.f205o = i2;
        this.p = iK;
        return iK;
    }

    public final o b(long j2, O0.k kVar) {
        q qVarD = d(kVar);
        long jV = p031l0.c.v(j2, this.f195e, this.f194d, qVarD.c());
        boolean z2 = this.f195e;
        int i2 = this.f194d;
        int i3 = this.f196f;
        int i4 = 1;
        if (z2 || !p031l0.c.t(i2, 2)) {
            if (i3 < 1) {
                i3 = 1;
            }
            i4 = i3;
        }
        return new o(qVarD, jV, i4, p031l0.c.t(this.f194d, 2));
    }

    public final void c(O0.b bVar) {
        long jA;
        O0.b bVar2 = this.f201k;
        if (bVar != null) {
            int i2 = a.f183b;
            jA = a.a(bVar.g(), bVar.E());
        } else {
            jA = a.a;
        }
        if (bVar2 == null) {
            this.f201k = bVar;
            this.f200j = jA;
        } else if (bVar == null || this.f200j != jA) {
            this.f201k = bVar;
            this.f200j = jA;
            this.f202l = null;
            this.f204n = null;
            this.p = -1;
            this.f205o = -1;
        }
    }

    public final q d(O0.k kVar) {
        q qVar = this.f202l;
        if (qVar == null || kVar != this.f203m || qVar.b()) {
            this.f203m = kVar;
            C0043g c0043g = this.a;
            K kQ = K1.j.Q(this.f192b, kVar);
            O0.b bVar = this.f201k;
            F1.j.b(bVar);
            H0.e eVar = this.f193c;
            List list = this.f198h;
            if (list == null) {
                list = t.f6911h;
            }
            qVar = new q(c0043g, kQ, list, bVar, eVar);
        }
        this.f202l = qVar;
        return qVar;
    }

    public final H e(O0.k kVar, long j2, o oVar) {
        float fMin = Math.min(oVar.a.c(), oVar.f564d);
        C0043g c0043g = this.a;
        K k2 = this.f192b;
        List list = this.f198h;
        if (list == null) {
            list = t.f6911h;
        }
        int i2 = this.f196f;
        boolean z2 = this.f195e;
        int i3 = this.f194d;
        O0.b bVar = this.f201k;
        F1.j.b(bVar);
        return new H(new G(c0043g, k2, list, i2, z2, i3, bVar, kVar, this.f193c, j2), oVar, p031l0.c.k(j2, K1.j.d(O.k(fMin), O.k(oVar.f565e))));
    }
}
