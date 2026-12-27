package p052t0;

import E1.a;
import F1.k;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: t0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0542n extends k implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0542n f6855j = new C0542n(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0542n f6856k = new C0542n(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6857i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0542n(int i2, int i3) {
        super(i2);
        this.f6857i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6857i) {
            case 0:
                return new LinkedHashMap();
            default:
                return new D(3, 0, false);
        }
    }
}
