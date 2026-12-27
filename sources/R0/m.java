package R0;

import M1.C0183q;
import androidx.lifecycle.InterfaceC0293t;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public final class m extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f2657j = new m(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f2658k = new m(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f2659l = new m(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m f2660m = new m(2, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final m f2661n = new m(2, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final m f2662o = new m(2, 5);
    public static final m p = new m(2, 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2663i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i2, int i3) {
        super(i2);
        this.f2663i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2;
        switch (this.f2663i) {
            case 0:
                androidx.compose.ui.viewinterop.a.c((D) obj).setUpdateBlock((E1.c) obj2);
                return p050s1.m.a;
            case 1:
                androidx.compose.ui.viewinterop.a.c((D) obj).setReleaseBlock((E1.c) obj2);
                return p050s1.m.a;
            case 2:
                androidx.compose.ui.viewinterop.a.c((D) obj).setModifier((V.o) obj2);
                return p050s1.m.a;
            case 3:
                androidx.compose.ui.viewinterop.a.c((D) obj).setDensity((O0.b) obj2);
                return p050s1.m.a;
            case 4:
                androidx.compose.ui.viewinterop.a.c((D) obj).setLifecycleOwner((InterfaceC0293t) obj2);
                return p050s1.m.a;
            case 5:
                androidx.compose.ui.viewinterop.a.c((D) obj).setSavedStateRegistryOwner((p041o1.f) obj2);
                return p050s1.m.a;
            default:
                s sVarC = androidx.compose.ui.viewinterop.a.c((D) obj);
                int iOrdinal = ((O0.k) obj2).ordinal();
                if (iOrdinal != 0) {
                    i2 = 1;
                    if (iOrdinal != 1) {
                        throw new C0183q();
                    }
                } else {
                    i2 = 0;
                }
                sVarC.setLayoutDirection(i2);
                return p050s1.m.a;
        }
    }
}
