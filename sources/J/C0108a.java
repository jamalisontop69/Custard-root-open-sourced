package J;

import android.os.Looper;

/* JADX INFO: renamed from: J.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108a extends F1.k implements E1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0108a f1894j = new C0108a(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0108a f1895k = new C0108a(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1896i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0108a(int i2, int i3) {
        super(i2);
        this.f1896i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f1896i) {
            case 0:
                return Looper.getMainLooper() != null ? F.f1778h : H0.f1794h;
            default:
                C0114d.x("Unexpected call to default provider");
                throw null;
        }
    }
}
