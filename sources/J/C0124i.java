package J;

/* JADX INFO: renamed from: J.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124i extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0124i f1917j = new C0124i(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0124i f1918k = new C0124i(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1919i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0124i(int i2, int i3) {
        super(i2);
        this.f1919i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1919i) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                }
                break;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                }
                break;
        }
        return p050s1.m.a;
    }
}
