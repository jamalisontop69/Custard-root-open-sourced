package p037n0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: n0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0424b extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0424b f5686h = new C0424b();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(q.f5715b);
        return this;
    }
}
