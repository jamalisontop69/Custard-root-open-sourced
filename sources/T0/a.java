package T0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2938c;
    public final Throwable a;

    static {
        if (g.f2947d) {
            f2938c = null;
            f2937b = null;
        } else {
            f2938c = new a(false, null);
            f2937b = new a(true, null);
        }
    }

    public a(boolean z2, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
