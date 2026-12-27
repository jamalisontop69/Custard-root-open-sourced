package R1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends RuntimeException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient p062w1.i f2691h;

    public f(p062w1.i iVar) {
        this.f2691h = iVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f2691h.toString();
    }
}
