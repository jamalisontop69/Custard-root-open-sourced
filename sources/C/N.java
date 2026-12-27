package C;

/* JADX INFO: loaded from: classes.dex */
public final class N extends F1.k implements E1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final N f301j = new N(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final N f302k = new N(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f303i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(int i2, int i3) {
        super(i2);
        this.f303i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f303i) {
            case 0:
                return null;
            default:
                return i0.f399b;
        }
    }
}
