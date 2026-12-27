package J;

import android.os.Looper;

/* JADX INFO: renamed from: J.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0110b {
    public static final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1898b = 0;

    static {
        long id;
        S1.b.K(C0108a.f1894j);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        a = id;
    }
}
