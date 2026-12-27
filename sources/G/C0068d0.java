package G;

/* JADX INFO: renamed from: G.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0068d0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1084o;
    public final /* synthetic */ p046r0.P p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1085q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1086r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p046r0.P f1087s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0070e0 f1088t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p046r0.J f1089u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0068d0(int i2, int i3, p046r0.P p, p046r0.P p2, p046r0.P p3, p046r0.P p4, p046r0.P p5, p046r0.P p6, p046r0.P p7, p046r0.P p8, p046r0.P p9, C0070e0 c0070e0, p046r0.J j2) {
        super(1);
        this.f1078i = i2;
        this.f1079j = i3;
        this.f1080k = p;
        this.f1081l = p2;
        this.f1082m = p3;
        this.f1083n = p4;
        this.f1084o = p5;
        this.p = p6;
        this.f1085q = p7;
        this.f1086r = p8;
        this.f1087s = p9;
        this.f1088t = c0070e0;
        this.f1089u = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        int iRound;
        float f2;
        p046r0.O o2 = (p046r0.O) obj;
        C0070e0 c0070e0 = this.f1088t;
        float f3 = c0070e0.f1104c;
        p046r0.J j2 = this.f1089u;
        float fG = j2.g();
        O0.k layoutDirection = j2.getLayoutDirection();
        float f4 = AbstractC0064b0.a;
        p046r0.O.e(o2, this.f1086r, 0L);
        p046r0.P p = this.f1087s;
        int iE = this.f1078i - H.q.e(p);
        p045r.J j3 = c0070e0.f1105d;
        int iO = H1.a.O(j3.f6153b * fG);
        int iO2 = H1.a.O(androidx.compose.foundation.layout.c.e(j3, layoutDirection) * fG);
        float f5 = H.q.f1416c * fG;
        p046r0.P p2 = this.f1080k;
        if (p2 != null) {
            p046r0.O.f(o2, p2, 0, Math.round((1 + 0.0f) * ((iE - p2.f6275i) / 2.0f)));
        }
        boolean z2 = c0070e0.f1103b;
        p046r0.P p3 = this.p;
        if (p3 != null) {
            if (z2) {
                iRound = Math.round((1 + 0.0f) * ((iE - p3.f6275i) / 2.0f));
            } else {
                iRound = iO;
            }
            int iL = H1.a.L(f3, iRound, -(p3.f6275i / 2));
            if (p2 == null) {
                f2 = 0.0f;
            } else {
                f2 = (1 - f3) * (H.q.f(p2) - f5);
            }
            p046r0.O.f(o2, p3, H1.a.O(f2) + iO2, iL);
        }
        p046r0.P p4 = this.f1082m;
        if (p4 != null) {
            p046r0.O.f(o2, p4, H.q.f(p2), AbstractC0064b0.e(z2, iE, iO, p3, p4));
        }
        int iF = H.q.f(p4) + H.q.f(p2);
        p046r0.P p5 = this.f1084o;
        p046r0.O.f(o2, p5, iF, AbstractC0064b0.e(z2, iE, iO, p3, p5));
        p046r0.P p6 = this.f1085q;
        if (p6 != null) {
            p046r0.O.f(o2, p6, iF, AbstractC0064b0.e(z2, iE, iO, p3, p6));
        }
        int i2 = this.f1079j;
        p046r0.P p7 = this.f1081l;
        p046r0.P p8 = this.f1083n;
        if (p8 != null) {
            p046r0.O.f(o2, p8, (i2 - H.q.f(p7)) - p8.f6274h, AbstractC0064b0.e(z2, iE, iO, p3, p8));
        }
        if (p7 != null) {
            p046r0.O.f(o2, p7, i2 - p7.f6274h, Math.round((1 + 0.0f) * ((iE - p7.f6275i) / 2.0f)));
        }
        if (p != null) {
            p046r0.O.f(o2, p, 0, iE);
        }
        return p050s1.m.a;
    }
}
