package R0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f2608j = new b(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f2609k = new b(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f2610l = new b(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f2611m = new b(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2612i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f2612i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2612i) {
            case 0:
                k kVar = (k) obj;
                kVar.getHandler().post(new a(kVar.f2651u, 1));
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return p050s1.m.a;
    }
}
