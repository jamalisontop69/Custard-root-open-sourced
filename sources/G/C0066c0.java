package G;

/* JADX INFO: renamed from: G.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0066c0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0066c0 f1066j = new C0066c0(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0066c0 f1067k = new C0066c0(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0066c0 f1068l = new C0066c0(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0066c0 f1069m = new C0066c0(2, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1070i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0066c0(int i2, int i3) {
        super(i2);
        this.f1070i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1070i) {
            case 0:
                return Integer.valueOf(((p046r0.G) obj).f(((Number) obj2).intValue()));
            case 1:
                return Integer.valueOf(((p046r0.G) obj).R(((Number) obj2).intValue()));
            case 2:
                return Integer.valueOf(((p046r0.G) obj).V(((Number) obj2).intValue()));
            default:
                return Integer.valueOf(((p046r0.G) obj).s(((Number) obj2).intValue()));
        }
    }
}
