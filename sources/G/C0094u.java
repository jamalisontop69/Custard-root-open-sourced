package G;

/* JADX INFO: renamed from: G.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0094u extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f1252l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0094u(long j2, Object obj, E1.e eVar, int i2) {
        super(2);
        this.f1249i = i2;
        this.f1250j = j2;
        this.f1251k = obj;
        this.f1252l = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1249i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    H.a.a(this.f1250j, ((M0) rVar.l(N0.a)).f941m, R.f.b(1327513942, new C0081k((p045r.J) this.f1251k, 1, (R.a) ((E1.f) this.f1252l)), rVar), rVar, 384);
                }
                break;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    H.q.b(this.f1250j, (C0.K) this.f1251k, (E1.e) this.f1252l, rVar2, 0);
                }
                break;
        }
        return p050s1.m.a;
    }
}
