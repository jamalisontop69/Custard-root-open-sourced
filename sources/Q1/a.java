package Q1;

import C.K;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object f2537h;

    public a(K k2) {
        super("Flow was aborted, no more elements needed");
        this.f2537h = k2;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
