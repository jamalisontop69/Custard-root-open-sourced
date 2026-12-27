package p033m;

import E1.a;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class S extends k implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final S f5420j = new S(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final S f5421k = new S(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5422i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(int i2, int i3) {
        super(i2);
        this.f5422i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5422i) {
            case 0:
                return B.a;
            default:
                return new f0();
        }
    }
}
