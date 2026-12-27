package M1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: M1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0174h extends C0181o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2253c = AtomicIntegerFieldUpdater.newUpdater(C0174h.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0174h(p062w1.d dVar, Throwable th, boolean z2) {
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        super(th, z2);
        this._resumed$volatile = 0;
    }
}
