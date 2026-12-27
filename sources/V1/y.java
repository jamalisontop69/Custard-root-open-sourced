package V1;

import J.C0114d;
import J.C0135n0;
import J.Z;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final p050s1.j a = S1.b.K(new C0216h(1));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0135n0 f3175b = C0114d.M(Boolean.FALSE, Z.f1892m);

    public static void a(final boolean z2) {
        if (!F1.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            ((Handler) a.getValue()).post(new Runnable() { // from class: V1.x
                @Override // java.lang.Runnable
                public final void run() {
                    y.f3175b.setValue(Boolean.valueOf(z2));
                }
            });
        } else {
            f3175b.setValue(Boolean.valueOf(z2));
        }
    }
}
