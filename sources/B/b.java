package B;

import C0.K;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f184h;
    public final O0.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.b f186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0.e f187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f189f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f190g = Float.NaN;

    public b(O0.k kVar, K k2, O0.c cVar, H0.e eVar) {
        this.a = kVar;
        this.f185b = k2;
        this.f186c = cVar;
        this.f187d = eVar;
        this.f188e = K1.j.Q(k2, kVar);
    }

    public final long a(long j2, int i2) {
        int i3;
        float f2 = this.f190g;
        float f3 = this.f189f;
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            float fB = p031l0.c.c(c.a, this.f188e, p031l0.c.b(0, 0, 15), this.f186c, this.f187d, null, 1, 96).b();
            float fB2 = p031l0.c.c(c.f191b, this.f188e, p031l0.c.b(0, 0, 15), this.f186c, this.f187d, null, 2, 96).b() - fB;
            this.f190g = fB;
            this.f189f = fB2;
            f3 = fB2;
            f2 = fB;
        }
        if (i2 != 1) {
            int iRound = Math.round((f3 * (i2 - 1)) + f2);
            i3 = iRound >= 0 ? iRound : 0;
            int iG = O0.a.g(j2);
            if (i3 > iG) {
                i3 = iG;
            }
        } else {
            i3 = O0.a.i(j2);
        }
        return p031l0.c.a(O0.a.j(j2), O0.a.h(j2), i3, O0.a.g(j2));
    }
}
