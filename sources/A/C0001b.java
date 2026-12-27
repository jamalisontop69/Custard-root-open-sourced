package A;

/* JADX INFO: renamed from: A.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0001b extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0001b f54j = new C0001b(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0001b f55k = new C0001b(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0001b f56l = new C0001b(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f57i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0001b(int i2, int i3) {
        super(i2);
        this.f57i = i3;
    }

    @Override // E1.c
    public final /* synthetic */ Object k(Object obj) {
        switch (this.f57i) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            default:
                int i2 = ((I0.l) obj).a;
                break;
        }
        return p050s1.m.a;
    }
}
