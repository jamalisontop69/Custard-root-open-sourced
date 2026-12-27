package M1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: M1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0181o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2269b = AtomicIntegerFieldUpdater.newUpdater(C0181o.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable a;

    public C0181o(Throwable th, boolean z2) {
        this.a = th;
        this._handled$volatile = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
