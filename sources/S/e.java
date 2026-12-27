package S;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f2739j = new e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f2740k = new e(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2741i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i2, int i3) {
        super(i2);
        this.f2741i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2741i) {
            case 0:
                return new h((Map) obj);
            default:
                return obj;
        }
    }
}
