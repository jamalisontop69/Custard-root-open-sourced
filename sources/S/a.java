package S;

/* JADX INFO: loaded from: classes.dex */
public final class a extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f2723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f2724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f2725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f2726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object[] f2728n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, n nVar, k kVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f2723i = bVar;
        this.f2724j = nVar;
        this.f2725k = kVar;
        this.f2726l = str;
        this.f2727m = obj;
        this.f2728n = objArr;
    }

    @Override // E1.a
    public final Object b() {
        boolean z2;
        b bVar = this.f2723i;
        k kVar = bVar.f2730i;
        k kVar2 = this.f2725k;
        boolean z3 = true;
        if (kVar != kVar2) {
            bVar.f2730i = kVar2;
            z2 = true;
        } else {
            z2 = false;
        }
        String str = bVar.f2731j;
        String str2 = this.f2726l;
        if (F1.j.a(str, str2)) {
            z3 = z2;
        } else {
            bVar.f2731j = str2;
        }
        bVar.f2729h = this.f2724j;
        bVar.f2732k = this.f2727m;
        bVar.f2733l = this.f2728n;
        j jVar = bVar.f2734m;
        if (jVar != null && z3) {
            ((I0.n) jVar).q();
            bVar.f2734m = null;
            bVar.a();
        }
        return p050s1.m.a;
    }
}
