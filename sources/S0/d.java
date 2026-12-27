package S0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2767j = new d(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f2768k = new d(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f2769l = new d(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f2770m = new d(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f2771n = new d(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f2772o = new d(1, 5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2773i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, int i3) {
        super(i2);
        this.f2773i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p050s1.m mVar = p050s1.m.a;
        switch (this.f2773i) {
            case 0:
                J1.d[] dVarArr = A0.s.a;
                ((A0.i) obj).c(A0.p.f170r, mVar);
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            case 2:
                break;
            case 3:
                J1.d[] dVarArr2 = A0.s.a;
                ((A0.i) obj).c(A0.p.f169q, mVar);
                break;
            case 4:
                break;
            default:
                z zVar = (z) obj;
                if (zVar.isAttachedToWindow()) {
                    zVar.l();
                }
                break;
        }
        return mVar;
    }
}
