package S0;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class f extends F1.k implements E1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f2776j = new f(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f2777k = new f(0, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f2778l = new f(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2779i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i2, int i3) {
        super(i2);
        this.f2779i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f2779i) {
            case 0:
                return UUID.randomUUID();
            case 1:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
