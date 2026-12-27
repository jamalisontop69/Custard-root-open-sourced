package M1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f2271j = new r(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final r f2272k = new r(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2273i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i2, int i3) {
        super(i2);
        this.f2273i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f2273i) {
            case 0:
                return ((p062w1.i) obj).j((p062w1.g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((p062w1.i) obj).j((p062w1.g) obj2);
        }
    }
}
