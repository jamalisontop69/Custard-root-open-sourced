package G;

/* JADX INFO: renamed from: G.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0093t extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0093t f1240j = new C0093t(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0093t f1241k = new C0093t(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0093t f1242l = new C0093t(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0093t f1243m = new C0093t(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1244i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0093t(int i2, int i3) {
        super(i2);
        this.f1244i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p050s1.m mVar = p050s1.m.a;
        switch (this.f1244i) {
            case 0:
                A0.s.d((A0.i) obj, 0);
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                J1.d[] dVarArr = A0.s.a;
                A0.t tVar = A0.p.f165l;
                J1.d dVar = A0.s.a[5];
                tVar.a((A0.i) obj, Boolean.TRUE);
                break;
        }
        return mVar;
    }
}
