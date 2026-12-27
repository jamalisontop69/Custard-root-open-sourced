package S;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends F1.k implements E1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f2750j = new i(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f2751k = new i(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2752i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i2, int i3) {
        super(i2);
        this.f2752i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f2752i) {
            case 0:
                return new h(new LinkedHashMap());
            default:
                return null;
        }
    }
}
